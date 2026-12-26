package io.github.lucaspaulamonti.restaurantmanagement.exception;

public class SamePasswordException extends RuntimeException {
    public SamePasswordException() {
        super("New password must be different from the current password");
    }
}
