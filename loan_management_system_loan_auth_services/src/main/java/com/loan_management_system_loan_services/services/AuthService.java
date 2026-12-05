package com.loan_management_system_loan_services.services;

import com.loan_management_system_loan_services.dto.request.LoginRequest;
import com.loan_management_system_loan_services.dto.response.LoginResponse;
import com.loan_management_system_loan_services.dto.response.UserAuthResponse;

public interface AuthService {
    public LoginResponse login(LoginRequest request);

    public UserAuthResponse getUserDetails(String  email);

}
// private final UserClient userClient;
// private final UserClient userClient;