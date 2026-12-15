package com.rafa.stockmanager.exceptions;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.HashMap;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<RespostaErro> handlerRecursoNaoEncontrado(RecursoNaoEncontradoException ex) {
        return constroiResposta(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<RespostaErro> handlerRegraException(RegraDeNegocioException ex) {
        return constroiResposta(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(RecursoDuplicadoException.class)
    public ResponseEntity<RespostaErro> handlerRecursoDuplicadoException(RecursoDuplicadoException ex) {
        return constroiResposta(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespostaErroValidacao> handlerValidacao(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();

        for (FieldError campo : ex.getBindingResult().getFieldErrors()) {
            erros.put(campo.getField(), campo.getDefaultMessage());
        }
        RespostaErroValidacao resposta = new RespostaErroValidacao(HttpStatus.BAD_REQUEST.value(), "Erro de Validação",
                LocalDateTime.now(), erros);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resposta);
    }

    private ResponseEntity<RespostaErro> constroiResposta(HttpStatus status, String mensagem) {
        RespostaErro respostaErro = new RespostaErro(status.value(), mensagem, LocalDateTime.now());

        return ResponseEntity.status(status).body(respostaErro);
    }

}
