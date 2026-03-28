package org.jsp.monetizationservice.service;

import org.jsp.monetizationservice.dto.AppresponseDTO;

import java.util.Map;

public interface MonetizationService {

    AppresponseDTO processAllocateMonetization(Map<String,Object> plan);
}
