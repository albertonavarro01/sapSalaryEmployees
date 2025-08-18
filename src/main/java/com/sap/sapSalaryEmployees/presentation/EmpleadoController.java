package com.sap.sapSalaryEmployees.presentation;

import com.openapi.generate.api.EmployeesApi;
import com.openapi.generate.model.RequestEmpleadoDto;
import com.openapi.generate.model.ResponseEmpleadoDto;
import com.sap.sapSalaryEmployees.aplication.usecases.EmpleadoUsecase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.net.URI;

@Slf4j
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class EmpleadoController implements EmployeesApi {

    private final EmpleadoUsecase empleadoUsecase;

    @Override
    public Mono<ResponseEntity<Flux<ResponseEmpleadoDto>>> getAllEmployees(ServerWebExchange exchange) {
        return Mono.just(ResponseEntity.ok(this.empleadoUsecase.getAllEmployees()))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @Override
    public Mono<ResponseEntity<ResponseEmpleadoDto>> createEmployees(
            Mono<RequestEmpleadoDto> requestDto, ServerWebExchange exchange) {
        return requestDto.flatMap(dto ->
                this.empleadoUsecase.createEmployees(dto)
                        .map(responseDto -> ResponseEntity
                                .created(URI.create("/v1/api/empleados"))
                                .body(responseDto))
                        .defaultIfEmpty(ResponseEntity.notFound().build())
        );
    }

    @Override
    public Mono<ResponseEntity<Flux<ResponseEmpleadoDto>>> getListEmployeesByName(
            String name, ServerWebExchange exchange) {
        return Mono.just(ResponseEntity.ok(this.empleadoUsecase.getListEmployeesByName(name)));

    }
    @Override
    public Mono<ResponseEntity<Flux<ResponseEmpleadoDto>>> getListEmployeesByLastName(String lastName, ServerWebExchange exchange) {
        return Mono.just(ResponseEntity.ok(this.empleadoUsecase.getListEmployeesByLastName(lastName)))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @Override
    public  Mono<ResponseEntity<ResponseEmpleadoDto>> getEmployeesById(
            Long id, ServerWebExchange exchange) {
        return this.empleadoUsecase.getEmployeesById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
    @Override
    public Mono<ResponseEntity<Void>> deleteEmployeesId(Long id, ServerWebExchange exchange) {
        return empleadoUsecase.deleteEmployeesId(id)
                .thenReturn(ResponseEntity.noContent().build());

    }
    @Override
    public Mono<ResponseEntity<ResponseEmpleadoDto>> updateEmployeesById(
            Long id, Mono<RequestEmpleadoDto>requestEmpleadoDto, ServerWebExchange exchange) {
        return requestEmpleadoDto.flatMap(dto ->
                this.empleadoUsecase.updateEmployeesById(id, dto)
                        .map(ResponseEntity::ok)
                        .defaultIfEmpty(ResponseEntity.notFound().build())
        );
    }

}





