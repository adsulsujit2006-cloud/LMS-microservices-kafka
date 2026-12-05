package com.loan_management_system_loan_services.dto.response;

import lombok.Data;

@Data
public class RoleResponse {
    private String roleName;

    private String description;

    private Boolean active;

}
