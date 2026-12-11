package com.rafa.stockmanager.dtos;

import com.rafa.stockmanager.enums.Role;

public record UsuarioResponse(
        Long id,
        String nome,
        String email,
        Role role

) {

}
