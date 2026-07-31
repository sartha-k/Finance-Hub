package com.examly.springapp.model;

import java.time.LocalDate;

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
public class Feedback {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
  long feedbackId;
  String feedbackText;
  LocalDate feedbackDate;
  @ManyToOne
  @JoinColumn(name = "userId")
  User user;
}
