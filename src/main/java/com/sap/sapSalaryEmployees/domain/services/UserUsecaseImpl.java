package com.sap.sapSalaryEmployees.domain.services;

import com.openapi.generate.model.LoginRequest;
import com.openapi.generate.model.LoginResponse;
import com.openapi.generate.model.RegisterRequest;
import com.openapi.generate.model.ResponseUserDto;
import com.sap.sapSalaryEmployees.aplication.usecases.UserUseCase;
import com.sap.sapSalaryEmployees.domain.model.UserEntity;
import com.sap.sapSalaryEmployees.domain.repository.UserRepositoryReactive;
import com.sap.sapSalaryEmployees.infrastructure.jwt.JwtUtil;
import com.sap.sapSalaryEmployees.infrastructure.util.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.Collections;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserUsecaseImpl implements UserUseCase {

    private final UserRepositoryReactive repositoryReactive;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final UserMapper userMapper;

    @Override
    public Mono<LoginResponse> login(LoginRequest request) {
        return repositoryReactive.findByUsername(request.getUsername())
                .filter(userEntity -> passwordEncoder.matches(request.getPassword(), userEntity.getPassword()))
                .filter(UserEntity::getEnabled)
                .map(userEntity -> {
                    final String token = jwtUtil.generateToken(userEntity.getUsername(), userEntity.getRole());
                    final LoginResponse response = new LoginResponse();
                    response.setToken(token);
                    response.setTokenType("Bearer");
                    response.setUsername(userEntity.getUsername());
                    response.setRoles(Collections.singletonList(userEntity.getRole()));
                    return response;
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Invalid credentials")));
    }

    @Override
    public Mono<ResponseUserDto> register(RegisterRequest request) {
        return repositoryReactive.existsByUsername(request.getUsername())
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new RuntimeException("Username already exists"));
                    }
                    return repositoryReactive.existsByEmail(request.getEmail());
                })
                .flatMap(emailExists -> {
                    if (emailExists) {
                        return Mono.error(new RuntimeException("Email already exists"));
                    }
                    final UserEntity user = new UserEntity();
                    user.setRuc(request.getRuc());
                    user.setUsername(request.getUsername());
                    user.setPassword(passwordEncoder.encode(request.getPassword()));
                    user.setEmail(request.getEmail());
                    user.setRole(request.getRole());
                    user.setEnabled(true);

                    return repositoryReactive.save(user)
                            .map(userMapper::userToResponse);
                });
    }

    @Override
    public Mono<ResponseUserDto> findByUsername(String username) {
        return repositoryReactive.findByUsername(username)
                .map(userMapper::userToResponse);
    }

    @Override
    public Mono<ResponseUserDto> findByRuc(String ruc) {
        return repositoryReactive.findByRuc(ruc)
                .map(userMapper::userToResponse)
                .switchIfEmpty(Mono.error(new RuntimeException("User not found with RUC: " + ruc)));
    }

    @Override
    public Flux<ResponseUserDto> getAllUser() {
        return repositoryReactive.findAll()
                .map(userMapper::userToResponse);
         }
      }