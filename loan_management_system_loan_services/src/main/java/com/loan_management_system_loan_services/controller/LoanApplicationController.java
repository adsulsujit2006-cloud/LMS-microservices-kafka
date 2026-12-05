package com.loan_management_system_loan_services.controller;

import com.loan_management_system_loan_services.dto.request.LoanApplicationRequest;
import com.loan_management_system_loan_services.dto.response.LoanApplicationResponse;
import com.loan_management_system_loan_services.services.LoanApplicationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/lon")
@Slf4j
public class LoanApplicationController {

    @Autowired
     private LoanApplicationService loanApplicationService;

     @PostMapping("/application")
    public ResponseEntity<LoanApplicationResponse> loanApplictionForm(@RequestBody LoanApplicationRequest request){

         log.info("REST Request : Application to loan : {}",request.getAdharNo());
        LoanApplicationResponse response =  loanApplicationService.applyForLoan(request);

        return new ResponseEntity<LoanApplicationResponse>(response, HttpStatus.CREATED);

    }
@GetMapping("/details")
    public ResponseEntity<LoanApplicationResponse> getloanAppDetails(@RequestParam("aadhaarNumber") String aadhaarNumber){
        LoanApplicationResponse response= loanApplicationService.getUserLoanAppl(aadhaarNumber);

        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
