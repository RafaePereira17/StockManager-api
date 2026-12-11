package com.rafa.stockmanager.dtos;

import java.time.LocalDateTime;

import com.rafa.stockmanager.enums.TipoMovimentacao;

public record MovimentacaoEstoqueResponse(
        Long id,
        TipoMovimentacao tipoMovimentacao,
        Integer quantidade,
        LocalDateTime dataMovimentacao,
        Long produtoId,
        String produtoNome,
        Long usuarioId,
        String usuarioNome

) {

}
