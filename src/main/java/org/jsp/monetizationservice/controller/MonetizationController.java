package org.jsp.monetizationservice.controller;

import org.jsp.monetizationservice.dto.AppresponseDTO;
import org.jsp.monetizationservice.service.MonetizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MonetizationController {

    @Autowired
    private MonetizationService monetizationService;

    @PostMapping("/allocateMonetization")
    public AppresponseDTO processAllocateMonetization(@RequestBody Map<String,Object> plan) {
        return monetizationService.processAllocateMonetization(plan);
    }
}
