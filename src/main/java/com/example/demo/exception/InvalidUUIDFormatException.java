package com.example.demo.exception;

public class InvalidUUIDFormatException extends RuntimeException {
    public InvalidUUIDFormatException(String message){
        super(message);
    }
}
