package com.sap.sapSalaryEmployees.domain.repository;

import com.sap.sapSalaryEmployees.domain.model.EmpleadoEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface EmpleadoRepositoryReactive extends ReactiveCrudRepository<EmpleadoEntity,Long> {
  Mono<EmpleadoEntity> findById(Long Id);
  Flux<EmpleadoEntity> findByNombreContainingIgnoreCase(String nombre);
  Flux<EmpleadoEntity> findByApellidosContainingIgnoreCase(String lastName);


}
