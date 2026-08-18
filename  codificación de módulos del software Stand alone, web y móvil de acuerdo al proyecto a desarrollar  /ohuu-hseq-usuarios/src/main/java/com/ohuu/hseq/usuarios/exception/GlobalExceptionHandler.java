package com.ohuu.hseq.usuarios.exception;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Manejador global de excepciones de la API REST.
 *
 * <p>Centraliza la traduccion de excepciones de negocio y de
 * validacion en respuestas HTTP con codigos de estado coherentes
 * y mensajes claros para el cliente (buenas practicas REST).</p>
 *
 * @author Estudiante de Desarrollo de Software
 * @version 1.0.0
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String CAMPO_FECHA = "fecha";
    private static final String CAMPO_ESTADO = "estado";
    private static final String CAMPO_MENSAJE = "mensaje";

    /**
     * Maneja la excepcion de usuario no encontrado.
     *
     * @param excepcion excepcion lanzada por la capa de servicio
     * @return respuesta HTTP 404 con el detalle del error
     */
    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> manejarUsuarioNoEncontrado(
            UsuarioNoEncontradoException excepcion) {
        return construirRespuesta(HttpStatus.NOT_FOUND, excepcion.getMessage());
    }

    /**
     * Maneja la excepcion de correo duplicado.
     *
     * @param excepcion excepcion lanzada por la capa de servicio
     * @return respuesta HTTP 409 con el detalle del conflicto
     */
    @ExceptionHandler(CorreoDuplicadoException.class)
    public ResponseEntity<Map<String, Object>> manejarCorreoDuplicado(
            CorreoDuplicadoException excepcion) {
        return construirRespuesta(HttpStatus.CONFLICT, excepcion.getMessage());
    }

    /**
     * Maneja los errores de validacion de los DTOs de entrada
     * (Bean Validation). Devuelve el detalle por campo.
     *
     * @param excepcion excepcion de validacion generada por Spring
     * @return respuesta HTTP 400 con los campos invalidos
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarValidaciones(
            MethodArgumentNotValidException excepcion) {
        Map<String, Object> cuerpo = new LinkedHashMap<>();
        cuerpo.put(CAMPO_FECHA, LocalDateTime.now());
        cuerpo.put(CAMPO_ESTADO, HttpStatus.BAD_REQUEST.value());

        Map<String, String> errores = new LinkedHashMap<>();
        for (FieldError error : excepcion.getBindingResult().getFieldErrors()) {
            errores.put(error.getField(), error.getDefaultMessage());
        }
        cuerpo.put("errores", errores);

        return ResponseEntity.badRequest().body(cuerpo);
    }

    /**
     * Construye el cuerpo estandar de una respuesta de error.
     *
     * @param estado  codigo HTTP del error
     * @param mensaje descripcion legible del error
     * @return entidad de respuesta con el mapa de error
     */
    private ResponseEntity<Map<String, Object>> construirRespuesta(
            HttpStatus estado, String mensaje) {
        Map<String, Object> cuerpo = new LinkedHashMap<>();
        cuerpo.put(CAMPO_FECHA, LocalDateTime.now());
        cuerpo.put(CAMPO_ESTADO, estado.value());
        cuerpo.put(CAMPO_MENSAJE, mensaje);
        return ResponseEntity.status(estado).body(cuerpo);
    }
}
