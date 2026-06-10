package com.k1.gestorgastosk1.mapper;

import com.k1.gestorgastosk1.dto.PerfilRequestDTO;
import com.k1.gestorgastosk1.dto.PerfilResponseDTO;
import com.k1.gestorgastosk1.model.Perfil;

public class PerfilMapper {

    public static Perfil toEntity(PerfilRequestDTO dto) {
        Perfil perfil = new Perfil();
        perfil.setNombreCompleto(dto.nombreCompleto());
        perfil.setCorreo(dto.correo());
        perfil.setPassword(dto.password());
        perfil.setFotoPerfil(dto.fotoPerfil());
        return perfil;
    }

    public static PerfilResponseDTO toDTO(Perfil perfil) {
        return new PerfilResponseDTO(
                perfil.getId(),
                perfil.getNombreCompleto(),
                perfil.getCorreo(),
                perfil.getFotoPerfil(),
                perfil.getCreadoEn(),
                perfil.getActualizadoEn()
        );
    }

    private PerfilMapper() {}
}
