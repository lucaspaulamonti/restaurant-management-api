package io.github.lucaspaulamonti.restaurantmanagement.exception;

public class CommonPasswordException extends RuntimeException {
    public CommonPasswordException() {
        super("Password is too common or matches your username or email");
    }
}
