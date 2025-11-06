package com.example.smartcashout;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.smartcashout.user.model.User;
import com.example.smartcashout.user.model.User.UserRole;
import com.example.smartcashout.user.repository.UserRepo;

@SpringBootApplication
public class SmartCashOutApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartCashOutApplication.class, args);
	}
    @Bean
    CommandLineRunner createDefaultUsers(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        return args -> {

            // Check if less than 2 users exist
            if (userRepo.count() < 2) {

                User admin = new User();
                admin.setUsername("admin");
                admin.setEmail("admin@mail.fr");
                admin.setPassword(passwordEncoder.encode("123"));
                admin.setRole(UserRole.ADMIN);

                User glen1 = new User();
                glen1.setUsername("glen1");
                glen1.setEmail("gl1@mail.fr");
                glen1.setPassword(passwordEncoder.encode("123"));
                glen1.setRole(UserRole.MEMBER);

                User glen2 = new User();
                glen2.setUsername("glen2");
                glen2.setEmail("gl2@mail.fr");
                glen2.setPassword(passwordEncoder.encode("123"));
                glen2.setRole(UserRole.MEMBER);

                User glen3 = new User();
                glen3.setUsername("glen3");
                glen3.setEmail("gl3@mail.fr");
                glen3.setPassword(passwordEncoder.encode("123"));
                glen3.setRole(UserRole.MEMBER);

                userRepo.save(admin);
                userRepo.save(glen1);
                userRepo.save(glen2);
                userRepo.save(glen3);

                System.out.println("✅ Default users created.");
            }
		};
	}
}
