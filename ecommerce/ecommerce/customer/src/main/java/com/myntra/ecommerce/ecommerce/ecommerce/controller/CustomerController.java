package com.myntra.ecommerce.ecommerce.ecommerce.controller;

import com.myntra.ecommerce.ecommerce.ecommerce.request.CustomerRegisterRequest;
import com.myntra.ecommerce.ecommerce.ecommerce.response.SuccessResponse;
import com.myntra.ecommerce.ecommerce.ecommerce.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
@Slf4j
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/register")
    public ResponseEntity<SuccessResponse> register(@RequestBody CustomerRegisterRequest request){

        log.info("Hit CustomerController{}",request);

        String id=customerService.register(request);

        SuccessResponse successResponse=new SuccessResponse();
        successResponse.setMessage("customer register with id:"+id);
        successResponse.setError(false);
        successResponse.setDateTime(LocalDateTime.now());
        successResponse.setData(null);
        successResponse.setHttpStatus(HttpStatus.OK);

        return ResponseEntity.status(successResponse.getHttpStatus()).body(successResponse);
    }

}
