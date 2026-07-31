package com.examly.springapp.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.SavingsPlan;

@Repository
public interface SavingsPlanRepo extends JpaRepository<SavingsPlan, Long> {

    @Query("SELECT s FROM SavingsPlan s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<SavingsPlan> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
