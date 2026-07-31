package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class SavingsPlan {

   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long savingsPlanId;
    String name;
    Double rateOfInterest;
    int timeFrame;
    String riskLevel;
    String description;
    String status;
    

}
