package com.loan_management_system_loan_services.modal;

import com.loan_management_system_loan_services.enumes.LoanApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "loan_applications",
        indexes = @Index(name = "idx_loan_app_user", columnList = "userId"))
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long applicationId;

    // Reference to the User microservice (no FK, no JPA relation)
    @Column(nullable = false)
    private Long userId;
    private String loanType;
    private Double requestedAmount;
    private Integer tenureMonths;
    private Double annualInterestRate;
    private Double monthlyIncome;
    private String employmentType;
    private String purpose;
    private String adharNo;
    @CreationTimestamp
    private LocalDate applicationDate;

    @Enumerated(EnumType.STRING)
    private LoanApplicationStatus status;

//    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<LoanDocument> documents = new ArrayList<>();

    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Guarantor> guarantors = new ArrayList<>();

    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Collateral> collaterals = new ArrayList<>();

    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL)
    @OrderBy("changedAt ASC")
   private List<ApplicationStatusHistory> statusHistory = new ArrayList<>();

   @OneToMany(mappedBy = "application", cascade = CascadeType.ALL)
   private List<LoanDecision> decisions = new ArrayList<>();
//
    @OneToOne(mappedBy = "application")
    private Loan loan;

    private boolean approve_BM = false;

    private boolean approve_RE = false;

    private boolean approve_OM = false;

    private boolean approve_CM = false;

}