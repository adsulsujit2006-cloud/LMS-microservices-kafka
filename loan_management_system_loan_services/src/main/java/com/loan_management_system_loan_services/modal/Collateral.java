package com.loan_management_system_loan_services.modal;

import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "collaterals")
public class Collateral {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long collateralId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_id", nullable = false)
    private LoanApplication application;

    private String collateralType;   // PROPERTY, VEHICLE, GOLD, FD
    private String description;

    @Column(precision = 15, scale = 2)
    private BigDecimal estimatedValue;

    private LocalDate valuationDate;

}