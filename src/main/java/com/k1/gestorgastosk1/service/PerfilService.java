package com.k1.gestorgastosk1.service;

import com.k1.gestorgastosk1.dto.PerfilRequestDTO;
import com.k1.gestorgastosk1.dto.PerfilResponseDTO;

public interface PerfilService {
    public PerfilResponseDTO registrarPerfil(PerfilRequestDTO dto);
}
