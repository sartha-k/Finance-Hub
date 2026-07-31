package com.examly.springapp.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Enquiry {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  long enquiryId;
  @Column(length=500)
  String message;
  @Column(length=500)
  String answer;

  @ManyToOne
  @JoinColumn(name="userId")
  User user; 
}
