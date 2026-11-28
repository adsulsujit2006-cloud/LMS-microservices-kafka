package com.loan_management_system_loan_services.repository;

import com.loan_management_system_loan_services.modal.Collateral;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollateralRepository extends JpaRepository<Collateral,Long> {
}
