package com.virtusa.telecom.plans.plan_service.dto;

import java.math.BigDecimal;
import java.util.List;


public record PlanResponse(
		Long id,
		String name,
		String type,
		Integer dataLimitGb,
		BigDecimal price,
		List<String> features
		) {

}
