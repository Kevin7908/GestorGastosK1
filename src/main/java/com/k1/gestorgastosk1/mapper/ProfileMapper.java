package com.k1.gestorgastosk1.mapper;

import com.k1.gestorgastosk1.dto.ProfileRequestDTO;
import com.k1.gestorgastosk1.dto.ProfileResponseDTO;
import com.k1.gestorgastosk1.model.Profile;

public class ProfileMapper {

    public static Profile toEntity(ProfileRequestDTO dto) {
        Profile profile = new Profile();
        profile.setFullName(dto.fullName());
        profile.setEmail(dto.email());
        profile.setPassword(dto.password());
        profile.setProfilePicture(dto.profilePicture());
        return profile;
    }

    public static ProfileResponseDTO toDTO(Profile profile) {
        return new ProfileResponseDTO(
                profile.getId(),
                profile.getFullName(),
                profile.getEmail(),
                profile.getProfilePicture(),
                profile.getCreatedAt(),
                profile.getUpdatedAt()
        );
    }

    private ProfileMapper() {}
}
