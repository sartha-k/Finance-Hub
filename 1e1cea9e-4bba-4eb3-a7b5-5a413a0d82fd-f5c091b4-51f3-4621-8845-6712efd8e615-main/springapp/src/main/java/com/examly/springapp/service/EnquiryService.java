package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Enquiry;

public interface EnquiryService {
    Enquiry addEnquiry(Enquiry enquiry);
    Enquiry getEnquirybyId(Long id);
    List<Enquiry> getAllEnquiries();
    List<Enquiry> getEnquiriesByUserId(int userId);
    Enquiry deleteEnquiry(Long id);
    Enquiry answerEnquiry(Long id, String answer);
    List<Enquiry> searchAllEnquiries(String keyword);
    List<Enquiry> searchEnquiriesByUserId(int userId, String keyword);
}
