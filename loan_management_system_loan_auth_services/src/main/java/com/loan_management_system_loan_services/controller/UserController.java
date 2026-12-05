package com.loan_management_system_loan_services.controller;

import com.loan_management_system_loan_services.dto.response.UserAuthResponse;
import com.loan_management_system_loan_services.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private AuthService authService;
    @GetMapping("/email")
    public ResponseEntity<UserAuthResponse> getUserDetails(@RequestParam("email") String email ){
        UserAuthResponse response= authService.getUserDetails(email);
        return new ResponseEntity<UserAuthResponse>(response, HttpStatus.OK);
    }

}
