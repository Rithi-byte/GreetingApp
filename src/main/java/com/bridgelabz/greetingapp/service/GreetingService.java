package com.bridgelabz.greetingapp.service;

import com.bridgelabz.greetingapp.dto.UserDTO;
import com.bridgelabz.greetingapp.exception.GreetingNotFoundException;
import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.repository.GreetingRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service      // business logic lives here, not in the controller
public class GreetingService {

    private final GreetingRepository greetingRepository;

    // Spring passes the repository in (constructor injection)
    public GreetingService(GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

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

    public Greeting saveGreeting(UserDTO user) {
        return greetingRepository.save(new Greeting(getGreeting(user)));
    }

    public Greeting findGreeting(Long id) {
        return greetingRepository.findById(id).orElseThrow(() -> new GreetingNotFoundException(id));
    }

    public List<Greeting> findAllGreetings() {
        return greetingRepository.findAll();
    }

    public Greeting editGreeting(Long id, String message) {
        if (message == null || message.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Message is required");      // 400
        }
        Greeting greeting = findGreeting(id);      // 404 if it does not exist
        greeting.setMessage(message);
        return greetingRepository.save(greeting);      // has an id, so save() updates the row
    }

    public void deleteGreeting(Long id) {
        greetingRepository.delete(findGreeting(id));      // 404 if it does not exist
    }
}
