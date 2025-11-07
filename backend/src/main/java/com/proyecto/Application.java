package com.proyecto;

import com.proyecto.model.Role;
import com.proyecto.model.User;
import com.proyecto.repository.RoleRepository;
import com.proyecto.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

@SpringBootApplication
public class Application {
    private static final Logger log = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CommandLineRunner seed(UserRepository users, RoleRepository roles, PasswordEncoder encoder) {
        return args -> {
            if (roles.findByName("ROLE_ADMIN").isEmpty()) {
                roles.save(new Role(null, "ROLE_ADMIN"));
            }
            if (roles.findByName("ROLE_USER").isEmpty()) {
                roles.save(new Role(null, "ROLE_USER"));
            }
            Optional<User> admin = users.findByUsername("admin");
            if (admin.isEmpty()) {
                User u = new User();
                u.setUsername("admin");
                u.setPassword(encoder.encode("admin123"));
                u.getRoles().add(roles.findByName("ROLE_ADMIN").get());
                u.getRoles().add(roles.findByName("ROLE_USER").get());
                users.save(u);
                log.info("Admin user created: admin/admin123");
            }
        };
    }
}

