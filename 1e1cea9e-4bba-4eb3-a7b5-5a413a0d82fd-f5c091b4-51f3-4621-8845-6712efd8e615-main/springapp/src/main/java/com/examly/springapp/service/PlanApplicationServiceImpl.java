package com.examly.springapp.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.exceptions.PlanApplicationNotFoundException;
import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.model.PlanApplication;
import com.examly.springapp.model.SavingsPlan;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.PlanApplicationRepo;
import com.examly.springapp.repository.SavingsPlanRepo;
import com.examly.springapp.repository.UserRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlanApplicationServiceImpl implements PlanApplicationService {

    private final PlanApplicationRepo planApplicationRepo;
    private final UserRepo userRepository;
    private final SavingsPlanRepo savingsPlanRepo;

    private void recalculate(PlanApplication app) {
        if (app.getAppliedAmount() != null && app.getAppliedRateOfInterest() != null && app.getAppliedTimeFrame() != null) {
            double maturity = app.getAppliedAmount() * Math.pow(1 + app.getAppliedRateOfInterest() / 100, app.getAppliedTimeFrame());
            maturity = Math.round(maturity * 100.0) / 100.0;
            double interest = Math.round((maturity - app.getAppliedAmount()) * 100.0) / 100.0;
            app.setMaturityAmount(maturity);
            app.setTotalInterestEarned(interest);
        }
    }

    @Override
    public PlanApplication addPlanApplications(
            PlanApplication planApplication)
            throws UserNotFoundException {

                if (planApplication == null
                        || planApplication.getUser() == null
                        || planApplication.getUser().getUserId() <= 0) {
                
                    throw new UserNotFoundException(
                            "User details are missing");
                }

        Integer userId = planApplication
                .getUser()
                .getUserId();

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + userId
                        )
                );

        planApplication.setUser(user);

        if (planApplication.getSavingsPlan() != null
                && planApplication
                        .getSavingsPlan()
                        .getSavingsPlanId() != null) {

            Long savingsPlanId = planApplication
                    .getSavingsPlan()
                    .getSavingsPlanId();

            SavingsPlan savingsPlan = savingsPlanRepo
                    .findById(savingsPlanId)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Savings Plan not found with id: "
                                            + savingsPlanId
                            )
                    );

            planApplication.setSavingsPlan(savingsPlan);
            planApplication.setAppliedRateOfInterest(savingsPlan.getRateOfInterest());
            planApplication.setAppliedTimeFrame(savingsPlan.getTimeFrame());
        }

        recalculate(planApplication);

        planApplication.setApplicationDate(LocalDate.now());

        if (planApplication.getStatus() == null
                || planApplication.getStatus().isBlank()) {

            planApplication.setStatus("PENDING");
        }

        PlanApplication savedApplication =
                planApplicationRepo.save(planApplication);

        System.out.println(
                "Saved Plan Application ID: "
                        + savedApplication.getPlanApplicationId()
        );

        System.out.println(
                "Saved Application Date: "
                        + savedApplication.getApplicationDate()
        );

        return savedApplication;
    }

    @Override
    public PlanApplication updatePlanApplication(
            Long id,
            PlanApplication updatedApplication)
            throws PlanApplicationNotFoundException {

        PlanApplication existingApplication =
                planApplicationRepo.findById(id)
                        .orElseThrow(() ->
                                new PlanApplicationNotFoundException(
                                        "Plan Application not found with id: "
                                                + id
                                )
                        );

        if (updatedApplication.getAppliedAmount() != null) {
            existingApplication.setAppliedAmount(
                    updatedApplication.getAppliedAmount()
            );
        }

        if (updatedApplication.getStatus() != null
                && !updatedApplication.getStatus().isBlank()) {

            existingApplication.setStatus(
                    updatedApplication.getStatus()
            );
        }

        if (updatedApplication.getRemarks() != null) {
            existingApplication.setRemarks(
                    updatedApplication.getRemarks()
            );
        }

        if (updatedApplication.getProofDocument() != null) {
            existingApplication.setProofDocument(
                    updatedApplication.getProofDocument()
            );
        }

        if (updatedApplication.getUser() != null
        && updatedApplication.getUser().getUserId() > 0) {

    int userId = updatedApplication
            .getUser()
            .getUserId();

    User user = userRepository.findById(userId)
            .orElseThrow(() ->
                    new UserNotFoundException(
                            "User not found with id: " + userId
                    )
            );

    existingApplication.setUser(user);
}

        if (updatedApplication.getSavingsPlan() != null
                && updatedApplication
                        .getSavingsPlan()
                        .getSavingsPlanId() != null) {

            Long savingsPlanId = updatedApplication
                    .getSavingsPlan()
                    .getSavingsPlanId();

            SavingsPlan savingsPlan = savingsPlanRepo
                    .findById(savingsPlanId)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Savings Plan not found with id: "
                                            + savingsPlanId
                            )
                    );

            existingApplication.setSavingsPlan(savingsPlan);
        }

        recalculate(existingApplication);

        return planApplicationRepo.save(existingApplication);
    }

    @Override
    public PlanApplication deletePlanApplications(
            Long id,
            PlanApplication planApplication)
            throws PlanApplicationNotFoundException {

        PlanApplication existing =
                planApplicationRepo.findById(id)
                        .orElseThrow(() ->
                                new PlanApplicationNotFoundException(
                                        "Plan Application not found with id: "
                                                + id
                                )
                        );

        planApplicationRepo.delete(existing);

        return existing;
    }

    @Override
    public List<PlanApplication> getPlanApplicationByUserId(
            int userId)
            throws UserNotFoundException {

        userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + userId
                        )
                );

        return planApplicationRepo.findByUser_UserId(userId);
    }

    @Override
    public Page<PlanApplication> getPlanApplicationByUserId(
            int userId,
            int page,
            int size)
            throws UserNotFoundException {

        userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + userId
                        )
                );

        return planApplicationRepo.findByUser_UserId(
                userId,
                PageRequest.of(page, size)
        );
    }

    @Override
    public PlanApplication getPlanApplicationById(
            Long id)
            throws PlanApplicationNotFoundException {

        return planApplicationRepo.findById(id)
                .orElseThrow(() ->
                        new PlanApplicationNotFoundException(
                                "Plan Application not found with id: " + id
                        )
                );
    }

    @Override
    public List<PlanApplication> getAllPlanApplications() {
        return planApplicationRepo.findAll();
    }

    @Override
    public Page<PlanApplication> searchAllApplications(
            String keyword,
            int page,
            int size) {

        return planApplicationRepo.searchAllByKeyword(
                keyword,
                PageRequest.of(page, size)
        );
    }

    @Override
    public Page<PlanApplication> searchApplicationsByUserId(
            int userId,
            String keyword,
            int page,
            int size) {

        return planApplicationRepo.searchByUserIdAndKeyword(
                userId,
                keyword,
                PageRequest.of(page, size)
        );
    }
}
