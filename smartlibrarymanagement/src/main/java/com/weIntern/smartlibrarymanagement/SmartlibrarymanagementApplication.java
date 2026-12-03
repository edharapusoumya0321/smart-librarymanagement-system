package com.weIntern.smartlibrarymanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SmartlibrarymanagementApplication {

    public static void main(String[] args) {

        // Generate BCrypt password for librarian
        String encodedPassword =
                new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder()
                .encode("Library@123");

        System.out.println("==================================");
        System.out.println("LIBRARIAN ENCODED PASSWORD:");
        System.out.println(encodedPassword);
        System.out.println("==================================");

        SpringApplication.run(SmartlibrarymanagementApplication.class, args);
    }
}
