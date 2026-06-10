package com.k1.gestorgastosk1.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.k1.gestorgastosk1.dto.PerfilRequestDTO;
import com.k1.gestorgastosk1.dto.PerfilResponseDTO;
import com.k1.gestorgastosk1.service.PerfilService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/perfiles")
public class ProfileController {
    private final PerfilService perfilService;

    public ProfileController(PerfilService perfilService) {
        this.perfilService = perfilService;
    }

    @PostMapping
    public ResponseEntity<PerfilResponseDTO> registrarPerfil(@Valid @RequestBody PerfilRequestDTO dto){
        PerfilResponseDTO perfil = perfilService.registrarPerfil(dto);

        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(perfil.id())
            .toUri();

        return ResponseEntity.created(location).body(perfil);
    }
    
}
