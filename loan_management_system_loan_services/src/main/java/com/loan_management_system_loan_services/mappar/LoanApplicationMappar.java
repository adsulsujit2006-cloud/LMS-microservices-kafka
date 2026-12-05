package com.loan_management_system_loan_services.mappar;

import com.loan_management_system_loan_services.dto.request.LoanApplicationRequest;
import com.loan_management_system_loan_services.dto.response.LoanApplicationResponse;
import com.loan_management_system_loan_services.modal.LoanApplication;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LoanApplicationMappar {

    // Request DTO -> Entity
    @Mapping(target = "applicationId", ignore = true)
    @Mapping(target = "applicationDate", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "annualInterestRate", ignore = true)

    @Mapping(target = "guarantors", ignore = true)
    @Mapping(target = "collaterals", ignore = true)
    @Mapping(target = "statusHistory", ignore = true)
    @Mapping(target = "decisions", ignore = true)
    @Mapping(target = "loan", ignore = true)

    @Mapping(target = "approve_BM", ignore = true)
    @Mapping(target = "approve_RE", ignore = true)
    @Mapping(target = "approve_OM", ignore = true)
    @Mapping(target = "approve_CM", ignore = true)

    LoanApplication toEntity(LoanApplicationRequest request);


    // Entity -> Response DTO

    @Mapping(target = "userId", source = "userId")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "loanType", source = "loanType")
    @Mapping(target = "adharNo", source = "adharNo")
    @Mapping(target = "requestedAmount", source = "requestedAmount")
    @Mapping(target = "tenureMonths", source = "tenureMonths")
    @Mapping(target = "monthlyIncome", source = "monthlyIncome")
    @Mapping(target = "employmentType", source = "employmentType")
    @Mapping(target = "purpose", source = "purpose")
    LoanApplicationResponse toResponse(LoanApplication loanApplication);


    // Update Existing Entity
    @Mapping(target = "applicationId", ignore = true)
    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "applicationDate", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "annualInterestRate", ignore = true)

    @Mapping(target = "guarantors", ignore = true)
    @Mapping(target = "collaterals", ignore = true)
    @Mapping(target = "statusHistory", ignore = true)
    @Mapping(target = "decisions", ignore = true)
    @Mapping(target = "loan", ignore = true)

    @Mapping(target = "approve_BM", ignore = true)
    @Mapping(target = "approve_RE", ignore = true)
    @Mapping(target = "approve_OM", ignore = true)
    @Mapping(target = "approve_CM", ignore = true)

    void updateEntity(
            LoanApplicationRequest request,
            @MappingTarget LoanApplication loanApplication
    );
}