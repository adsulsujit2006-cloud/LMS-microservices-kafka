
package com.loan_management_system_loan_services.services.impl;

import com.loan_management_system_loan_services.client.UserClient;
import com.loan_management_system_loan_services.dto.request.LoginRequest;
import com.loan_management_system_loan_services.dto.response.LoginResponse;
import com.loan_management_system_loan_services.dto.response.UserAuthResponse;
import com.loan_management_system_loan_services.services.AuthService;
import com.loan_management_system_loan_services.util.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserClient userClient;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public LoginResponse login(LoginRequest request) {

        UserAuthResponse user =
                userClient.getUserByEmail(request.getEmail());

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new DisabledException("User account is inactive.");
        }

        if (Boolean.TRUE.equals(user.getAccountLocked())) {
            throw new LockedException("User account is locked.");
        }

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new BadCredentialsException(
                    "Invalid email or password."
            );
        }

        // Convert role objects into role names
        Set<String> roleNames = user.getRoles()
                .stream()
                .map(role -> role.getRoleName())
                .collect(Collectors.toSet());

        // Generate JWT token
        String token = jwtUtil.generateToken(
                user.getUserId(),
                user.getEmail(),
                roleNames
        );

        // Return login response
        return LoginResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .userId(user.getUserId())
                .email(user.getEmail())
                .roles(roleNames)
                .build();
    }

    @Override
    public UserAuthResponse getUserDetails(String email) {

        UserAuthResponse response =
                userClient.getUserByEmail(email);

        return response;
    }
}
