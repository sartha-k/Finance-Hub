package com.examly.springapp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.SavingsPlan;
import com.examly.springapp.service.SavingsPlanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/savingsplans")
@RequiredArgsConstructor
public class SavingsPlanController {

    private final SavingsPlanService savingsPlanService;

    @PostMapping
    public ResponseEntity<SavingsPlan> addSavingsPlan(@RequestBody SavingsPlan savingsPlan) {
        try {
            SavingsPlan savedSavingsPlan = savingsPlanService.addSavingsPlan(savingsPlan);
            return new ResponseEntity<>(savedSavingsPlan, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<SavingsPlan>> getAllSavingsPlans() {
        return new ResponseEntity<>(savingsPlanService.getAllSavingsPlans(), HttpStatus.OK);
    }

    @GetMapping("/page")
    public ResponseEntity<Map<String, Object>> getSavingsPlansPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<SavingsPlan> result = savingsPlanService.getAllSavingsPlans(page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("content", result.getContent());
        response.put("totalPages", result.getTotalPages());
        response.put("totalElements", result.getTotalElements());
        response.put("number", result.getNumber());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{savingsPlanId}")
    public ResponseEntity<SavingsPlan> getSavingsPlanById(@PathVariable Long savingsPlanId) {
        return new ResponseEntity<>(savingsPlanService.getSavingsPlanById(savingsPlanId), HttpStatus.OK);
    }

    @PutMapping("/{savingsPlanId}")
    public ResponseEntity<SavingsPlan> updateSavingsPlan(@PathVariable Long savingsPlanId,
            @RequestBody SavingsPlan savingsPlan) {
        return new ResponseEntity<>(savingsPlanService.updateSavingsPlan(savingsPlanId, savingsPlan), HttpStatus.OK);
    }

    @DeleteMapping("/{savingsPlanId}")
    public ResponseEntity<SavingsPlan> deleteSavingsPlan(@PathVariable Long savingsPlanId) {
        return new ResponseEntity<>(savingsPlanService.deleteSavingsPlan(savingsPlanId), HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchSavingsPlans(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        var result = savingsPlanService.searchSavingsPlans(keyword, page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("content", result.getContent());
        response.put("totalPages", result.getTotalPages());
        response.put("totalElements", result.getTotalElements());
        response.put("number", result.getNumber());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}