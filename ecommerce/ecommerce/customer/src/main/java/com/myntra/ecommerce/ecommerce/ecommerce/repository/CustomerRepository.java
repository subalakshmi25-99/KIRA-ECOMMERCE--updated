package com.myntra.ecommerce.ecommerce.ecommerce.repository;

import com.myntra.ecommerce.ecommerce.ecommerce.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {
    boolean existsByEmailOrPhoneNumber(String email, long phoneNumber);

}
