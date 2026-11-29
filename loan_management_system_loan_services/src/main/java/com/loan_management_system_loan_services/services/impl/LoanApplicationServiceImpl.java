package com.loan_management_system_loan_services.services.impl;

import com.loan_management_system_loan_services.dto.request.LoanApplicationRequest;
import com.loan_management_system_loan_services.dto.response.LoanApplicationResponse;
import com.loan_management_system_loan_services.dto.response.UserResponse;
import com.loan_management_system_loan_services.enumes.DecisinType;
import com.loan_management_system_loan_services.enumes.LoanApplicationStatus;
import com.loan_management_system_loan_services.exception.BadRequestException;
import com.loan_management_system_loan_services.exception.ResourceNotFoundException;
import com.loan_management_system_loan_services.mappar.LoanApplicationMappar;
import com.loan_management_system_loan_services.modal.LoanApplication;
import com.loan_management_system_loan_services.repository.LoanApplicationRepository;
import com.loan_management_system_loan_services.services.LoanApplicationService;
import com.loan_management_system_loan_services.services.UserIntegrationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
@Slf4j
public class LoanApplicationServiceImpl implements LoanApplicationService {

    @Autowired
    private UserIntegrationService userIntegrationService;

    @Autowired
    private LoanApplicationMappar loanApplicationMappar;

    @Autowired
    private LoanApplicationRepository loanApplicationRepository;

    @Override
    public LoanApplicationResponse applyForLoan(LoanApplicationRequest request) {
        log.info("Loan application process started for User ID: {}",
                request.getUserId());

        /*
        Fetch user details from User Microservice
         */
        UserResponse userResponse = userIntegrationService.getUserDetails(request.getAdharNo());

        if (userResponse == null) {
            throw new ResourceNotFoundException("User not found with ID: " + request.getUserId());
        }


        if (userResponse.getAadhaarNumber() == null || request.getAdharNo() == null|| !userResponse.getAadhaarNumber()
                .equals(request.getAdharNo())) {
            log.info("Check aadhar card number match or not :{}",request.getAdharNo());
            throw new BadRequestException( "Aadhaar number does not match with registered user : "+request.getAdharNo());
        }


        LoanApplication loanApplication = loanApplicationMappar.toEntity(request);

       // loanApplication.setApplicationDate(LocalDate.now());


        loanApplication.setStatus(LoanApplicationStatus.PENDING);


        LoanApplication savedApplication =loanApplicationRepository.save(loanApplication);

        log.info("Loan application successfully saved. Application ID: {}",
                savedApplication.getApplicationId());

        return loanApplicationMappar.toResponse(savedApplication);
    }
}
