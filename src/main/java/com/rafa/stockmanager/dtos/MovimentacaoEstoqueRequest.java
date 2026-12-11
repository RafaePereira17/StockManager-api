package com.rafa.stockmanager.dtos;

import com.rafa.stockmanager.enums.TipoMovimentacao;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MovimentacaoEstoqueRequest(
        @NotNull TipoMovimentacao tipoMovimentacao,
        @NotNull @Positive Integer quantidade,
        @NotNull @Positive Long produtoId) {

}
