package com.learning.scratch;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;

public class HashGenTest {

    @Test
    public void generateHashes() {
        Argon2PasswordEncoder encoder = Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
        System.out.println("====== ARGON2 HASHES ======");
        System.out.println("Admin@123 -> " + encoder.encode("Admin@123"));
        System.out.println("Staff@123 -> " + encoder.encode("Staff@123"));
        System.out.println("User@123  -> " + encoder.encode("User@123"));
        System.out.println("===========================");
    }
}
