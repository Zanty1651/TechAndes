package com.TechAndes.E_commerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TechAndes.E_commerce.entity.Cliente;

/**
 * Repositorio JPA para la entidad {@link Cliente}.
 * Extiende de JpaRepository para proporcionar operaciones CRUD estándar.
 */

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

        /**
     * Verifica si existe un cliente con el correo electrónico especificado.
     *
     * @param email el correo electrónico a buscar
     * @return true si el email ya está registrado, false en caso contrario
     */
    
    boolean existsByEmail(String email);

    Optional<Cliente> findByEmail(String email);
}
