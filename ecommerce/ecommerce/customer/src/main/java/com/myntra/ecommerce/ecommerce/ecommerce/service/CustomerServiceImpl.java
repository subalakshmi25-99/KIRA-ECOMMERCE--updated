package com.myntra.ecommerce.ecommerce.ecommerce.service;

import com.myntra.ecommerce.client.FraudCheckClient;
import com.myntra.ecommerce.ecommerce.ecommerce.entity.Customer;
import com.myntra.ecommerce.ecommerce.ecommerce.repository.CustomerRepository;
import com.myntra.ecommerce.ecommerce.ecommerce.request.CustomerRegisterRequest;
import com.myntra.ecommerce.response.SuccessResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService{

    private final CustomerRepository customerRepository;
    private final RestTemplate restTemplate;
    private final FraudCheckClient fraudCheckClient;

    @Override
    public String register(CustomerRegisterRequest request) {

        log.info("Hit CustomerServiceImpl{}",request);

        boolean exists=customerRepository.existsByEmailOrPhoneNumber(
                request.getEmail(),
                request.getPhoneNumber()
        );
        if(exists){
            return "Customer already registered";
        }

        //SuccessResponse successResponse = restTemplate.getForObject("http://localhost:8081/api/v1/fraud-check?email=" + request.getEmail() + "&phoneNumber=" + request.getPhoneNumber(), SuccessResponse.class);

        SuccessResponse successResponse=fraudCheckClient.checkFraudulent(request.getEmail(),String.valueOf(request.getPhoneNumber()));


        if(!(boolean) successResponse.getData()){

            Customer customer = Customer.builder()
                    .phoneNumber(request.getPhoneNumber())
                    .email(request.getEmail())
                    .firstname(request.getFirstname())
                    .lastname(request.getLastname())
                    .build();

            return customerRepository.save(customer).getCustomerId()+"";

        }



        return "Customer is fraud";
    }
}
