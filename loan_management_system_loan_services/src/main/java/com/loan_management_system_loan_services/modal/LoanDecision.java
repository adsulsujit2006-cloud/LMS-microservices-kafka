package com.loan_management_system_loan_services.modal;

import com.loan_management_system_loan_services.enumes.DecisinType;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "loan_decisions")
public class LoanDecision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long decisionId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_id", nullable = false)
    private LoanApplication application;

    @Enumerated(EnumType.STRING)
    private DecisinType decision;

    @Column(precision = 15, scale = 2)
    private BigDecimal approvedAmount;

    @Column(precision = 5, scale = 2)
    private BigDecimal approvedInterestRate;

    private Integer approvedTenureMonths;

    private Long reviewedBy;         // reviewer id from the other service
    private String reason;
    private LocalDateTime decidedAt = LocalDateTime.now();


}
