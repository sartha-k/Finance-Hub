package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.exceptions.FeedbackNotFoundException;
import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.model.Feedback;

public interface FeedbackService {

    Feedback addFeedback(Feedback feedback)
            throws UserNotFoundException;

    Feedback getFeedbackById(Long id)
            throws FeedbackNotFoundException;

    List<Feedback> getFeedbackByUserId(int userId)
            throws UserNotFoundException;

    Feedback deleteFeedback(Long id)
            throws FeedbackNotFoundException;

    public List<Feedback> getAllFeedBack();

    org.springframework.data.domain.Page<Feedback> getAllFeedBack(int page, int size);

    org.springframework.data.domain.Page<Feedback> getFeedbackByUserId(int userId, int page, int size);

    org.springframework.data.domain.Page<Feedback> searchAllFeedbacks(String keyword, int page, int size);

    org.springframework.data.domain.Page<Feedback> searchFeedbacksByUserId(int userId, String keyword, int page, int size);

}
