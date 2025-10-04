package org.example.springsecurity6_thymeleaf.controller;

import org.example.springsecurity6_thymeleaf.dto.ApiResponse;
import org.example.springsecurity6_thymeleaf.dto.RegisterRequest;
import org.example.springsecurity6_thymeleaf.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Validated
public class AuthController {
    private final UserService userService;
    
    public AuthController(UserService userService) {
        this.userService = userService;
    }
    
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody RegisterRequest req) {
        // Kiểm tra username đã tồn tại
        if (userService.existsByUsername(req.username())) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Username đã tồn tại"));
        }
        
        // Kiểm tra email đã tồn tại
        if (userService.existsByEmail(req.email())) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Email đã tồn tại"));
        }
        
        try {
            // Tạo user mới
            userService.createUser(req.username(), req.email(), req.password());
            return ResponseEntity.ok(new ApiResponse(true, "Tạo tài khoản thành công"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ApiResponse(false, "Có lỗi xảy ra: " + e.getMessage()));
        }
    }
    
    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication auth) {
        if (auth == null) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse(false, "Chưa đăng nhập"));
        }
        
        return ResponseEntity.ok(Map.of(
                "username", auth.getName(),
                "authorities", auth.getAuthorities()
        ));
    }
}
