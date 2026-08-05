package com.k1.gestorgastosk1.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.k1.gestorgastosk1.dto.ProfileRequestDTO;
import com.k1.gestorgastosk1.dto.ProfileResponseDTO;
import com.k1.gestorgastosk1.mapper.ProfileMapper;
import com.k1.gestorgastosk1.model.Profile;
import com.k1.gestorgastosk1.repository.ProfileRepository;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final EmailService emailService;

    public ProfileServiceImpl(ProfileRepository profileRepository, EmailService emailService) {
        this.profileRepository = profileRepository;
        this.emailService = emailService;
    }

    @Override
    @Transactional
    public ProfileResponseDTO registerProfile(ProfileRequestDTO dto) {
        Profile profile = ProfileMapper.toEntity(dto);
        profile.setActivationToken(UUID.randomUUID().toString());
        profileRepository.save(profile);

        String activationLink = "http://localhost:8080/perfiles/activo?activationToken=" + profile.getActivationToken();
        String subject = "Codigo de activacion";
        String body = "Presione el siguiente link para activar su cuenta:\n\n" + activationLink;
        emailService.sendEmail(profile.getEmail(), subject, body);

        return ProfileMapper.toDTO(profile);
    }

    @Override
    public boolean activateProfile(String activationToken) {
        return profileRepository.findByActivationToken(activationToken)
            .map(profile -> {
                profile.setActive(true);
                profileRepository.save(profile);
                return true;
            }).orElse(false);
    }
}
