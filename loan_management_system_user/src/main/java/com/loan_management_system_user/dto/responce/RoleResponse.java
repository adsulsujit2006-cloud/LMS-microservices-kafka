package com.loan_management_system_user.dto.responce;

import java.time.LocalDateTime;

import com.loan_management_system_user.enums.RoleType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleResponse {


    private RoleType roleName;

    private String description;

    private Boolean active;


}