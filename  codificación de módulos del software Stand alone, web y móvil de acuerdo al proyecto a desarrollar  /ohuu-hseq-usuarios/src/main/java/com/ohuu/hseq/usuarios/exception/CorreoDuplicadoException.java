package com.ohuu.hseq.usuarios.exception;

/**
 * Excepcion de negocio lanzada cuando se intenta registrar un
 * usuario con un correo electronico que ya existe en el sistema.
 *
 * <p>Regla de negocio CU-01: el correo es unico por usuario.
 * Se traduce en una respuesta HTTP 409 (Conflict).</p>
 *
 * @author Estudiante de Desarrollo de Software
 * @version 1.0.0
 */
public class CorreoDuplicadoException extends RuntimeException {

    /**
     * Construye la excepcion con un mensaje descriptivo.
     *
     * @param mensaje detalle del conflicto de duplicidad
     */
    public CorreoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
