package com.acme.ecommerce.auth.security;

import java.util.Locale;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public final class PasswordEncoderFactory {
    private PasswordEncoderFactory() {}

    public static PasswordEncoder get(String algorithm) {
        String algo = algorithm == null ? "bcrypt" : algorithm.toLowerCase(Locale.ROOT);
        switch (algo) {
            case "argon2":
                return Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
            case "bcrypt":
            default:
                return new BCryptPasswordEncoder();
        }
    }
}


