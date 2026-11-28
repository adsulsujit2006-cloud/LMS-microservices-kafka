package com.loan_management_system_loan_services.mappar;

import com.loan_management_system_loan_services.dto.request.LoanApplicationRequest;
import com.loan_management_system_loan_services.dto.response.LoanApplicationResponse;
import com.loan_management_system_loan_services.modal.LoanApplication;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LoanApplicationMappar {

    // Request DTO to Entity
    @Mapping(target = "applicationId", ignore = true)
    @Mapping(target = "applicationDate", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "annualInterestRate", ignore = true)
    @Mapping(target = "guarantors", ignore = true)
    @Mapping(target = "collaterals", ignore = true)
    @Mapping(target = "statusHistory", ignore = true)
    @Mapping(target = "decisions", ignore = true)
    @Mapping(target = "loan", ignore = true)
    LoanApplication toEntity(LoanApplicationRequest request);


    // Entity to Response DTO
    LoanApplicationResponse toResponse(LoanApplication loanApplication);


    // Update Existing Entity
    @Mapping(target = "applicationId", ignore = true)
    @Mapping(target = "applicationDate", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "annualInterestRate", ignore = true)
    @Mapping(target = "guarantors", ignore = true)
    @Mapping(target = "collaterals", ignore = true)
    @Mapping(target = "statusHistory", ignore = true)
    @Mapping(target = "decisions", ignore = true)
    @Mapping(target = "loan", ignore = true)
    void updateEntity(
            LoanApplicationRequest request,
            @MappingTarget LoanApplication loanApplication
    );
}