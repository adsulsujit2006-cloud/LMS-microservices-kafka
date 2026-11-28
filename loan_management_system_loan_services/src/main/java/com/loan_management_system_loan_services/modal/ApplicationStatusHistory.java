package com.loan_management_system_loan_services.modal;

import com.loan_management_system_loan_services.enumes.LoanApplicationStatus;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "application_status_history")
public class ApplicationStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long historyId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_id", nullable = false)
    private LoanApplication application;

    @Enumerated(EnumType.STRING)
    private LoanApplicationStatus oldStatus;

    @Enumerated(EnumType.STRING)
    private LoanApplicationStatus newStatus;

    private Long changedBy;          // user/employee id from the other service
    private String remarks;
    private LocalDateTime changedAt = LocalDateTime.now();
}
