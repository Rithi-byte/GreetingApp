package com.bridgelabz.greetingapp.controller;

import com.bridgelabz.greetingapp.dto.MessageDTO;
import com.bridgelabz.greetingapp.dto.UserDTO;
import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.service.GreetingService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController                  // return values are converted to JSON
@RequestMapping("/greeting")     // common start of every URL here
public class GreetingController {

    private final GreetingService greetingService;

    // Spring passes the service in (constructor injection)
    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    /*
    Using GreetingController return JSON for different HTTP Methods
    */
    @GetMapping
    public MessageDTO getGreeting() {
        return new MessageDTO("Hello from GET Method");
    }

    @PostMapping
    public MessageDTO postGreeting() {
        return new MessageDTO("Hello from POST Method");
    }

    @PutMapping
    public MessageDTO putGreeting() {
        return new MessageDTO("Hello from PUT Method");
    }

    @DeleteMapping
    public MessageDTO deleteGreeting() {
        return new MessageDTO("Hello from DELETE Method");
    }

    /*
    Extend GreetingController to use Services Layer to get Simple Greeting message "Hello World"
    */
    @GetMapping("/service")
    public MessageDTO getSimpleGreeting() {
        return new MessageDTO(greetingService.getGreeting());
    }

    /*
    Ability for the Greeting App to give Greeting message with
    1. User First Name and Last Name or
    2. With just First Name or Last Name based on User attributes provided or
    3. Just Hello World
    */
    @PostMapping("/message")
    public MessageDTO getUserGreeting(@RequestBody UserDTO user) {
        return new MessageDTO(greetingService.getGreeting(user));
    }

    /*
    Ability for the Greeting App to save the Greeting Message in the Repository
    */
    @PostMapping("/save")
    @ResponseStatus(HttpStatus.CREATED)      // 201
    public Greeting saveGreeting(@RequestBody UserDTO user) {
        return greetingService.saveGreeting(user);
    }

    /*
    Ability for the Greeting App to find a Greeting Message by Id in the Repository
    */
    @GetMapping("/{id}")
    public Greeting findGreeting(@PathVariable Long id) {
        return greetingService.findGreeting(id);
    }

    /*
    Ability for the Greeting App to List all the Greeting Messages in the Repository
    */
    @GetMapping("/all")
    public List<Greeting> findAllGreetings() {
        return greetingService.findAllGreetings();
    }

    /*
    Ability for the Greeting App to Edit a Greeting Message in the Repository
    */
    @PutMapping("/{id}")
    public Greeting editGreeting(@PathVariable Long id, @RequestBody MessageDTO body) {
        return greetingService.editGreeting(id, body.message());
    }

    /*
    Ability for the Greeting App to delete a Greeting Message in the Repository
    */
    @DeleteMapping("/{id}")
    public MessageDTO deleteGreeting(@PathVariable Long id) {
        greetingService.deleteGreeting(id);
        return new MessageDTO("Greeting deleted with id " + id);
    }
}
