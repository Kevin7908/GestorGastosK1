package com.k1.gestorgastosk1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.k1.gestorgastosk1.model.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
    Optional<Profile> findByEmail(String email);
    Optional<Profile> findByActivationToken(String activationToken);
}
