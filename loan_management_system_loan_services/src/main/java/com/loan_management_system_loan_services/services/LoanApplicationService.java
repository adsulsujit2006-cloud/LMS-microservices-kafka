package com.loan_management_system_loan_services.services;

import com.loan_management_system_loan_services.dto.request.LoanApplicationRequest;
import com.loan_management_system_loan_services.dto.response.LoanApplicationResponse;

public interface LoanApplicationService {
    public LoanApplicationResponse applyForLoan(LoanApplicationRequest request);

    public LoanApplicationResponse getUserLoanAppl(String aadhaarNumber);

}
