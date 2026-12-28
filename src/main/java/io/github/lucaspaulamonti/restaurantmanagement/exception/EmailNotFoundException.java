package io.github.lucaspaulamonti.restaurantmanagement.exception;

public class EmailNotFoundException extends RuntimeException {
    public EmailNotFoundException(String email) {
        super("User not found with email: " + email);
    }
}
