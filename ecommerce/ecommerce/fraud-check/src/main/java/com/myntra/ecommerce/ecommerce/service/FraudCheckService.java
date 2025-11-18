package com.myntra.ecommerce.ecommerce.service;

import com.myntra.ecommerce.ecommerce.response.SuccessResponse;

public interface FraudCheckService {
    SuccessResponse checkFraudulent(String email, String phoneNumber);
}
