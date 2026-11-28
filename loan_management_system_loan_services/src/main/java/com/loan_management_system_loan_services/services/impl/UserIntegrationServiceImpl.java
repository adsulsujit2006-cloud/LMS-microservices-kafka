package com.loan_management_system_loan_services.services.impl;

import com.loan_management_system_loan_services.dto.response.UserResponse;
import com.loan_management_system_loan_services.exception.ResourceNotFoundException;
import com.loan_management_system_loan_services.services.UserClient;
import com.loan_management_system_loan_services.services.UserIntegrationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserIntegrationServiceImpl implements UserIntegrationService {

    @Autowired
    private  UserClient userClient;
    @Override
    public UserResponse getUserDetails(Long userId) {
        if(userId >=0){
            log.info("check userId is 0n or negative :{}",userId);
            throw new ResourceNotFoundException("User not found in particular id");
        }
        UserResponse response = userClient.getUserDetails(userId);
        if(response==null){
            log.info("check response is null :{}",response);
            throw new ResourceNotFoundException("User not found in particular id");
        }
        return response;
    }
}
