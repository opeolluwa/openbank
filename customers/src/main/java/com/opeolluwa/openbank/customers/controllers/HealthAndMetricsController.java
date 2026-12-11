package com.opeolluwa.openbank.customers.controllers;

import com.opeolluwa.openbank.customers.services.HealthAndMetricsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class HealthAndMetricsController {

    private final HealthAndMetricsService healthAndMetricsService;

    @RequestMapping("/health")
    public String healthCheck(){
      return healthAndMetricsService.healthCheck();
    }
}
