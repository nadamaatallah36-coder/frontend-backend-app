package com.codewithme.bridgesapp1;

import com.codewithme.bridgesapp1.model.User;
import com.codewithme.bridgesapp1.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Create default admin if not exists
        if (!userRepository.existsByEmail("admin@bridges.tn")) {
            User admin = new User();
            admin.setEmail("admin@bridges.tn");
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ADMIN");
            admin.setFullName("System Administrator");
            admin.setActive(true);
            userRepository.save(admin);
            System.out.println("Default admin created!");
        }

        // Create default gestionnaire if not exists
        if (!userRepository.existsByEmail("gestionnaire@bridges.tn")) {
            User gestionnaire = new User();
            gestionnaire.setEmail("gestionnaire@bridges.tn");
            gestionnaire.setUsername("gestionnaire");
            gestionnaire.setPassword(passwordEncoder.encode("gest123"));
            gestionnaire.setRole("GESTIONNAIRE");
            gestionnaire.setFullName("Default Gestionnaire");
            gestionnaire.setActive(true);
            userRepository.save(gestionnaire);
            System.out.println("Default gestionnaire created!");
        }
    }
}