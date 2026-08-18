package com.ohuu.hseq.usuarios.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para crear o actualizar un {@code Usuario}.
 *
 * <p>Aplica las reglas de validacion y sanitizacion de datos
 * definidas en la politica 6.2 (Integridad) del Documento Maestro:
 * toda entrada del cliente se valida antes de llegar a la capa de
 * dominio, previniendo datos inconsistentes.</p>
 *
 * @param nombre  nombre completo del usuario (obligatorio)
 * @param celular numero de celular (obligatorio, solo digitos)
 * @param correo  correo electronico valido (obligatorio y unico)
 * @author Estudiante de Desarrollo de Software
 * @version 1.0.0
 */
public record UsuarioRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        String nombre,

        @NotBlank(message = "El celular es obligatorio")
        @Pattern(regexp = "^[0-9]{7,15}$",
                 message = "El celular debe contener entre 7 y 15 digitos numericos")
        String celular,

        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "El correo debe tener un formato valido")
        @Size(max = 120, message = "El correo no puede superar los 120 caracteres")
        String correo
) {
}
