package org.example.springsecurity6_thymeleaf.config;

import org.example.springsecurity6_thymeleaf.entity.Role;
import org.example.springsecurity6_thymeleaf.entity.Users;
import org.example.springsecurity6_thymeleaf.repository.RoleRepository;
import org.example.springsecurity6_thymeleaf.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Set;

@Configuration
public class DataSeeder {
    
    @Bean
    CommandLineRunner initData(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            // Tạo roles nếu chưa tồn tại
            Role adminRole = roleRepo.findByName("ROLE_ADMIN").orElseGet(() -> {
                Role role = new Role();
                role.setName("ROLE_ADMIN");
                return roleRepo.save(role);
            });
            
            Role userRole = roleRepo.findByName("ROLE_USER").orElseGet(() -> {
                Role role = new Role();
                role.setName("ROLE_USER");
                return roleRepo.save(role);
            });

            // Tạo admin user nếu chưa tồn tại
            if (!userRepo.existsByUsername("admin")) {
                Users admin = new Users();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setEmail("admin@example.com");
                admin.setRoles(Set.of(adminRole, userRole));
                userRepo.save(admin);
                System.out.println("Admin user created: admin/admin123");
            }

            // Tạo regular user nếu chưa tồn tại
            if (!userRepo.existsByUsername("user")) {
                Users user = new Users();
                user.setUsername("user");
                user.setPassword(encoder.encode("user123"));
                user.setEmail("user@example.com");
                user.setRoles(Set.of(userRole));
                userRepo.save(user);
                System.out.println("Regular user created: user/user123");
            }
        };
    }
}
