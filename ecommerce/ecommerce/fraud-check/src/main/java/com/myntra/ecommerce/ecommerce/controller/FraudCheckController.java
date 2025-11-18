package com.myntra.ecommerce.ecommerce.controller;

import com.myntra.ecommerce.ecommerce.response.SuccessResponse;
import com.myntra.ecommerce.ecommerce.service.FraudCheckService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/fraud-check")
@RequiredArgsConstructor
@Slf4j
public class FraudCheckController {

    private final FraudCheckService fraudCheckService;

    @RequestMapping("")
    public SuccessResponse checkFraudulent(@RequestParam("email") String email,@RequestParam("phoneNumber") String phoneNumber){

        log.info("Hit FraudCheckController{}",email+" "+phoneNumber);
        return fraudCheckService.checkFraudulent(email,phoneNumber);


    }
}
