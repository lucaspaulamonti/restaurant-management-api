package io.github.lucaspaulamonti.restaurantmanagement.validator;

import io.github.lucaspaulamonti.restaurantmanagement.exception.CommonPasswordException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.PasswordRequiredException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.PasswordTooLongException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.PasswordTooShortException;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class PasswordValidator {
    private static final int MIN_LENGTH = 15;
    private static final int BCRYPT_MAX_BYTES = 72;

    private final Set<String> commonPasswords;

    public PasswordValidator() throws IOException {
        commonPasswords = new ClassPathResource("common-passwords.txt")
                .getContentAsString(StandardCharsets.UTF_8)
                .lines()
                .map(line -> line.strip().toLowerCase(Locale.ROOT))
                .collect(Collectors.toUnmodifiableSet());
    }

    public void validate(String password, String username, String email){
        if (password == null || password.isBlank()) {
            throw new PasswordRequiredException();
        }
        if (password.codePointCount(0, password.length()) < MIN_LENGTH) {
            throw new PasswordTooShortException(MIN_LENGTH);
        }
        if (password.getBytes(StandardCharsets.UTF_8).length > BCRYPT_MAX_BYTES) {
            throw new PasswordTooLongException(BCRYPT_MAX_BYTES);
        }
        if (commonPasswords.contains(password.toLowerCase(Locale.ROOT))
                || password.equalsIgnoreCase(username)
                || password.equalsIgnoreCase(email)) {
            throw new CommonPasswordException();
        }
    }
}
