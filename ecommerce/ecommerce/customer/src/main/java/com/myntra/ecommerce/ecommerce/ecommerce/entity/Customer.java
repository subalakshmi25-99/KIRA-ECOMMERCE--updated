package com.myntra.ecommerce.ecommerce.ecommerce.entity;

import lombok.*;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private  int customerId;
    private String firstname;
    private String lastname;
    private String email;
    private long phoneNumber;
}
