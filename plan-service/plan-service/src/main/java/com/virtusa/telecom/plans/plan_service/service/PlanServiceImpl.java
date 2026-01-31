package com.virtusa.telecom.plans.plan_service.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.virtusa.telecom.plans.plan_service.dto.CreatePlanRequest;
import com.virtusa.telecom.plans.plan_service.dto.PlanResponse;
import com.virtusa.telecom.plans.plan_service.entity.Plan;
import com.virtusa.telecom.plans.plan_service.repository.PlanRepository;
import com.virtusa.telecom.plans.plan_service.systemconstants.PlanType;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class PlanServiceImpl implements PlanService{
	
	private final PlanRepository planRepo;

	@Override
	public List<PlanResponse> searchPlans(PlanType type, BigDecimal minPrice, BigDecimal maxPrice, Integer dataLimit,
			Pageable pageable) {
		
		//return planRepo.searchPlans(type,minPrice,maxPrice,dataLimit,pageable).map(this::mapToDto);
		Page<Plan> pageResult = planRepo.searchPlans(type,minPrice,maxPrice,dataLimit,pageable);
		if(pageResult.hasContent())
		{
			return pageResult.map(this::mapToDto)
							.getContent();
		}
		else {
			throw new RuntimeException("Data Not Found");
		}
				
		
	}
	
	public PlanResponse createPlan(CreatePlanRequest request) {
	    Plan plan = new Plan();
	    plan.setName(request.getName());
	    plan.setType(request.getType());
	    plan.setPrice(request.getPrice());
	    plan.setDataLimitGb(request.getDataLimitGb());
	    plan.setFeatures(request.getFeatures());
	    plan.setActive(request.getActive());

	    Plan savedPlan = planRepo.save(plan);
	    return mapToDto(savedPlan);
	}


	
	private PlanResponse mapToDto(Plan plan) {
		return new PlanResponse(
				plan.getId(),
				plan.getName(),
				plan.getType().toString(),
				plan.getDataLimitGb(),
				plan.getPrice(),
				plan.getFeatures());
				
	}

}
