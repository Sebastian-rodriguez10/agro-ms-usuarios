package com.agronet.agro_ms_usuarios.auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agronet.agro_ms_usuarios.auth.entity.Usuarios;

public interface UsuariosRepository extends JpaRepository<Usuarios, Long> {
    Optional<Usuarios> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}