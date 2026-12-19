package com.bridgelabz.greetingapp.service;

import org.springframework.stereotype.Service;

@Service      // business logic lives here, not in the controller
public class GreetingService {

    public String getGreeting() {
        return "Hello World";
    }
}
