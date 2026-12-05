package com.loan_management_system_user.services;

import com.loan_management_system_user.dto.responce.LoanApplicationResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "LMS-LOAN",url = "${loan.service.url}")
public interface LonApplication {
    @GetMapping("/lon/details")
    LoanApplicationResponse loanDetails(@RequestParam("aadhaarNumber") String aadhaarNumber);
}


/*

@FeignClient(name = "LMS-NOTIFICATIONS", url = "${notification.service.url}")
public interface NotificationClient {

	@PostMapping("/api/v1/notification/send-mail")
	String sendMail(@RequestBody EmailRequest request);
}
 */