package com.loan_management_system_loan_services.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.PositiveOrZero;
import javax.validation.constraints.Min;
import javax.validation.constraints.Max;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplicationRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Loan type is required")
    private String loanType;

    @NotBlank(message = "adhar No is required")
    private String adharNo;

    @NotNull(message = "Requested amount is required")
    @Positive(message = "Requested amount must be greater than zero")
    private Double requestedAmount;

    @NotNull(message = "Loan tenure is required")
    @Min(value = 1, message = "Tenure must be at least 1 month")
    @Max(value = 360, message = "Tenure cannot exceed 360 months")
    private Integer tenureMonths;

    @NotNull(message = "Monthly income is required")
    @PositiveOrZero(message = "Monthly income cannot be negative")
    private Double monthlyIncome;

    @NotBlank(message = "Employment type is required")
    private String employmentType;

    @NotBlank(message = "Loan purpose is required")
    private String purpose;
}