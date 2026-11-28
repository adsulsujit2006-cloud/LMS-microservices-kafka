package com.loan_management_system_loan_services.exception;

public class ConstraintViolationException extends RuntimeException{

    public ConstraintViolationException(String msg){
        super(msg);
    }
}
