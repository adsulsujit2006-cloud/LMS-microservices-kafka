package com.loan_management_system_loan_services.controller;

import com.loan_management_system_loan_services.dto.response.UserResponse;
import com.loan_management_system_loan_services.services.UserIntegrationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/loan/user")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    @Autowired
    private UserIntegrationService userIntegrationService;

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserDetails(@PathVariable Long userId){
        log.info("REST Request : User details using id : {}",userId);
        UserResponse response = userIntegrationService.getUserDetails(userId);

        return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
    }
}
