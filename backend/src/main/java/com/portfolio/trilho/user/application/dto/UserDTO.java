package com.portfolio.trilho.user.application.dto;

import java.time.Instant;

public record UserDTO(
      String name,
      String email,
      Instant createdAt,
      String createdBy,
      Instant updateAt,
      String updatedAt
){
}
