package com.example.board.service.exception;

public class PostNotFoundException extends RuntimeException {

    public PostNotFoundException() {
        super("The post was not found.");
    }
}