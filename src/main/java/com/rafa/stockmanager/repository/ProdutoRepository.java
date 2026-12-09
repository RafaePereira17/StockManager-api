package com.rafa.stockmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rafa.stockmanager.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
