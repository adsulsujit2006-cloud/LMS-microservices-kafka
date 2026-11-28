package com.loan_management_system_loan_services.repository;

import com.loan_management_system_loan_services.modal.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan,Long> {

}
