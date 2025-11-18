package com.myntra.ecommerce.client;

import com.myntra.ecommerce.response.SuccessResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(name="fraud-check-service")
public interface FraudCheckClient {

    @RequestMapping("/api/v1/fraud-check")
    public SuccessResponse checkFraudulent(@RequestParam("email") String email, @RequestParam("phoneNumber") String phoneNumber);
}
