package com.examly.springapp.model;

import com.fasterxml.jackson.annotation.JsonProperty;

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
public class User {
 @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
int userId;
String email;
@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
String password;
String username;
String mobileNumber;
String userRole; 

}

