package com.ohuu.hseq.usuarios.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad de dominio {@code Usuario}.
 *
 * <p>Mapea la tabla {@code usuario} de la base de datos MySQL
 * {@code ohuu_hseq_db}, segun el Modelo del Dominio (Artefacto 01)
 * y el diccionario de datos (seccion 5.1) del Documento Maestro
 * OHUU HSEQ.</p>
 *
 * <p>Campos principales requeridos: identificador autoincremental,
 * nombre, celular y correo. Se adiciona {@code estadoActivo} para
 * soportar el borrado logico (Soft Delete, politica 6.2).</p>
 *
 * @author Estudiante de Desarrollo de Software
 * @version 1.0.0
 */
@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
public class Usuario {

    /**
     * Identificador unico del usuario.
     * Clave primaria autoincremental (AUTO_INCREMENT en MySQL).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    /** Nombre completo del usuario. */
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    /** Numero de celular de contacto. */
    @Column(name = "celular", nullable = false, length = 15)
    private String celular;

    /** Correo electronico. Unico por usuario (regla de negocio CU-01). */
    @Column(name = "correo", nullable = false, unique = true, length = 120)
    private String correo;

    /**
     * Indicador de estado del usuario.
     * {@code true} = activo, {@code false} = inactivo (borrado logico).
     */
    @Column(name = "estado_activo", nullable = false)
    private Boolean estadoActivo;

    /** Fecha y hora de registro del usuario en el sistema. */
    @Column(name = "fecha_registro", nullable = false, updatable = false)
    private LocalDateTime fechaRegistro;

    /**
     * Metodo de ciclo de vida JPA. Se ejecuta automaticamente antes de
     * persistir un nuevo registro: inicializa la fecha de registro y
     * deja el usuario activo por defecto.
     */
    @PrePersist
    protected void inicializarRegistro() {
        this.fechaRegistro = LocalDateTime.now();
        if (this.estadoActivo == null) {
            this.estadoActivo = Boolean.TRUE;
        }
    }
}
