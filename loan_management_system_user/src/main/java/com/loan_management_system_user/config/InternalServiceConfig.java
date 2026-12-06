package com.loan_management_system_user.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InternalServiceConfig {

    @Value("${internal.service.secret}")
    private String internalServiceSecret;

    public String getInternalServiceSecret() {
        return internalServiceSecret;
    }
}