package com.loan_management_system_loan_services.modal;

import com.loan_management_system_loan_services.enumes.LoanStatus;
import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "loans",
        indexes = @Index(name = "idx_loan_user", columnList = "userId"))
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_id", nullable = false, unique = true)
    private LoanApplication application;

    @Column(nullable = false)
    private Long userId;             // reference to the User microservice

    @Column(precision = 15, scale = 2)
    private BigDecimal principalAmount;

    @Column(precision = 5, scale = 2)
    private BigDecimal interestRate;

    private Integer tenureMonths;

    @Column(precision = 15, scale = 2)
    private BigDecimal emiAmount;

    @Column(precision = 15, scale = 2)
    private BigDecimal outstandingPrincipal;

    private LocalDate disbursementDate;
    private LocalDate firstEmiDate;
    private LocalDate maturityDate;

    @Enumerated(EnumType.STRING)
    private LoanStatus status = LoanStatus.ACTIVE;

//    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true)
//    @OrderBy("installmentNo ASC")
//    private List<RepaymentSchedule> schedule = new ArrayList<>();
}
