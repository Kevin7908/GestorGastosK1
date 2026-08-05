package com.k1.gestorgastosk1.service;

import com.k1.gestorgastosk1.dto.ProfileRequestDTO;
import com.k1.gestorgastosk1.dto.ProfileResponseDTO;

public interface ProfileService {
    ProfileResponseDTO registerProfile(ProfileRequestDTO dto);
    boolean activateProfile(String activationToken);
}
