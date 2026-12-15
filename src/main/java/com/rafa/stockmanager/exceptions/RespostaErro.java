package com.rafa.stockmanager.exceptions;

import java.time.LocalDateTime;

public record RespostaErro(
        Integer status,
        String mensagem,
        LocalDateTime dataHora) {

}
