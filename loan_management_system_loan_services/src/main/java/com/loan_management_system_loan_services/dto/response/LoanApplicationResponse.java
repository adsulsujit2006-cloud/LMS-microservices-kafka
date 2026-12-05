package com.loan_management_system_loan_services.dto.response;

import com.loan_management_system_loan_services.enumes.LoanApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplicationResponse {


    private Long userId;
    private LoanApplicationStatus status;

    private String loanType;

    private String adharNo;

    private Double requestedAmount;


    private Integer tenureMonths;

    private Double monthlyIncome;

    private String employmentType;

    private String purpose;

}
