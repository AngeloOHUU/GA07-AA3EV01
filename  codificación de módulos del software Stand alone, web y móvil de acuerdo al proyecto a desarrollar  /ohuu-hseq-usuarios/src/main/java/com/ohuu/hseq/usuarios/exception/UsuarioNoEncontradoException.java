package com.ohuu.hseq.usuarios.exception;

/**
 * Excepcion de negocio lanzada cuando un usuario no existe
 * en la base de datos.
 *
 * <p>Es interceptada por {@code GlobalExceptionHandler} y se
 * traduce en una respuesta HTTP 404 (Not Found).</p>
 *
 * @author Estudiante de Desarrollo de Software
 * @version 1.0.0
 */
public class UsuarioNoEncontradoException extends RuntimeException {

    /**
     * Construye la excepcion con un mensaje descriptivo.
     *
     * @param mensaje detalle del recurso no encontrado
     */
    public UsuarioNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
