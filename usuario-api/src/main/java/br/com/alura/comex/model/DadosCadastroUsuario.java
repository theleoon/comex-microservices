package br.com.alura.comex.model;

import jakarta.validation.constraints.NotBlank;


public record DadosCadastroUsuario(
        @NotBlank(message = "Login é obrigatório")
        String login,

        @NotBlank(message = "Senha é obrigatória")
        String senha
) {
}