package com.examly.springapp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.SavingsPlan;
import com.examly.springapp.service.SavingsPlanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/savingsplans")
@RequiredArgsConstructor
public class SavingsPlanController {

    private static final Logger logger = LoggerFactory.getLogger(SavingsPlanController.class);

    private final SavingsPlanService savingsPlanService;

    @PostMapping
    public ResponseEntity<SavingsPlan> addSavingsPlan(@RequestBody SavingsPlan savingsPlan) {
        logger.info("Creating a savings plan");
        try {
            SavingsPlan savedSavingsPlan = savingsPlanService.addSavingsPlan(savingsPlan);
            logger.info("Created savings plan with id {}", savedSavingsPlan.getSavingsPlanId());
            return new ResponseEntity<>(savedSavingsPlan, HttpStatus.CREATED);
        } catch (Exception e) {
            logger.error("Failed to create savings plan", e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<SavingsPlan>> getAllSavingsPlans() {
        logger.debug("Retrieving all savings plans");
        List<SavingsPlan> savingsPlans = savingsPlanService.getAllSavingsPlans();
        logger.debug("Retrieved {} savings plans", savingsPlans.size());
        return new ResponseEntity<>(savingsPlans, HttpStatus.OK);
    }

    @GetMapping("/page")
    public ResponseEntity<Map<String, Object>> getSavingsPlansPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        logger.debug("Retrieving savings plans page {} with size {}", page, size);
        Page<SavingsPlan> result = savingsPlanService.getAllSavingsPlans(page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("content", result.getContent());
        response.put("totalPages", result.getTotalPages());
        response.put("totalElements", result.getTotalElements());
        response.put("number", result.getNumber());
        logger.debug("Retrieved page {} containing {} savings plans", result.getNumber(),
                result.getNumberOfElements());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{savingsPlanId}")
    public ResponseEntity<SavingsPlan> getSavingsPlanById(@PathVariable Long savingsPlanId) {
        logger.debug("Retrieving savings plan with id {}", savingsPlanId);
        return new ResponseEntity<>(savingsPlanService.getSavingsPlanById(savingsPlanId), HttpStatus.OK);
    }

    @PutMapping("/{savingsPlanId}")
    public ResponseEntity<SavingsPlan> updateSavingsPlan(@PathVariable Long savingsPlanId,
            @RequestBody SavingsPlan savingsPlan) {
        logger.info("Updating savings plan with id {}", savingsPlanId);
        return new ResponseEntity<>(savingsPlanService.updateSavingsPlan(savingsPlanId, savingsPlan), HttpStatus.OK);
    }

    @DeleteMapping("/{savingsPlanId}")
    public ResponseEntity<SavingsPlan> deleteSavingsPlan(@PathVariable Long savingsPlanId) {
        logger.info("Deleting savings plan with id {}", savingsPlanId);
        return new ResponseEntity<>(savingsPlanService.deleteSavingsPlan(savingsPlanId), HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchSavingsPlans(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        logger.debug("Searching savings plans on page {} with size {}", page, size);
        var result = savingsPlanService.searchSavingsPlans(keyword, page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("content", result.getContent());
        response.put("totalPages", result.getTotalPages());
        response.put("totalElements", result.getTotalElements());
        response.put("number", result.getNumber());
        logger.debug("Search returned {} savings plans on page {}", result.getNumberOfElements(),
                result.getNumber());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}