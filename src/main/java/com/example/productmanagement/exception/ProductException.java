package com.example.productmanagement.exception;

public class ProductException extends RuntimeException {
    private Integer statusCode;

    public ProductException(String message) {
        super(message);
        this.statusCode = 500;
    }

    public ProductException(Integer statusCode, String message) {
        super(message);
        this.statusCode = statusCode;
    }

    public Integer getStatusCode() {
        return statusCode;
    }
}
