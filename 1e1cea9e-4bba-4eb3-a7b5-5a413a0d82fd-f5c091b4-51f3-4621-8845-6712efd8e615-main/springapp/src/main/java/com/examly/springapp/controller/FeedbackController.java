package com.examly.springapp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.service.FeedbackServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackServiceImpl feedbackServiceImpl;

    @PostMapping("/feedback")
    public ResponseEntity<Feedback> addFeedback(@RequestBody Feedback feedback) {
        return new ResponseEntity<>(feedbackServiceImpl.addFeedback(feedback), HttpStatus.CREATED);
    }

    
    @GetMapping("/feedback/{id}")
    public ResponseEntity<?> getFeedbackById(@PathVariable Long id) {
            return new ResponseEntity<>(feedbackServiceImpl.getFeedbackById(id), HttpStatus.OK);
    }

    @GetMapping("/feedback")
    public ResponseEntity<List<Feedback>> getAllFeedBacks() {
        try {
            List<Feedback> feedbacks = feedbackServiceImpl.getAllFeedBack();
            if (feedbacks == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(feedbacks, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/feedback/page")
    public ResponseEntity<Map<String, Object>> getAllFeedbacksPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<Feedback> result = feedbackServiceImpl.getAllFeedBack(page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("content", result.getContent());
        response.put("totalPages", result.getTotalPages());
        response.put("totalElements", result.getTotalElements());
        response.put("number", result.getNumber());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/feedback/user/{userId}")
    public ResponseEntity<?> getFeedbackByUserId(@PathVariable int userId) {
        return new ResponseEntity<>(feedbackServiceImpl.getFeedbackByUserId(userId), HttpStatus.OK);
    }

    @GetMapping("/feedback/user/{userId}/page")
    public ResponseEntity<Map<String, Object>> getFeedbackByUserIdPage(
            @PathVariable int userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<Feedback> result = feedbackServiceImpl.getFeedbackByUserId(userId, page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("content", result.getContent());
        response.put("totalPages", result.getTotalPages());
        response.put("totalElements", result.getTotalElements());
        response.put("number", result.getNumber());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/feedback/{id}")
    public ResponseEntity<?> deleteFeedback(@PathVariable Long id) {
        return new ResponseEntity<>(feedbackServiceImpl.deleteFeedback(id), HttpStatus.OK);
    }

    @GetMapping("/feedback/search")
    public ResponseEntity<Map<String, Object>> searchAllFeedbacks(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<Feedback> result = feedbackServiceImpl.searchAllFeedbacks(keyword, page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("content", result.getContent());
        response.put("totalPages", result.getTotalPages());
        response.put("totalElements", result.getTotalElements());
        response.put("number", result.getNumber());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/feedback/user/{userId}/search")
    public ResponseEntity<Map<String, Object>> searchFeedbacksByUser(
            @PathVariable int userId,
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<Feedback> result = feedbackServiceImpl.searchFeedbacksByUserId(userId, keyword, page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("content", result.getContent());
        response.put("totalPages", result.getTotalPages());
        response.put("totalElements", result.getTotalElements());
        response.put("number", result.getNumber());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}