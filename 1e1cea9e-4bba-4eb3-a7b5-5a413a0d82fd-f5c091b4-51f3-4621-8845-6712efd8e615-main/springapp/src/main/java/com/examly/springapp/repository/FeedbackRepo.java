package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.examly.springapp.model.Feedback;

public interface FeedbackRepo extends JpaRepository<Feedback,Long> {

    List<Feedback> findByUserUserId(int userId);
    Page<Feedback> findByUserUserId(int userId, Pageable pageable);

    @Query("SELECT f FROM Feedback f WHERE LOWER(f.feedbackText) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(f.user.username) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Feedback> searchAllByKeyword(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT f FROM Feedback f WHERE f.user.userId = :userId AND (LOWER(f.feedbackText) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(f.user.username) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Feedback> searchByUserIdAndKeyword(@Param("userId") int userId, @Param("keyword") String keyword, Pageable pageable);
}
