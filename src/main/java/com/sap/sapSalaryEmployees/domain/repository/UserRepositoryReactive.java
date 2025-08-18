package com.sap.sapSalaryEmployees.domain.repository;

import com.sap.sapSalaryEmployees.domain.model.UserEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface UserRepositoryReactive extends ReactiveCrudRepository<UserEntity, Long> {
    Mono<UserEntity> findByUsername(String username);
    Mono<UserEntity> findByEmail(String email);
    Mono<Boolean> existsByUsername(String username);
    Mono<Boolean> existsByEmail(String email);
    Mono<UserEntity> findByRuc(String ruc);
    //Mono<UserEntity> getAllUser();

}
