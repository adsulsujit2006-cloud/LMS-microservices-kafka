package com.loan_management_system_loan_services.repository;

import com.loan_management_system_loan_services.modal.Guarantor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GuarantorRepository extends JpaRepository<Guarantor,Long> {

}
