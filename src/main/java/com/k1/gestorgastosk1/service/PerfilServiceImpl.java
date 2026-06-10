package com.k1.gestorgastosk1.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.k1.gestorgastosk1.dto.PerfilRequestDTO;
import com.k1.gestorgastosk1.dto.PerfilResponseDTO;
import com.k1.gestorgastosk1.mapper.PerfilMapper;
import com.k1.gestorgastosk1.model.Perfil;
import com.k1.gestorgastosk1.repository.PerfilRepository;

@Service
public class PerfilServiceImpl implements PerfilService{

    private final PerfilRepository perfilRepository;

    public PerfilServiceImpl(PerfilRepository perfilRepository) {
        this.perfilRepository = perfilRepository;
    }

    @Override
    @Transactional
    public PerfilResponseDTO registrarPerfil(PerfilRequestDTO dto){
        Perfil perfil = PerfilMapper.toEntity(dto);
        perfil.setTokenActivacion(UUID.randomUUID().toString());
        perfilRepository.save(perfil);
        return PerfilMapper.toDTO(perfil);
    }
    
}