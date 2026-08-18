package com.ohuu.hseq.usuarios.service;

import com.ohuu.hseq.usuarios.dto.UsuarioRequest;
import com.ohuu.hseq.usuarios.dto.UsuarioResponse;
import com.ohuu.hseq.usuarios.entity.Usuario;
import com.ohuu.hseq.usuarios.exception.CorreoDuplicadoException;
import com.ohuu.hseq.usuarios.exception.UsuarioNoEncontradoException;
import com.ohuu.hseq.usuarios.repository.UsuarioRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio de negocio del modulo CU-01: Gestion de Usuarios.
 *
 * <p>Implementa la logica de las operaciones CRUD sobre la entidad
 * {@link Usuario}, aplicando las reglas de negocio del Documento
 * Maestro OHUU HSEQ:</p>
 * <ul>
 *   <li>El correo electronico es unico por usuario (CU-01).</li>
 *   <li>La eliminacion se realiza como borrado logico
 *       (Soft Delete, politica 6.2 de Integridad).</li>
 * </ul>
 *
 * @author Estudiante de Desarrollo de Software
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
public class UsuarioService {

    /** Repositorio de persistencia inyectado por constructor. */
    private final UsuarioRepository usuarioRepository;

    /**
     * Registra un nuevo usuario en el sistema.
     *
     * @param solicitud datos validados del usuario a crear
     * @return DTO con la informacion del usuario creado
     * @throws CorreoDuplicadoException si el correo ya esta registrado
     */
    @Transactional
    public UsuarioResponse crearUsuario(UsuarioRequest solicitud) {
        if (usuarioRepository.existsByCorreo(solicitud.correo())) {
            throw new CorreoDuplicadoException(
                    "Ya existe un usuario registrado con el correo: " + solicitud.correo());
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre(solicitud.nombre());
        nuevoUsuario.setCelular(solicitud.celular());
        nuevoUsuario.setCorreo(solicitud.correo());

        return UsuarioResponse.desdeEntidad(usuarioRepository.save(nuevoUsuario));
    }

    /**
     * Lista todos los usuarios activos del sistema.
     *
     * @return lista de DTOs de usuarios activos
     */
    @Transactional(readOnly = true)
    public List<UsuarioResponse> listarUsuariosActivos() {
        return usuarioRepository.findByEstadoActivo(Boolean.TRUE)
                .stream()
                .map(UsuarioResponse::desdeEntidad)
                .toList();
    }

    /**
     * Lista todos los usuarios registrados, activos e inactivos.
     *
     * @return lista completa de DTOs de usuarios
     */
    @Transactional(readOnly = true)
    public List<UsuarioResponse> listarTodosLosUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioResponse::desdeEntidad)
                .toList();
    }

    /**
     * Consulta un usuario por su identificador.
     *
     * @param idUsuario identificador del usuario
     * @return DTO con la informacion del usuario
     * @throws UsuarioNoEncontradoException si el usuario no existe
     */
    @Transactional(readOnly = true)
    public UsuarioResponse obtenerUsuarioPorId(Long idUsuario) {
        return UsuarioResponse.desdeEntidad(buscarEntidadPorId(idUsuario));
    }

    /**
     * Actualiza los datos de un usuario existente.
     *
     * @param idUsuario identificador del usuario a modificar
     * @param solicitud nuevos datos validados
     * @return DTO con la informacion actualizada
     * @throws UsuarioNoEncontradoException si el usuario no existe
     * @throws CorreoDuplicadoException     si el nuevo correo pertenece a otro usuario
     */
    @Transactional
    public UsuarioResponse actualizarUsuario(Long idUsuario, UsuarioRequest solicitud) {
        Usuario usuarioExistente = buscarEntidadPorId(idUsuario);

        // Regla CU-01: el correo debe seguir siendo unico al modificar
        usuarioRepository.findByCorreo(solicitud.correo())
                .filter(encontrado -> !encontrado.getIdUsuario().equals(idUsuario))
                .ifPresent(encontrado -> {
                    throw new CorreoDuplicadoException(
                            "El correo " + solicitud.correo() + " ya esta en uso por otro usuario");
                });

        usuarioExistente.setNombre(solicitud.nombre());
        usuarioExistente.setCelular(solicitud.celular());
        usuarioExistente.setCorreo(solicitud.correo());

        return UsuarioResponse.desdeEntidad(usuarioRepository.save(usuarioExistente));
    }

    /**
     * Elimina un usuario aplicando borrado logico (Soft Delete):
     * el registro se marca como inactivo y se conserva en la base
     * de datos para fines de auditoria (politica 6.2 de Integridad).
     *
     * @param idUsuario identificador del usuario a eliminar
     * @throws UsuarioNoEncontradoException si el usuario no existe
     */
    @Transactional
    public void eliminarUsuario(Long idUsuario) {
        Usuario usuarioExistente = buscarEntidadPorId(idUsuario);
        usuarioExistente.setEstadoActivo(Boolean.FALSE);
        usuarioRepository.save(usuarioExistente);
    }

    /**
     * Busca la entidad {@link Usuario} por id o lanza excepcion.
     *
     * @param idUsuario identificador a buscar
     * @return entidad encontrada
     * @throws UsuarioNoEncontradoException si no existe el registro
     */
    private Usuario buscarEntidadPorId(Long idUsuario) {
        return usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new UsuarioNoEncontradoException(
                        "No se encontro el usuario con id: " + idUsuario));
    }
}
