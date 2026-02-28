package com.bank.exception;

public class ExceedsLimitException extends Exception {

    public ExceedsLimitException(String message) {
        super(message);
    }
}