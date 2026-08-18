package com.ohuu.hseq.usuarios.controller;

import com.ohuu.hseq.usuarios.dto.UsuarioRequest;
import com.ohuu.hseq.usuarios.dto.UsuarioResponse;
import com.ohuu.hseq.usuarios.service.UsuarioService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST del modulo CU-01: Gestion de Usuarios.
 *
 * <p>Expone los endpoints del CRUD sobre la tabla {@code usuario}:</p>
 * <ul>
 *   <li>POST   /api/usuarios        - Crear usuario</li>
 *   <li>GET    /api/usuarios        - Listar usuarios</li>
 *   <li>GET    /api/usuarios/{id}   - Consultar usuario por id</li>
 *   <li>PUT    /api/usuarios/{id}   - Modificar usuario</li>
 *   <li>DELETE /api/usuarios/{id}   - Eliminar usuario (borrado logico)</li>
 * </ul>
 *
 * @author Estudiante de Desarrollo de Software
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    /** Servicio de negocio inyectado por constructor. */
    private final UsuarioService usuarioService;

    /**
     * Crea un nuevo usuario en el sistema.
     *
     * @param solicitud datos del usuario validados con Bean Validation
     * @return HTTP 201 Created con el usuario creado y su ubicacion
     */
    @PostMapping
    public ResponseEntity<UsuarioResponse> crearUsuario(
            @Valid @RequestBody UsuarioRequest solicitud) {
        UsuarioResponse usuarioCreado = usuarioService.crearUsuario(solicitud);
        URI ubicacion = URI.create("/api/usuarios/" + usuarioCreado.idUsuario());
        return ResponseEntity.created(ubicacion).body(usuarioCreado);
    }

    /**
     * Lista los usuarios del sistema.
     *
     * <p>Por defecto retorna solo los usuarios activos. Con el
     * parametro {@code ?todos=true} incluye tambien los inactivos
     * (registros con borrado logico).</p>
     *
     * @param todos si es {@code true}, lista todos los registros
     * @return HTTP 200 con la lista de usuarios
     */
    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarUsuarios(
            @RequestParam(name = "todos", defaultValue = "false") boolean todos) {
        List<UsuarioResponse> usuarios = todos
                ? usuarioService.listarTodosLosUsuarios()
                : usuarioService.listarUsuariosActivos();
        return ResponseEntity.ok(usuarios);
    }

    /**
     * Consulta un usuario por su identificador.
     *
     * @param idUsuario identificador del usuario
     * @return HTTP 200 con el usuario encontrado, o 404 si no existe
     */
    @GetMapping("/{idUsuario}")
    public ResponseEntity<UsuarioResponse> obtenerUsuarioPorId(
            @PathVariable Long idUsuario) {
        return ResponseEntity.ok(usuarioService.obtenerUsuarioPorId(idUsuario));
    }

    /**
     * Actualiza los datos de un usuario existente.
     *
     * @param idUsuario identificador del usuario a modificar
     * @param solicitud nuevos datos validados
     * @return HTTP 200 con el usuario actualizado
     */
    @PutMapping("/{idUsuario}")
    public ResponseEntity<UsuarioResponse> actualizarUsuario(
            @PathVariable Long idUsuario,
            @Valid @RequestBody UsuarioRequest solicitud) {
        return ResponseEntity.ok(usuarioService.actualizarUsuario(idUsuario, solicitud));
    }

    /**
     * Elimina un usuario aplicando borrado logico (Soft Delete).
     *
     * @param idUsuario identificador del usuario a eliminar
     * @return HTTP 200 con mensaje de confirmacion
     */
    @DeleteMapping("/{idUsuario}")
    public ResponseEntity<Map<String, String>> eliminarUsuario(
            @PathVariable Long idUsuario) {
        usuarioService.eliminarUsuario(idUsuario);
        return ResponseEntity.ok(
                Map.of("mensaje", "Usuario con id " + idUsuario + " eliminado correctamente"));
    }
}
