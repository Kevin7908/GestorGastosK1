package com.k1.gestorgastosk1.dto;

import java.time.LocalDateTime;

public record PerfilResponseDTO(
    Long id,
    String nombreCompleto,
    String correo,
    String fotoPerfil,
    LocalDateTime creadoEn,
    LocalDateTime actualizadoEn) {
}
