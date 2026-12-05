package com.loan_management_system_user.dto.responce;

import java.time.LocalDate;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long userId;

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

    private LoanApplicationResponse loanApplicationResponse;

    private BranchResponse branch;

    private AddressResponse address;
    private Boolean accountLocked;
    private String password;

    private Set<RoleResponse> roles;
}