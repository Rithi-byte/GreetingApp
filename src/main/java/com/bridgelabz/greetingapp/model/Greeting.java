package com.bridgelabz.greetingapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity                       // one object = one row in the greeting table
public class Greeting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // database creates the id
    private Long id;

    @Column(nullable = false)
    private String message;

    // JPA needs a no-argument constructor
    public Greeting() {
    }

    public Greeting(String message) {
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
