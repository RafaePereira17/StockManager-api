package com.rafa.stockmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rafa.stockmanager.model.MovimentacaoEstoque;

public interface MovimentacaoRepository extends JpaRepository<MovimentacaoEstoque, Long> {

}
