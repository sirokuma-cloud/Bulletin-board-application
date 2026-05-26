package com.example.board.service.exception;

public class UnauthorizedPostAccessException extends RuntimeException {

    public UnauthorizedPostAccessException(String message) {
        super(message);
    }
}