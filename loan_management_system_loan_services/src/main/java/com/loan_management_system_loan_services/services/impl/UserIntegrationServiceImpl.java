package com.loan_management_system_loan_services.services.impl;

import com.loan_management_system_loan_services.dto.response.UserResponse;
import com.loan_management_system_loan_services.exception.BadRequestException;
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
    public UserResponse getUserDetails(String aadhaarNumber) {
        if(aadhaarNumber==null && aadhaarNumber.isEmpty()){
            log.info("Check aadhaarNumber is null or empty : {}",aadhaarNumber);
            throw new BadRequestException("aadhaarNumber cannot be null or empty : {}"+aadhaarNumber);
        }
//        if(userId <=0){
//            log.info("check userId is 0n or negative :{}",userId);
//            throw new ResourceNotFoundException("particular id not valid");
//        }
        UserResponse response = userClient.getUserDetails(aadhaarNumber);
        if(response==null){
            log.info("check response is null :{}",response);
            throw new ResourceNotFoundException("User not found in particular id");
        }
        return response;
    }
}
