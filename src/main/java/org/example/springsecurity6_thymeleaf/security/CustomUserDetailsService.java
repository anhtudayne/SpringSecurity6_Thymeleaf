package org.example.springsecurity6_thymeleaf.security;

import org.example.springsecurity6_thymeleaf.entity.Users;
import org.example.springsecurity6_thymeleaf.repository.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepo;
    
    public CustomUserDetailsService(UserRepository userRepo) { 
        this.userRepo = userRepo; 
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users u = userRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Not found: " + username));
        return new CustomUserDetails(u);
    }
}
