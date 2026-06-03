package com.demo.ss18_b4.config;

import com.demo.ss18_b4.entity.User;
import com.demo.ss18_b4.enums.Role;
import com.demo.ss18_b4.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitConfig {

    @Bean
    public CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() > 0) {
                return;
            }

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("123456"));
            admin.setEmail("admin@gmail.com");
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);

            User staff = new User();
            staff.setUsername("staff");
            staff.setPassword(passwordEncoder.encode("123456"));
            staff.setEmail("staff@gmail.com");
            staff.setRole(Role.STAFF);
            userRepository.save(staff);

            User customer = new User();
            customer.setUsername("customer");
            customer.setPassword(passwordEncoder.encode("123456"));
            customer.setEmail("customer@gmail.com");
            customer.setRole(Role.CUSTOMER);
            userRepository.save(customer);
        };
    }
}
