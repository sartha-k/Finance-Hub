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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.PlanApplication;
import com.examly.springapp.service.PlanApplicationServiceImpl;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/planapplications")
public class PlanApplicationController {

    private final PlanApplicationServiceImpl planApplicationServiceImpl;

    @PostMapping
    public ResponseEntity<PlanApplication> addPlanApplications(
            @RequestBody PlanApplication planApplication) {

        PlanApplication savedApplication =
                planApplicationServiceImpl
                        .addPlanApplications(planApplication);

        return new ResponseEntity<>(
                savedApplication,
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlanApplication> updatePlanApplications(
            @RequestBody PlanApplication planApplication,
            @PathVariable Long id) {

        PlanApplication updatedApplication =
                planApplicationServiceImpl
                        .updatePlanApplication(id, planApplication);

        return new ResponseEntity<>(
                updatedApplication,
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PlanApplication> deletePlanApplications(
            @PathVariable Long id) {

        PlanApplication deletedApplication =
                planApplicationServiceImpl
                        .deletePlanApplications(id, null);

        return new ResponseEntity<>(
                deletedApplication,
                HttpStatus.OK
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PlanApplication>>
            getPlanApplicationByUserId(
                    @PathVariable int userId) {

        List<PlanApplication> applications =
                planApplicationServiceImpl
                        .getPlanApplicationByUserId(userId);

        return new ResponseEntity<>(
                applications,
                HttpStatus.OK
        );
    }

    @GetMapping("/user/{userId}/page")
    public ResponseEntity<Map<String, Object>>
            getPlanApplicationByUserIdPage(
                    @PathVariable int userId,
                    @RequestParam(defaultValue = "0") int page,
                    @RequestParam(defaultValue = "5") int size) {

        Page<PlanApplication> result =
                planApplicationServiceImpl
                        .getPlanApplicationByUserId(
                                userId,
                                page,
                                size
                        );

        Map<String, Object> response = createPageResponse(result);

        return new ResponseEntity<>(
                response,
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlanApplication>
            getPlanApplicationById(
                    @PathVariable Long id) {

        PlanApplication application =
                planApplicationServiceImpl
                        .getPlanApplicationById(id);

        return new ResponseEntity<>(
                application,
                HttpStatus.OK
        );
    }

    @GetMapping
    public ResponseEntity<List<PlanApplication>>
            getAllPlanApplications() {

        List<PlanApplication> applications =
                planApplicationServiceImpl
                        .getAllPlanApplications();

        return new ResponseEntity<>(
                applications,
                HttpStatus.OK
        );
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>>
            searchAllApplications(
                    @RequestParam String keyword,
                    @RequestParam(defaultValue = "0") int page,
                    @RequestParam(defaultValue = "5") int size) {

        Page<PlanApplication> result =
                planApplicationServiceImpl
                        .searchAllApplications(
                                keyword,
                                page,
                                size
                        );

        Map<String, Object> response = createPageResponse(result);

        return new ResponseEntity<>(
                response,
                HttpStatus.OK
        );
    }

    @GetMapping("/user/{userId}/search")
    public ResponseEntity<Map<String, Object>>
            searchApplicationsByUser(
                    @PathVariable int userId,
                    @RequestParam String keyword,
                    @RequestParam(defaultValue = "0") int page,
                    @RequestParam(defaultValue = "5") int size) {

        Page<PlanApplication> result =
                planApplicationServiceImpl
                        .searchApplicationsByUserId(
                                userId,
                                keyword,
                                page,
                                size
                        );

        Map<String, Object> response = createPageResponse(result);

        return new ResponseEntity<>(
                response,
                HttpStatus.OK
        );
    }

    private Map<String, Object> createPageResponse(
            Page<PlanApplication> result) {

        Map<String, Object> response = new HashMap<>();

        response.put("content", result.getContent());
        response.put("totalPages", result.getTotalPages());
        response.put("totalElements", result.getTotalElements());
        response.put("number", result.getNumber());

        return response;
    }
}