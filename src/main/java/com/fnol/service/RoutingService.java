package com.fnol.service;

import org.springframework.stereotype.Service;

@Service
public class RoutingService {

    public String routeClaim(String type, Double amount) {
        if (type.equalsIgnoreCase("AUTO")) return "AUTO_TEAM";
        if (type.equalsIgnoreCase("HOME") && amount > 50000) return "SENIOR_HOME_TEAM";
        if (type.equalsIgnoreCase("HEALTH")) return "HEALTH_TEAM";
        return "GENERAL_TEAM";
    }
}
