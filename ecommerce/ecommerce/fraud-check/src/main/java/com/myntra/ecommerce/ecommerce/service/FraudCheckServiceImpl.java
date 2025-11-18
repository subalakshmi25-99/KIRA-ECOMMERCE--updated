package com.myntra.ecommerce.ecommerce.service;

import com.myntra.ecommerce.ecommerce.entity.FraudCheckHistory;
import com.myntra.ecommerce.ecommerce.repository.FraudCheckRepository;
import com.myntra.ecommerce.ecommerce.response.SuccessResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class FraudCheckServiceImpl implements FraudCheckService{

    private final FraudCheckRepository fraudCheckRepository;

    @Override
    public SuccessResponse checkFraudulent(String email, String phoneNumber) {

        log.info("Hit FraudCheckServiceImpl{}",email+" "+phoneNumber);

        Optional<FraudCheckHistory> byEmail = fraudCheckRepository.findByEmail(email);
        Optional<FraudCheckHistory> byPhoneNumber = fraudCheckRepository.findByPhoneNumber(Long.parseLong(phoneNumber));

        SuccessResponse successResponse=new SuccessResponse();

        if(byEmail.isPresent()){
            FraudCheckHistory fraudCheckHistory = byEmail.get();
            if(fraudCheckHistory.isFraudulent()){

                successResponse.setData(true);
                return successResponse;
            }
        }

        FraudCheckHistory fraudCheckHistory = FraudCheckHistory.builder().
                isFraudulent(false).
                email(email).
                phoneNumber(Long.parseLong(phoneNumber)).build();


        fraudCheckRepository.save(fraudCheckHistory);
        successResponse.setData(false);

        return successResponse;
    }
}
