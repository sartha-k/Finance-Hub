package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.exceptions.SavingsPlanNotFoundException;
import com.examly.springapp.model.SavingsPlan;
import com.examly.springapp.repository.SavingsPlanRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SavingsPlanServiceImpl implements SavingsPlanService {

    private final SavingsPlanRepo savingsPlanRepo;

    @Override
    public SavingsPlan addSavingsPlan(SavingsPlan savingsPlan) {
        return savingsPlanRepo.save(savingsPlan);
    }

    @Override
    public SavingsPlan updateSavingsPlan(Long savingsPlanId,
            SavingsPlan savingsPlan)
            throws SavingsPlanNotFoundException {

        SavingsPlan existingPlan = savingsPlanRepo.findById(savingsPlanId)
                .orElseThrow(() ->
                        new SavingsPlanNotFoundException(
                                "Savings Plan not found with id: "
                                        + savingsPlanId));

        savingsPlan.setSavingsPlanId(existingPlan.getSavingsPlanId());

        return savingsPlanRepo.save(savingsPlan);
    }

    @Override
    public SavingsPlan getSavingsPlanById(Long savingsPlanId)
            throws SavingsPlanNotFoundException {

        return savingsPlanRepo.findById(savingsPlanId)
                .orElseThrow(() ->
                        new SavingsPlanNotFoundException(
                                "Savings Plan not found with id: "
                                        + savingsPlanId));
    }

    @Override
    public List<SavingsPlan> getAllSavingsPlans() {
        return savingsPlanRepo.findAll();
    }

    @Override
    public Page<SavingsPlan> getAllSavingsPlans(int page, int size) {
        return savingsPlanRepo.findAll(PageRequest.of(page, size));
    }

    @Override
    public SavingsPlan deleteSavingsPlan(Long savingsPlanId)
            throws SavingsPlanNotFoundException {

        SavingsPlan savingsPlan = savingsPlanRepo.findById(savingsPlanId)
                .orElseThrow(() ->
                        new SavingsPlanNotFoundException(
                                "Savings Plan not found with id: "
                                        + savingsPlanId));

        savingsPlanRepo.delete(savingsPlan);

        return savingsPlan;
    }

    @Override
    public Page<SavingsPlan> searchSavingsPlans(String keyword, int page, int size) {
        return savingsPlanRepo.searchByKeyword(keyword, PageRequest.of(page, size));
    }
}