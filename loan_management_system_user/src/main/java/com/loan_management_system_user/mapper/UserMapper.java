package com.loan_management_system_user.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.loan_management_system_user.dto.request.UpdateUserRequest;
import com.loan_management_system_user.dto.request.UserRegistrationRequest;
import com.loan_management_system_user.dto.responce.UserResponse;
import com.loan_management_system_user.dto.responce.UserSummaryResponse;
import com.loan_management_system_user.modal.User;

@Mapper(
        componentModel = "spring",
        uses = {
                RoleMapper.class,
                BranchMapper.class,
                AddressMapper.class
        }
)
public interface UserMapper {

    // Registration request -> User entity
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "branch", ignore = true)
    @Mapping(target = "address", ignore = true)
    User toEntity(UserRegistrationRequest request);


    // Update request -> User entity
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "branch", ignore = true)
    @Mapping(target = "address", ignore = true)
    User toEntity(UpdateUserRequest request);


    // User entity -> UserResponse
    @Mapping(
            target = "fullName",
            expression = "java(getFullName(user))"
    )
    @Mapping(target = "branch", source = "branch")
    @Mapping(target = "address", source = "address")
    @Mapping(target = "roles", source = "roles")
    @Mapping(target = "loanApplicationResponse", ignore = true)
    UserResponse toResponse(User user);


    // User entity -> UserSummaryResponse
    @Mapping(
            target = "fullName",
            expression = "java(getFullName(user))"
    )
    UserSummaryResponse toSummary(User user);


    // List<User> -> List<UserResponse>
    List<UserResponse> toResponseList(List<User> users);


    // Full name helper method
    default String getFullName(User user) {

        if (user == null) {
            return null;
        }

        String firstName = user.getFirstName() == null
                ? ""
                : user.getFirstName();

        String lastName = user.getLastName() == null
                ? ""
                : user.getLastName();

        return (firstName + " " + lastName).trim();
    }
}