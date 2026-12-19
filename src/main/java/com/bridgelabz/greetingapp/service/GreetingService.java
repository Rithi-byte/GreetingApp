package com.bridgelabz.greetingapp.service;

import com.bridgelabz.greetingapp.dto.UserDTO;
import org.springframework.stereotype.Service;

@Service      // business logic lives here, not in the controller
public class GreetingService {

    public String getGreeting() {
        return "Hello World";
    }

    public String getGreeting(UserDTO user) {
        boolean hasFirst = user.getFirstName() != null && !user.getFirstName().isBlank();
        boolean hasLast = user.getLastName() != null && !user.getLastName().isBlank();

        if (hasFirst && hasLast) return "Hello " + user.getFirstName() + " " + user.getLastName();
        if (hasFirst) return "Hello " + user.getFirstName();
        if (hasLast) return "Hello " + user.getLastName();
        return getGreeting();      // no name given
    }
}
