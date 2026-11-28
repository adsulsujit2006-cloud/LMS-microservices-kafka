package com.loan_management_system_loan_services.services;

import com.loan_management_system_loan_services.dto.response.UserResponse;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "LMS-USERSERVICES",
        url = "${user.service.url}"
)
public interface UserClient {

    @GetMapping("/api/v1/user/{id}")
    UserResponse getUserDetails(@PathVariable("id") Long id);

}