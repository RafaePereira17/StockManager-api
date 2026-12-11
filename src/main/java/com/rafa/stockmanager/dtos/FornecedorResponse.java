package com.rafa.stockmanager.dtos;

public record FornecedorResponse(
        Long id,
        String nome,
        String cnpj,
        String telefone,
        String email) {

}
