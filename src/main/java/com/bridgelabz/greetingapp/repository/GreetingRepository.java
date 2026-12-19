package com.bridgelabz.greetingapp.repository;

import com.bridgelabz.greetingapp.model.Greeting;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository already provides save, findById, findAll and deleteById
public interface GreetingRepository extends JpaRepository<Greeting, Long> {
}
