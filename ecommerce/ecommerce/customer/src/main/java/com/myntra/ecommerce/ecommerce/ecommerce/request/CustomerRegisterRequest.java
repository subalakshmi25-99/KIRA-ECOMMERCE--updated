package com.myntra.ecommerce.ecommerce.ecommerce.request;

import lombok.Data;



@Data
public class CustomerRegisterRequest {

    private String firstname;
    private String lastname;
    private String email;
    private long phoneNumber;
}
