package com.loan_management_system_loan_services.client;

import com.loan_management_system_loan_services.dto.response.UserAuthResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
@FeignClient(
        name = "LMS-USERSERVICES",
        url = "${user.service.url}"
)
public interface UserClient {

    @GetMapping("/api/v1/user/email")
    UserAuthResponse getUserByEmail(@RequestParam("email") String email);
}
