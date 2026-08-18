package com.ohuu.hseq.usuarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal del microservicio de Gestion de Usuarios (CU-01).
 *
 * <p>Proyecto: Core OHUU HSEQ - Sistema de Gestion de Seguridad y
 * Salud en el Trabajo (SG-SST), alineado con el Decreto 1072 de 2015
 * y la Resolucion 0312 de 2019 (Colombia).</p>
 *
 * <p>Framework: Spring Boot 3.3.x sobre Java 17.</p>
 *
 * @author Estudiante de Desarrollo de Software
 * @version 1.0.0
 */
@SpringBootApplication
public class UsuariosModuleApplication {

    /**
     * Punto de entrada de la aplicacion. Inicia el contexto de Spring
     * y el servidor web embebido (Tomcat).
     *
     * @param args argumentos de linea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(UsuariosModuleApplication.class, args);
    }
}
