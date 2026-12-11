package com.rafa.stockmanager.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public record ProdutoRequest(
        @NotBlank String nome,
        @NotNull @Positive BigDecimal preco,
        @NotNull Integer quantidade,
        @NotNull @Positive Integer estoqueMinimo,
        @NotNull  @Positive Long fornecedorId,
        @NotNull @Positive Long categoriaId) {

}
