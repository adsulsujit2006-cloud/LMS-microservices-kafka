package com.loan_management_system_loan_services.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private String customerCode;

    private String firstName;

    private String middleName;

    private String lastName;

    private String fullName;

    private String email;

    private String mobileNumber;

    private LocalDate dateOfBirth;

    private String gender;

    private String aadhaarNumber;

    private String panNumber;

    private Boolean active;

    private String profilePhoto;
}
