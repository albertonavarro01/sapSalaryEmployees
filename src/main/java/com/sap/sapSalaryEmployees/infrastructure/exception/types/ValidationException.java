package com.sap.sapSalaryEmployees.infrastructure.exception.types;

import java.util.Map;

public class ValidationException extends RuntimeException {

    private  final Map<Integer,String> errors;

    public ValidationException(Map<Integer, String> errors) {
        this.errors = errors;
    }
}
