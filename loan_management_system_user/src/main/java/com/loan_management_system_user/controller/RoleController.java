
package com.loan_management_system_user.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.loan_management_system_user.dto.request.CreateRoleRequest;
import com.loan_management_system_user.dto.request.UpdateRoleRequest;
import com.loan_management_system_user.dto.responce.ApiResponse;
import com.loan_management_system_user.dto.responce.RoleResponse;
import com.loan_management_system_user.services.RoleServices;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/role")
@RequiredArgsConstructor
@Slf4j
public class RoleController {

    private final RoleServices roleServices;

    /*
     * Create Role
     */
    @PostMapping
    public ResponseEntity<RoleResponse> createRole(
            @Valid @RequestBody CreateRoleRequest request) {

        log.info("REST Request: Create Role");

        RoleResponse response = roleServices.createRole(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    /*
     * Update Role
     */
    @PutMapping("/{id}")
    public ResponseEntity<RoleResponse> updateRole(
            @PathVariable Long id,
            @Valid @RequestBody UpdateRoleRequest request) {

        log.info("REST Request: Update Role ID: {}", id);

        RoleResponse response = roleServices.updateRole(id, request);

        return ResponseEntity.ok(response);
    }

    /*
     * Get Role By ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<RoleResponse> getRoleById(
            @PathVariable Long id) {

        log.info("REST Request: Get Role ID: {}", id);

        RoleResponse response = roleServices.getRoleById(id);

        return ResponseEntity.ok(response);
    }

    /*
     * Get All Roles
     */
    @GetMapping
    public ResponseEntity<List<RoleResponse>> getAllRole() {

        log.info("REST Request: Get All Roles");

        List<RoleResponse> response = roleServices.getAllRole();

        return ResponseEntity.ok(response);
    }

    /*
     * Delete Role
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteRole(
            @PathVariable Long id) {

        log.info("REST Request: Delete Role ID: {}", id);

        ApiResponse response = roleServices.deleteRole(id);

        return ResponseEntity.ok(response);
    }

    /*
     * Activate Role
     */
    @PatchMapping("/{id}/activate")
    public ResponseEntity<ApiResponse> activateRole(
            @PathVariable Long id) {

        log.info("REST Request: Activate Role ID: {}", id);

        ApiResponse response = roleServices.ActiveRole(id);

        return ResponseEntity.ok(response);
    }

    /*
     * Deactivate Role
     */
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse> deactivateRole(
            @PathVariable Long id) {

        log.info("REST Request: Deactivate Role ID: {}", id);

        ApiResponse response = roleServices.deActivateRole(id);

        return ResponseEntity.ok(response);
    }
}
