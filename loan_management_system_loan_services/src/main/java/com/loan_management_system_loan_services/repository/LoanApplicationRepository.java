package com.loan_management_system_loan_services.repository;

import com.loan_management_system_loan_services.modal.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoanApplicationRepository extends JpaRepository<LoanApplication,Long> {
    Optional<LoanApplication> findByAdharNo(String aadhaarNumber);

}
