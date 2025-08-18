package com.sap.sapSalaryEmployees.domain.services;

import com.openapi.generate.model.RequestEmpleadoDto;
import com.openapi.generate.model.ResponseEmpleadoDto;
import com.sap.sapSalaryEmployees.aplication.usecases.EmpleadoUsecase;
import com.sap.sapSalaryEmployees.domain.repository.EmpleadoRepositoryReactive;
import com.sap.sapSalaryEmployees.infrastructure.util.EmpleadoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmpleadoUseCaseImpl implements EmpleadoUsecase {

    private final EmpleadoRepositoryReactive repositoryReactive;
    private final EmpleadoMapper empleadoMapper;

    @Override
    public Flux<ResponseEmpleadoDto> getAllEmployees() {
        log.info("Start execute method getAllEmpleado");
        return repositoryReactive.findAll()
                .map(empleadoMapper::empleadoToResponse);
    }

    @Override
    public Mono<ResponseEmpleadoDto> createEmployees(RequestEmpleadoDto requestDto) {
        log.info("Start execute method createEmployees");
        return repositoryReactive.save(empleadoMapper.requestToEmpleado(requestDto))
                .map(empleadoMapper::empleadoToResponse);
    }

    @Override
    public Mono<ResponseEmpleadoDto> getEmployeesById(Long Id) {
        log.info("Start execute method employeesById with id: {}",Id);
        return repositoryReactive.findById(Id)
                .map(empleadoMapper::empleadoToResponse)
                .switchIfEmpty(Mono.defer(() -> {
                    log.warn("No employee found with id: {}", Id);
                    return Mono.empty();
                }))
                .doOnTerminate(() -> log.info("Finished execute method employeesById with id: {}", Id));
    }

    @Override
    public Flux<ResponseEmpleadoDto> getListEmployeesByName(String name) {
        log.info("Start execute method getListEmployeesByName");
        return repositoryReactive.findByNombreContainingIgnoreCase(name)
                .map(empleadoMapper::empleadoToResponse)
                .doOnTerminate(() -> log.info("Finished execute method getListStudentByName"));
    }

    @Override
    public Flux<ResponseEmpleadoDto> getListEmployeesByLastName(String lastName) {
        log.info("Start execute method getListEmployeesByLastName");
        return repositoryReactive.findByApellidosContainingIgnoreCase(lastName)
                .map(empleadoMapper::empleadoToResponse)
                .doOnTerminate(() -> log.info("Finished execute method getListEmployeesByLastName"));
    }

    @Override
    public Mono<Void> deleteEmployeesId(Long id) {
       log.info("Start execute method deleteEmpleadosById with id: {}", id);
        return repositoryReactive.deleteById(id)
                .doOnSuccess(v -> log.info("Deleted employee with id: {}", id))
                .doOnTerminate(() -> log.info("Finished execute method deleteEmpleadosById with id: {}", id));
    }

    @Override
    public Mono<ResponseEmpleadoDto> updateEmployeesById(Long id, RequestEmpleadoDto requestDto) {
        log.info("Start execute method updateStudentById with id: {}", id);
        return repositoryReactive.findById(id)
           .switchIfEmpty(Mono.error(new RuntimeException("Employee not found with id: " + id)))
           .flatMap(existingEmpleado -> { log.info("Employee before update: {}", existingEmpleado);
        return repositoryReactive.save(empleadoMapper.requestToEmpleado(requestDto))
           .map(empleadoMapper::empleadoToResponse)
           .doOnNext(updatedEmpleado -> log.info("Employee after update: {}", updatedEmpleado)); })
           .doOnTerminate(() -> log.info("Finished execute method updateStudentById with id: {}", id)); }
   }


