package com.loan_management_system_loan_services.exception;

public class UnauthorizedException extends RuntimeException{
	UnauthorizedException(String message){
		super(message);
	}

}
