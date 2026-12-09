package com.rafa.stockmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rafa.stockmanager.model.Fornecedor;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {

}
