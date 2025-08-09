package com.smartparking.exceptions;

public class InvalidMobileNumber extends RuntimeException {
    public InvalidMobileNumber(String message) {
        super(message);
    }
}
