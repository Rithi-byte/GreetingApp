package com.bridgelabz.greetingapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)      // sends 404 when this is thrown
public class GreetingNotFoundException extends RuntimeException {
    public GreetingNotFoundException(Long id) {
        super("Greeting not found with id " + id);
    }
}
