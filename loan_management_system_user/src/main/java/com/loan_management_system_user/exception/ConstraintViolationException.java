package com.loan_management_system_user.exception;

public class ConstraintViolationException extends RuntimeException{

    public ConstraintViolationException(String msg){
        super(msg);
    }
}
