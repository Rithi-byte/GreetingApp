package com.bridgelabz.greetingapp.dto;

// Spring converts this to JSON: {"message": "..."}
public record MessageDTO(String message) {
}
