package io.github.lucaspaulamonti.restaurantmanagement.exception;

public class PasswordTooShortException extends RuntimeException {
    public PasswordTooShortException(int minLength) {
        super("Password must be at least " + minLength + " characters");
    }
}
