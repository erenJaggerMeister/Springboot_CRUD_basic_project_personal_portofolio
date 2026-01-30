package com.example.CRUD.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class ShopAlreadyExistsException extends RuntimeException {
    public ShopAlreadyExistsException(String message){
        super(message);
    }
}
