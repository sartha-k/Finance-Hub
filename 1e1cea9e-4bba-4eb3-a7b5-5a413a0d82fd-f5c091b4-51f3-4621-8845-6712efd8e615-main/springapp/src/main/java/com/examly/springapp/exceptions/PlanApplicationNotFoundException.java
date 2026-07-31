package com.examly.springapp.exceptions;

public class PlanApplicationNotFoundException extends RuntimeException {

    public PlanApplicationNotFoundException(String message) {
        super(message);
    }
    
}
