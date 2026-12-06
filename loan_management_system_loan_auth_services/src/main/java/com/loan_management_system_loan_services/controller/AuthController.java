
package com.loan_management_system_loan_services.controller;

import com.loan_management_system_loan_services.dto.request.LoginRequest;
import com.loan_management_system_loan_services.dto.response.LoginResponse;
import com.loan_management_system_loan_services.services.AuthService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/auth")
@Slf4j
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {
        
        System.out.println("========== LOGIN DEBUG ==========");
        System.out.println("Email: " + request.getEmail());
        System.out.println("Password is null: "
                + (request.getPassword() == null));
        System.out.println("=================================");


        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(response);
    }
}
