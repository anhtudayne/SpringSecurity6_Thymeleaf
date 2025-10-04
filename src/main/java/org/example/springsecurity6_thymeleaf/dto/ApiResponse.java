package org.example.springsecurity6_thymeleaf.dto;

public record ApiResponse(
    boolean success,
    String message
) {}
