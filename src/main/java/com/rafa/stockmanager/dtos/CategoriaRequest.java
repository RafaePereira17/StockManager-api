package com.rafa.stockmanager.dtos;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequest(
        @NotBlank String nome

) {

}
