package com.loan_management_system_loan_services.services;

import com.loan_management_system_loan_services.dto.response.UserResponse;

public interface UserIntegrationService {

    public UserResponse getUserDetails(String aadhaarNumber);
}
