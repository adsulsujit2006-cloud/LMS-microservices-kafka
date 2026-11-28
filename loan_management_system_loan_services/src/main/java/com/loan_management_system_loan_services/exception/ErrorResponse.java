package com.loan_management_system_loan_services.exception;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class ErrorResponse {
	private LocalDateTime timestmp;
	private int status;
	private String error;
	private String message;
	private String path;
	private List<String> validationerror;

}
