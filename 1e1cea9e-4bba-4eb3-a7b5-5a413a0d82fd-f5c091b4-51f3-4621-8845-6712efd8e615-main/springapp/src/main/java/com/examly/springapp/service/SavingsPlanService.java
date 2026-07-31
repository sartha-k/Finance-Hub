package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import com.examly.springapp.exceptions.SavingsPlanNotFoundException;
import com.examly.springapp.model.SavingsPlan;

public interface SavingsPlanService {

     public SavingsPlan addSavingsPlan(SavingsPlan savingsPlan);

     public List<SavingsPlan> getAllSavingsPlans();

     public Page<SavingsPlan> getAllSavingsPlans(int page, int size);

     public SavingsPlan updateSavingsPlan(Long savingsPlanId,SavingsPlan savingsPlan) 
          throws SavingsPlanNotFoundException;

     public SavingsPlan getSavingsPlanById(Long savingsPlanId) 
          throws SavingsPlanNotFoundException;

     public SavingsPlan deleteSavingsPlan(Long savingsPlanId)
          throws SavingsPlanNotFoundException;

     org.springframework.data.domain.Page<SavingsPlan> searchSavingsPlans(String keyword, int page, int size);

}
