package com.rafa.stockmanager.dtos;

import java.math.BigDecimal;

public record ProdutoResponse(
        Long id,
        String nome,
        BigDecimal preco,
        Integer quantidade,
        Integer estoqueMinimo,
        Long fornecedorId,
        String fornecedorNome,
        Long categoriaId,
        String categoriaNome) {

}
