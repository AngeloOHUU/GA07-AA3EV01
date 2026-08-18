package com.ohuu.hseq.usuarios.dto;

import com.ohuu.hseq.usuarios.entity.Usuario;
import java.time.LocalDateTime;

/**
 * DTO de salida con la informacion publica de un {@code Usuario}.
 *
 * <p>Evita exponer la entidad de persistencia directamente en la
 * API REST (principio de encapsulamiento entre capas).</p>
 *
 * @param idUsuario     identificador unico del usuario
 * @param nombre        nombre completo
 * @param celular       numero de celular
 * @param correo        correo electronico
 * @param estadoActivo  estado del usuario (activo / inactivo)
 * @param fechaRegistro fecha y hora de registro
 * @author Estudiante de Desarrollo de Software
 * @version 1.0.0
 */
public record UsuarioResponse(
        Long idUsuario,
        String nombre,
        String celular,
        String correo,
        Boolean estadoActivo,
        LocalDateTime fechaRegistro
) {

    /**
     * Convierte una entidad {@link Usuario} en su representacion DTO.
     *
     * @param usuario entidad de persistencia a transformar
     * @return instancia de {@code UsuarioResponse}
     */
    public static UsuarioResponse desdeEntidad(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getCelular(),
                usuario.getCorreo(),
                usuario.getEstadoActivo(),
                usuario.getFechaRegistro()
        );
    }
}
