package org.example.springsecurity6_thymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @GetMapping("/")
    public String index() { 
        return "index"; 
    }
    
    @GetMapping("/admin")
    public String admin() { 
        return "admin"; 
    }
    
    @GetMapping("/login")
    public String login() { 
        return "login"; 
    }
}
