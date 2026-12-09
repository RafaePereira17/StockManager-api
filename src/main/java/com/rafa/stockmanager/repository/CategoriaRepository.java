package com.rafa.stockmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rafa.stockmanager.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}
