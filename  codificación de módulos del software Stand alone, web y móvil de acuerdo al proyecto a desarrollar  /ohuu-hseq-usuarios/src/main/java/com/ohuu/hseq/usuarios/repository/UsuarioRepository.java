package com.ohuu.hseq.usuarios.repository;

import com.ohuu.hseq.usuarios.entity.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de persistencia para la entidad {@link Usuario}.
 *
 * <p>Extiende {@link JpaRepository}, por lo que hereda las operaciones
 * CRUD estandar (save, findById, findAll, deleteById, etc.) sin
 * necesidad de implementacion manual. Spring Data JPA genera las
 * consultas SQL automaticamente.</p>
 *
 * @author Estudiante de Desarrollo de Software
 * @version 1.0.0
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su correo electronico.
     *
     * @param correo correo a consultar
     * @return usuario encontrado envuelto en un {@link Optional}
     */
    Optional<Usuario> findByCorreo(String correo);

    /**
     * Verifica si ya existe un usuario registrado con el correo dado.
     * Regla de negocio CU-01: el correo es unico en el sistema.
     *
     * @param correo correo a verificar
     * @return {@code true} si el correo ya esta registrado
     */
    boolean existsByCorreo(String correo);

    /**
     * Lista unicamente los usuarios activos.
     * Soporta el borrado logico (Soft Delete, politica 6.2).
     *
     * @param estadoActivo estado a filtrar
     * @return lista de usuarios con el estado indicado
     */
    List<Usuario> findByEstadoActivo(Boolean estadoActivo);
}
