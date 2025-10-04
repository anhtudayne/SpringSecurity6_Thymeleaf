package org.example.springsecurity6_thymeleaf.repository;

import org.example.springsecurity6_thymeleaf.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
