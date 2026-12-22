package com.bookingplatform.user.common;

public class EmailAlreadyExistsException extends RuntimeException{
    public EmailAlreadyExistsException(){
        super("Email already registered");
    }
}