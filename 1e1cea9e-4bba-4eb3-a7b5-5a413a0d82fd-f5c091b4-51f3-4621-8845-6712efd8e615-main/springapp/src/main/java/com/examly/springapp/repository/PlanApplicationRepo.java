package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.PlanApplication;

@Repository
public interface PlanApplicationRepo extends JpaRepository<PlanApplication, Long> {
    List<PlanApplication> findByUser_UserId(int userId);
    Page<PlanApplication> findByUser_UserId(int userId, Pageable pageable);

    @Query("SELECT p FROM PlanApplication p WHERE LOWER(p.remarks) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.status) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<PlanApplication> searchAllByKeyword(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT p FROM PlanApplication p WHERE p.user.userId = :userId AND (LOWER(p.remarks) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.status) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.savingsPlan.name) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<PlanApplication> searchByUserIdAndKeyword(@Param("userId") int userId, @Param("keyword") String keyword, Pageable pageable);
}
