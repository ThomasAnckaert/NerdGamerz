package com.spring.NerdGamerz;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;

class PasswordGeneratorTest {
    @Test
    void generate() {
        System.out.println(Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8().encode("boule123"));
    }
}
