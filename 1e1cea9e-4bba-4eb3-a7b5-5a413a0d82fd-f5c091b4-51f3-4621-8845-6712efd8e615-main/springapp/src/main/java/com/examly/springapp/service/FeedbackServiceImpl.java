package com.examly.springapp.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.exceptions.FeedbackNotFoundException;
import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.model.Feedback;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.FeedbackRepo;
import com.examly.springapp.repository.UserRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FeedbackServiceImpl implements FeedbackService {

        private final FeedbackRepo feedbackRepo;
        private final UserRepo userRepo; // Inject UserRepo

        @Override
        public Feedback addFeedback(Feedback feedback)
                        throws UserNotFoundException {

                if (feedback == null || feedback.getUser() == null) {
                        throw new UserNotFoundException("User details are missing");
                }

                User user = userRepo.findById(feedback.getUser().getUserId())
                                .orElseThrow(() -> new UserNotFoundException(
                                                "User not found with id: "
                                                                + feedback.getUser().getUserId()));

                feedback.setUser(user);

                feedback.setFeedbackDate(LocalDate.now());

                return feedbackRepo.save(feedback);
        }

        @Override
        public List<Feedback> getAllFeedBack() {
                return feedbackRepo.findAll();
        }

        @Override
        public Page<Feedback> getAllFeedBack(int page, int size) {
                return feedbackRepo.findAll(PageRequest.of(page, size));
        }

        @Override
        public Page<Feedback> getFeedbackByUserId(int userId, int page, int size)
                        throws UserNotFoundException {
                userRepo.findById(userId)
                                .orElseThrow(() -> new UserNotFoundException(
                                                "User not found with id: " + userId));
                return feedbackRepo.findByUserUserId(userId, PageRequest.of(page, size));
        }

        @Override
        public Feedback getFeedbackById(Long id)
                        throws FeedbackNotFoundException {

                return feedbackRepo.findById(id)
                                .orElseThrow(() -> new FeedbackNotFoundException(
                                                "Feedback not found with id: " + id));
        }

        @Override
        public List<Feedback> getFeedbackByUserId(int userId)
                        throws UserNotFoundException {

                userRepo.findById(userId)
                                .orElseThrow(() -> new UserNotFoundException(
                                                "User not found with id: " + userId));

                return feedbackRepo.findByUserUserId(userId);
        }

        @Override
        public Feedback deleteFeedback(Long id)
                        throws FeedbackNotFoundException {

                Feedback feedback = feedbackRepo.findById(id)
                                .orElseThrow(() -> new FeedbackNotFoundException(
                                                "Feedback not found with id: " + id));

                feedbackRepo.delete(feedback);

                return feedback;
        }

        @Override
        public Page<Feedback> searchAllFeedbacks(String keyword, int page, int size) {
                return feedbackRepo.searchAllByKeyword(keyword, PageRequest.of(page, size));
        }

        @Override
        public Page<Feedback> searchFeedbacksByUserId(int userId, String keyword, int page, int size) {
                return feedbackRepo.searchByUserIdAndKeyword(userId, keyword, PageRequest.of(page, size));
        }
}