package br.com.alura.produto.controller;

import br.com.alura.produto.model.Categoria;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;


public record RequestCategoriaDto(

        @NotBlank(message = "Campo não pode ser vazio")
        @Length(min = 2, message = "Nome com no mínimo 2 caracteres")
        String nome
) {

    public Categoria toCategoria() {
        return new Categoria(this.nome);
    }
}