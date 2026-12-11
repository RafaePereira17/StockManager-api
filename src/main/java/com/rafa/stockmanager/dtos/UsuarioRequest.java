package com.rafa.stockmanager.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(
        @NotBlank String nome,
        @Email @NotBlank String email,
        @Size(min = 8) @NotBlank String senha

) {

}
