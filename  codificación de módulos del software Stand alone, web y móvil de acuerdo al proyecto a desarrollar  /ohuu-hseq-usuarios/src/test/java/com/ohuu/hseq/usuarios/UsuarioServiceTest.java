package com.ohuu.hseq.usuarios;

import com.ohuu.hseq.usuarios.dto.UsuarioRequest;
import com.ohuu.hseq.usuarios.dto.UsuarioResponse;
import com.ohuu.hseq.usuarios.entity.Usuario;
import com.ohuu.hseq.usuarios.exception.CorreoDuplicadoException;
import com.ohuu.hseq.usuarios.exception.UsuarioNoEncontradoException;
import com.ohuu.hseq.usuarios.repository.UsuarioRepository;
import com.ohuu.hseq.usuarios.service.UsuarioService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias de la capa de servicio del modulo CU-01.
 *
 * <p>Utiliza Mockito para aislar la logica de negocio de la capa
 * de persistencia, validando las reglas: unicidad del correo y
 * control de usuario no encontrado.</p>
 *
 * @author Estudiante de Desarrollo de Software
 * @version 1.0.0
 */
@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    @DisplayName("Crear usuario exitosamente cuando el correo no existe")
    void debeCrearUsuarioCuandoCorreoNoExiste() {
        UsuarioRequest solicitud = new UsuarioRequest(
                "Carlos Perez", "3001234567", "carlos.perez@ohuu.com");

        when(usuarioRepository.existsByCorreo(solicitud.correo())).thenReturn(false);
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocacion -> {
            Usuario guardado = invocacion.getArgument(0);
            guardado.setIdUsuario(1L);
            return guardado;
        });

        UsuarioResponse respuesta = usuarioService.crearUsuario(solicitud);

        assertEquals(1L, respuesta.idUsuario());
        assertEquals("Carlos Perez", respuesta.nombre());
    }

    @Test
    @DisplayName("Rechazar creacion cuando el correo ya esta registrado")
    void debeRechazarUsuarioCuandoCorreoDuplicado() {
        UsuarioRequest solicitud = new UsuarioRequest(
                "Maria Gonzalez", "3109876543", "maria.gonzalez@ohuu.com");

        when(usuarioRepository.existsByCorreo(solicitud.correo())).thenReturn(true);

        assertThrows(CorreoDuplicadoException.class,
                () -> usuarioService.crearUsuario(solicitud));
    }

    @Test
    @DisplayName("Lanzar excepcion cuando el usuario consultado no existe")
    void debeLanzarExcepcionCuandoUsuarioNoExiste() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UsuarioNoEncontradoException.class,
                () -> usuarioService.obtenerUsuarioPorId(99L));
    }
}
