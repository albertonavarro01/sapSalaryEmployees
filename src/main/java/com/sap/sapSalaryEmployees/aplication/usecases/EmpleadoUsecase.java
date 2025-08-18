package com.sap.sapSalaryEmployees.aplication.usecases;

import com.openapi.generate.model.RequestEmpleadoDto;
import com.openapi.generate.model.ResponseEmpleadoDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface EmpleadoUsecase {
    Flux<ResponseEmpleadoDto> getAllEmployees();
    Mono<ResponseEmpleadoDto> createEmployees(RequestEmpleadoDto requestDto);
    Mono<ResponseEmpleadoDto> getEmployeesById(Long Id);
    Flux<ResponseEmpleadoDto> getListEmployeesByName(String name);
    Flux<ResponseEmpleadoDto> getListEmployeesByLastName(String lastName);
    Mono<Void> deleteEmployeesId(Long id);
    Mono<ResponseEmpleadoDto>updateEmployeesById(Long id, RequestEmpleadoDto requestDto);

}
