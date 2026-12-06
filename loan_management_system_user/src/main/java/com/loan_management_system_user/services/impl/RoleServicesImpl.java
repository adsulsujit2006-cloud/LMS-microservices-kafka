
package com.loan_management_system_user.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.loan_management_system_user.dto.request.CreateRoleRequest;
import com.loan_management_system_user.dto.request.UpdateRoleRequest;
import com.loan_management_system_user.dto.responce.ApiResponse;
import com.loan_management_system_user.dto.responce.RoleResponse;
import com.loan_management_system_user.exception.DuplicateResourceException;
import com.loan_management_system_user.exception.ResourceNotFoundException;
import com.loan_management_system_user.mapper.RoleMapper;
import com.loan_management_system_user.modal.Role;
import com.loan_management_system_user.repository.RoleRepository;
import com.loan_management_system_user.services.RoleServices;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class RoleServicesImpl implements RoleServices {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    /*
     * Create new Role
     */
    @Override
    public RoleResponse createRole(CreateRoleRequest request) {

        log.info("Creating new Role: {}", request.getRoleName());

        // Check duplicate Role
        if (roleRepository.existsByRoleName(request.getRoleName())) {
            throw new DuplicateResourceException(
                    "Role already exists: " + request.getRoleName());
        }

        // Convert DTO to Entity
        Role role = roleMapper.toEntity(request);

        // Set default active status
        role.setActive(true);

        // Save Role
        Role savedRole = roleRepository.save(role);

        log.info("Role created successfully with ID: {}", savedRole.getId());

        return roleMapper.toResponse(savedRole);
    }

    /*
     * Update existing Role
     */
    @Override
    public RoleResponse updateRole(Long id, UpdateRoleRequest request) {

        log.info("Updating Role with ID: {}", id);

        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Role not found with ID: " + id));

        // Check duplicate Role name
        if (request.getRoleName() != null
                && !request.getRoleName().equals(role.getRoleName())) {

            if (roleRepository.existsByRoleName(request.getRoleName())) {
                throw new DuplicateResourceException(
                        "Role already exists: " + request.getRoleName());
            }

            role.setRoleName(request.getRoleName());
        }

        // Update other fields
        if (request.getDescription() != null) {
            role.setDescription(request.getDescription());
        }

        Role updatedRole = roleRepository.save(role);

        log.info("Role updated successfully with ID: {}", id);

        return roleMapper.toResponse(updatedRole);
    }

    /*
     * Get Role By ID
     */
    @Override
    @Transactional(readOnly = true)
    public RoleResponse getRoleById(Long id) {

        log.info("Fetching Role with ID: {}", id);

        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Role not found with ID: " + id));

        return roleMapper.toResponse(role);
    }

    /*
     * Get All Roles
     */
    @Override
    @Transactional(readOnly = true)
    public List<RoleResponse> getAllRole() {

        log.info("Fetching all Roles");

        return roleRepository.findAll()
                .stream()
                .map(roleMapper::toResponse)
                .collect(Collectors.toList());
    }

    /*
     * Delete Role (Soft Delete)
     */
    @Override
    public ApiResponse deleteRole(Long id) {

        log.info("Deleting Role with ID: {}", id);

        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Role not found with ID: " + id));

        role.setActive(false);

        roleRepository.save(role);

        log.info("Role deleted successfully with ID: {}", id);
        return ApiResponse.builder()
                .message("Role deleted successfully")
                .build();
    }

    /*
     * Activate Role
     */
    @Override
    public ApiResponse ActiveRole(Long id) {

        log.info("Activating Role with ID: {}", id);

        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Role not found with ID: " + id));

        if (role.getActive()) {
            return ApiResponse.builder()
                    .message("Role is already active")
                    .build();
        }

        role.setActive(true);

        roleRepository.save(role);

        log.info("Role activated successfully with ID: {}", id);

        return ApiResponse.builder()
                .message("Role activated successfully")
                .build();
    }

    /*
     * Deactivate Role
     */
    @Override
    public ApiResponse deActivateRole(Long id) {

        log.info("Deactivating Role with ID: {}", id);

        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Role not found with ID: " + id));

        if (!role.getActive()) {
            return ApiResponse.builder()
                    .message("Role is already inactive")
                    .build();
        }

        role.setActive(false);

        roleRepository.save(role);

        log.info("Role deactivated successfully with ID: {}", id);

        return ApiResponse.builder()
                .message("Role deactivated successfully")
                .build();
    }
}
