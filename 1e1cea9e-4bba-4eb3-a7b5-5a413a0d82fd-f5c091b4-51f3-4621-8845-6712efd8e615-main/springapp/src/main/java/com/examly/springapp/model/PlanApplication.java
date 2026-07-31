package com.examly.springapp.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class PlanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long planApplicationId;

    private Double appliedAmount;

    private String status;

    @Column(nullable = false, updatable = false)
    private LocalDate applicationDate;

    private String remarks;

    private String proofDocument;

    private Double maturityAmount;

    private Double totalInterestEarned;

    private Double appliedRateOfInterest;

    private Integer appliedTimeFrame;

    @ManyToOne
    @JoinColumn(name = "userId")
    private User user;

    @ManyToOne
    @JoinColumn(name = "savingsPlanId")
    private SavingsPlan savingsPlan;

    @PrePersist
    public void beforeInsert() {

        if (this.applicationDate == null) {
            this.applicationDate = LocalDate.now();
        }

        if (this.status == null || this.status.isBlank()) {
            this.status = "PENDING";
        }
    }
}
