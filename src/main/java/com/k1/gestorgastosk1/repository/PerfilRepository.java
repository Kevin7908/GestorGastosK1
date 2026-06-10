package com.k1.gestorgastosk1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.k1.gestorgastosk1.model.Perfil;

public interface PerfilRepository extends JpaRepository<Perfil, Long>{
    public Optional<Perfil> findByCorreo(String correo);
}
