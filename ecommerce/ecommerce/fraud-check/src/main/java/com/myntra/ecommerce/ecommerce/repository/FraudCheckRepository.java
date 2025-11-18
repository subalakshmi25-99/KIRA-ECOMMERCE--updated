package com.myntra.ecommerce.ecommerce.repository;

import com.myntra.ecommerce.ecommerce.entity.FraudCheckHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FraudCheckRepository extends JpaRepository<FraudCheckHistory,Integer> {
    Optional<FraudCheckHistory> findByEmail(String email);

    Optional<FraudCheckHistory> findByPhoneNumber(long phoneNumber);
}
