package com.sap.sapSalaryEmployees.infrastructure.exception.types;

import java.util.Objects;

public class EmpleadoAlreadyExistsException extends RuntimeException {

    public EmpleadoAlreadyExistsException(String message, Objects...args){
        super(String.format(message, (Object) args));
    }
}
