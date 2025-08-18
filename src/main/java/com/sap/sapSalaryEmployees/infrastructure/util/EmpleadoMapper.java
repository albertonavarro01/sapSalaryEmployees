package com.sap.sapSalaryEmployees.infrastructure.util;

import com.openapi.generate.model.RequestEmpleadoDto;
import com.openapi.generate.model.ResponseEmpleadoDto;
import com.sap.sapSalaryEmployees.domain.model.EmpleadoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface EmpleadoMapper {

    /**
     * Maps a RequestDto to a EmpleadoEntity.
     * @param request the RequestDto to map
     * @return the mapped EmpleadoEntity
     */
    @Mappings({
            @Mapping(source = "sapId", target = "sapId"),
            @Mapping(source = "nombre", target = "nombre"),
            @Mapping(source = "apellidos", target = "apellidos"),
            @Mapping(source = "fechaEntrada", target = "fechaEntrada"),
            @Mapping(source = "salarioBrutoAnual", target = "salarioBrutoAnual"),
            @Mapping(source = "subidaSalarial", target = "subidaSalarial"),
            @Mapping(source = "fechaSubida", target = "fechaSubida")
    })
    EmpleadoEntity requestToEmpleado(RequestEmpleadoDto request);

    /**
     * Maps a EmpleadoEntity to a ResponseDto.
     * @param empleado the EmpleadoEntity to map
     * @return the mapped ResponseDto
     */
    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "sapId", target = "sapId"),
            @Mapping(source = "nombre", target = "nombre"),
            @Mapping(source = "apellidos", target = "apellidos"),
            @Mapping(source = "fechaEntrada", target = "fechaEntrada"),
            @Mapping(source = "salarioBrutoAnual", target = "salarioBrutoAnual"),
            @Mapping(source = "subidaSalarial", target = "subidaSalarial"),
            @Mapping(source = "fechaSubida", target = "fechaSubida")
    })
    ResponseEmpleadoDto empleadoToResponse(EmpleadoEntity empleado);

}
