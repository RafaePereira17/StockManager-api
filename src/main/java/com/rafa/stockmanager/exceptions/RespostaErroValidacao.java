package com.rafa.stockmanager.exceptions;

import java.time.LocalDateTime;
import java.util.Map;

public record RespostaErroValidacao(
        Integer status,
        String mensagem,
        LocalDateTime dataHora,
        Map<String, String> erros) {

}
