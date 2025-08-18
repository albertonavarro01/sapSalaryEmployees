package com.sap.sapSalaryEmployees.domain.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "empleado")
public class EmpleadoEntity {

    @Id
    private Long id;
    private Long sapId;
    private String nombre;
    private String apellidos;
    private LocalDate fechaEntrada;
    private double salarioBrutoAnual;
    private double subidaSalarial;
    private LocalDate fechaSubida;
}
