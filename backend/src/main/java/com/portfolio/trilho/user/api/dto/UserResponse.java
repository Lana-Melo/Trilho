package com.portfolio.trilho.user.api.dto;

import java.time.Instant;

public record UserResponse(
        String name,
        String email,
        Instant createdAt,
        String createdBy,
        Instant updateAt,
        String updateBy
) {
}
