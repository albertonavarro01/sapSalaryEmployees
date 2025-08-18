package com.sap.sapSalaryEmployees.presentation;

import com.openapi.generate.api.AuthApi;
import com.openapi.generate.model.LoginRequest;
import com.openapi.generate.model.LoginResponse;
import com.openapi.generate.model.RegisterRequest;
import com.openapi.generate.model.ResponseUserDto;
import com.sap.sapSalaryEmployees.aplication.usecases.UserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class AuthController implements AuthApi {

    private final UserUseCase userUseCase;

    @Override
    public Mono<ResponseEntity<LoginResponse>> loginUser(
            Mono<LoginRequest> loginRequest, ServerWebExchange exchange) {
        return loginRequest.flatMap(dto ->
                this.userUseCase.login(dto)
                        .map(ResponseEntity::ok)
                        .onErrorReturn(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build())
        );
    }

    @Override
    public Mono<ResponseEntity<ResponseUserDto>> registerUser(
            Mono<RegisterRequest> registerRequest, ServerWebExchange exchange) {
        return registerRequest.flatMap(dto ->
                this.userUseCase.register(dto)
                        .map(userEntity -> ResponseEntity.status(HttpStatus.CREATED).body(userEntity))
                        .onErrorReturn(ResponseEntity.status(HttpStatus.BAD_REQUEST).build())

        );
    }
    @Override
    public Mono<ResponseEntity<ResponseUserDto>> findByRuc(String ruc, ServerWebExchange exchange) {
        return this.userUseCase.findByRuc(ruc)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @Override
    public Mono<ResponseEntity<ResponseUserDto>> findByUsername(String name, ServerWebExchange exchange) {
        return this.userUseCase.findByUsername(name)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @Override
    public Mono<ResponseEntity<Flux<ResponseUserDto>>> getAllUser(ServerWebExchange exchange) {
        return Mono.just(ResponseEntity.ok(this.userUseCase.getAllUser()))
                .defaultIfEmpty(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    }
