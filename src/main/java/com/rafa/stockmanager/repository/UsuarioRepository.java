package com.rafa.stockmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rafa.stockmanager.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
