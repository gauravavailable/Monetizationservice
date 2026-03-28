package org.jsp.monetizationservice.service;

import org.jsp.monetizationservice.Entity.MonetizationEntity;
import org.jsp.monetizationservice.Repository.MonetizationRepository;
import org.jsp.monetizationservice.dto.AppresponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigInteger;
import java.net.URI;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class MonetizationServiceImpl implements MonetizationService {
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private MonetizationRepository monetizationRepository;

    @Override
    public AppresponseDTO processAllocateMonetization(Map<String, Object> plan) {
        try {
            Double vestingFactor = Double.valueOf(plan.get("vestingFactor").toString());
            BigInteger id = new BigInteger(plan.get("planId").toString());
            List<MonetizationEntity> monetization = createMonetization(getAllocatedAllocations(id), vestingFactor);
            return new AppresponseDTO("200", "SUCCESS", null, monetizationRepository.saveAll(monetization));

        } catch (Exception e) {
            return new AppresponseDTO("400", "FAILURE", e.getMessage(), null);
        }
    }

    private BigInteger getAltKey() {
        return BigInteger.valueOf(ThreadLocalRandom.current().nextLong(1000, Long.MAX_VALUE));
    }

    private List<MonetizationEntity> createMonetization(List<Map<String, Object>> allocatedAllocations, Double vestingFactor) {
        List<MonetizationEntity> list = allocatedAllocations.stream()
                .map(allocation -> {
                    MonetizationEntity monetization = new MonetizationEntity();
                    monetization.setAltKey(getAltKey());
                    monetization.setCreateDate(new Date());
                    monetization.setGrantId(new BigInteger(allocation.get("alt_key").toString()));
                    Object countObj = allocation.get("allocation_count");
                    Double vesting = (countObj instanceof Number) ? ((Number) countObj).doubleValue() : 0.0;
                    monetization.setVestedOptions(vesting * vestingFactor);
                    return monetization;
                })
                .toList();
        return list;
    }

    private List<Map<String, Object>> getAllocatedAllocations(BigInteger planId) {
        try {
            String url = "http://localhost:8081/as/getByPlanId";
            URI uri = URI.create(url);
            String urlTemplate = UriComponentsBuilder.fromUri(uri)
                    .queryParam("planId", planId)
                    .encode()
                    .toUriString();
            List<Map<String, Object>> data = (List<Map<String, Object>>) restTemplate.getForObject(urlTemplate, AppresponseDTO.class).getData();
            return data;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return null;
        }
    }

}
