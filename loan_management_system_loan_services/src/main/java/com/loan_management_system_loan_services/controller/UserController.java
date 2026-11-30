package com.loan_management_system_loan_services.controller;

import com.loan_management_system_loan_services.dto.response.UserResponse;
import com.loan_management_system_loan_services.services.UserIntegrationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/loan/user")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    @Autowired
    private UserIntegrationService userIntegrationService;

    @GetMapping("/aadhaarNumber")
    public ResponseEntity<UserResponse> getUserDetails( @RequestParam("aadhaarNumber") String aadhaarNumber){
        log.info("REST Request : User details using aadhaarNumber : {}",aadhaarNumber);
        UserResponse response = userIntegrationService.getUserDetails(aadhaarNumber);
        return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
    }
}
