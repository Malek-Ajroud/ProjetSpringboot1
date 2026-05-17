package com.hiddenspots.config;

import com.hiddenspots.model.Role;
import com.hiddenspots.model.User;
import com.hiddenspots.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.findByEmail("admin@hiddenspots.com").isEmpty()) {
            User admin = new User();
            admin.setNom("Admin");
            admin.setEmail("admin@hiddenspots.com");
            admin.setMotDePasse(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);
            System.out.println("✅ Admin créé : admin@hiddenspots.com / admin123");
        }
    }
}