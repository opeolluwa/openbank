package com.opeolluwa.openbank.customers.services;


import org.springframework.stereotype.Service;

@Service
public class HealthAndMetricsService {

    public String healthCheck(){
        return "Service Healthy";
    }
}
