package com.k1.gestorgastosk1.controller;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.k1.gestorgastosk1.dto.ProfileRequestDTO;
import com.k1.gestorgastosk1.dto.ProfileResponseDTO;
import com.k1.gestorgastosk1.service.ProfileService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/perfiles")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @PostMapping
    public ResponseEntity<ProfileResponseDTO> registerProfile(@Valid @RequestBody ProfileRequestDTO dto) {
        ProfileResponseDTO profile = profileService.registerProfile(dto);

        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(profile.id())
            .toUri();

        return ResponseEntity.created(location).body(profile);
    }

    @GetMapping("/activo")
    public ResponseEntity<String> activateProfile(@RequestParam String activationToken) {
        boolean isActive = profileService.activateProfile(activationToken);
        if (!isActive) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Token de activacion no encontrado o ya ha sido usado");
        }
        return ResponseEntity.ok("Perfil activado exitosamente");
    }
}
