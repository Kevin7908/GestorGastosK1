package com.k1.gestorgastosk1.dto;

import java.time.LocalDateTime;

public record ProfileResponseDTO(
    Long id,
    String fullName,
    String email,
    String profilePicture,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {
}
