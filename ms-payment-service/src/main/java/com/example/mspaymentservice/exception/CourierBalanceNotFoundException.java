package com.example.mspaymentservice.exception;

public class CourierBalanceNotFoundException extends RuntimeException {
    public CourierBalanceNotFoundException(String message) {
        super(message);
    }
}
