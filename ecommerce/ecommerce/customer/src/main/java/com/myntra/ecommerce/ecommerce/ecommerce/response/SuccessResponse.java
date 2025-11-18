package com.myntra.ecommerce.ecommerce.ecommerce.response;


import lombok.Data;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data

public class SuccessResponse {
    private String message;
    private boolean error;
    private HttpStatus httpStatus;
    private LocalDateTime dateTime;
    private Object data;


}
