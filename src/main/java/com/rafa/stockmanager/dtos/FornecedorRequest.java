package com.rafa.stockmanager.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record FornecedorRequest(
        @NotBlank String nome,
        @NotBlank String cnpj,
        @NotBlank String telefone,
        @Email String email) {

}
