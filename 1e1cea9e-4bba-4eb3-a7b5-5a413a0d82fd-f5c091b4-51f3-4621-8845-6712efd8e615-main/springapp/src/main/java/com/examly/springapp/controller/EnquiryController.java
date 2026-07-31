package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.RequestParam;

import com.examly.springapp.model.AnswerDTO;
import com.examly.springapp.model.Enquiry;
import com.examly.springapp.service.EnquiryServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/enquiries")
@RequiredArgsConstructor
public class EnquiryController {

    private final EnquiryServiceImpl enquiryServiceImpl;

    
    @PostMapping
    public ResponseEntity<Enquiry> addEnquiry(
            @RequestBody Enquiry enquiry) {

        Enquiry savedEnquiry =
                enquiryServiceImpl.addEnquiry(enquiry);

        return new ResponseEntity<>(
                savedEnquiry,
                HttpStatus.CREATED
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enquiry> getEnquiryById(
            @PathVariable Long id) {

        Enquiry enquiry =
                enquiryServiceImpl.getEnquirybyId(id);

        return new ResponseEntity<>(
                enquiry,
                HttpStatus.OK
        );
    }

    @GetMapping
    public ResponseEntity<List<Enquiry>> getAllEnquiries() {

        List<Enquiry> enquiries =
                enquiryServiceImpl.getAllEnquiries();

        return new ResponseEntity<>(
                enquiries,
                HttpStatus.OK
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Enquiry>> getEnquiriesByUserId(
            @PathVariable int userId) {

        List<Enquiry> enquiries =
                enquiryServiceImpl.getEnquiriesByUserId(userId);

        return new ResponseEntity<>(
                enquiries,
                HttpStatus.OK
        );
    }


    @PutMapping("/{id}/answer")
    public ResponseEntity<Enquiry> answerEnquiry(
            @PathVariable Long id,
            @RequestBody AnswerDTO answerDTO) {
    
        System.out.println(
                "Controller received answer: "
                        + answerDTO.getAnswer()
        );
    
        Enquiry answeredEnquiry =
                enquiryServiceImpl.answerEnquiry(
                        id,
                        answerDTO.getAnswer()
                );
    
        return new ResponseEntity<>(
                answeredEnquiry,
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Enquiry> deleteEnquiry(
            @PathVariable Long id) {

        Enquiry enquiry =
                enquiryServiceImpl.deleteEnquiry(id);

        return new ResponseEntity<>(
                enquiry,
                HttpStatus.OK
        );
    }

    @GetMapping("/search")
    public ResponseEntity<List<Enquiry>> searchAllEnquiries(
            @RequestParam String keyword) {
        return new ResponseEntity<>(enquiryServiceImpl.searchAllEnquiries(keyword), HttpStatus.OK);
    }

    @GetMapping("/user/{userId}/search")
    public ResponseEntity<List<Enquiry>> searchEnquiriesByUser(
            @PathVariable int userId,
            @RequestParam String keyword) {
        return new ResponseEntity<>(enquiryServiceImpl.searchEnquiriesByUserId(userId, keyword), HttpStatus.OK);
    }
}