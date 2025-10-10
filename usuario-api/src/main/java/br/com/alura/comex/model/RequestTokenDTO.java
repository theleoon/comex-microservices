package br.com.alura.comex.model;

import jakarta.validation.constraints.NotBlank;

public record RequestTokenDTO(@NotBlank String token) {
    
}
