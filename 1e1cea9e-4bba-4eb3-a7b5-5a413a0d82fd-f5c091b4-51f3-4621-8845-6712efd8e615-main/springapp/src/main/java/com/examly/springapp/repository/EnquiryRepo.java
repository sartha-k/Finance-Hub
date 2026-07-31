package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Enquiry;

@Repository
public interface EnquiryRepo extends JpaRepository<Enquiry, Long> {

    List<Enquiry> findByUserUserId(int userId);

    @Query("SELECT e FROM Enquiry e WHERE LOWER(e.message) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Enquiry> searchAllByKeyword(@Param("keyword") String keyword);

    @Query("SELECT e FROM Enquiry e WHERE e.user.userId = :userId AND LOWER(e.message) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Enquiry> searchByUserIdAndKeyword(@Param("userId") int userId, @Param("keyword") String keyword);
}