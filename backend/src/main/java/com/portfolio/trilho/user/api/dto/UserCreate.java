package com.portfolio.trilho.user.api.dto;

public record UserCreate(
        String name,
        String email,
        String password
) {
}
