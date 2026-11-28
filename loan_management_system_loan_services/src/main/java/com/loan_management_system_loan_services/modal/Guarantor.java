package com.loan_management_system_loan_services.modal;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "guarantors")
public class Guarantor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long guarantorId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_id", nullable = false)
    private LoanApplication application;

    private String fullName;
    private String relationship;
    private String phone;
    private String panNumber;
    private String address;
    private BigDecimal monthlyIncome;

    @CreationTimestamp
    private LocalDateTime crated;
}