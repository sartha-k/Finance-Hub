package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.exceptions.PlanApplicationNotFoundException;
import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.model.PlanApplication;
import com.examly.springapp.model.SavingsPlan;

public interface PlanApplicationService {

PlanApplication addPlanApplications(PlanApplication planApplication)
        throws UserNotFoundException;

PlanApplication updatePlanApplication(Long id, PlanApplication planApplication)
        throws PlanApplicationNotFoundException;

PlanApplication deletePlanApplications(Long id, PlanApplication planApplication)
        throws PlanApplicationNotFoundException;

List<PlanApplication> getPlanApplicationByUserId(int userId)
        throws UserNotFoundException;

org.springframework.data.domain.Page<PlanApplication> getPlanApplicationByUserId(int userId, int page, int size)
        throws UserNotFoundException;

PlanApplication getPlanApplicationById(Long id)
        throws PlanApplicationNotFoundException;

List<PlanApplication> getAllPlanApplications()
        throws PlanApplicationNotFoundException;

org.springframework.data.domain.Page<PlanApplication> searchAllApplications(String keyword, int page, int size);

org.springframework.data.domain.Page<PlanApplication> searchApplicationsByUserId(int userId, String keyword, int page, int size);

}
