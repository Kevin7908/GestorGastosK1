package com.k1.gestorgastosk1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PerfilRequestDTO(

     @NotBlank(message = "El nombre no debe estar vacio")
     @Size(min = 3, max = 100, message = "El nombre debe contener al menos {min} caracteres y máximo {max}")
     String nombreCompleto,

     @NotBlank(message = "El correo no debe estar vacio")
     @Email
     @Size(min = 15, max = 150, message = "El correo debe contener al menos {min} caracteres y máximo {max}")
     String correo,

     @NotBlank(message = "La contraseña debe contener al menos {min} caracteres y máximo {max}")
     @Size(min = 8, max = 255)
     String password,

     @Size(max = 255)
     String fotoPerfil

) {}
