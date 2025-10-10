package br.com.alura.comex.model;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestClienteDTO {

    @NotBlank(message = "O CPF não pode estar em branco.")
    @Length(min = 11, max = 11, message = "O CPF deve ter 11 caractéres")
    private String cpf;
    @NotBlank(message = "O nome não pode estar em branco.")
    @Length(min = 2, message = "O nome deve ter no mínimo 2 caracteres.")
    private String nome;
    @NotBlank(message = "O e-mail não pode estar em branco.")
    @Email(message = "O formato do e-mail é inválido")
    private String email;
    @NotBlank(message = "O telefone não pode estar em branco.")
    private String telefone;
    @NotBlank(message = "O logradouro não pode estar em branco.")
    private String logradouro;
    @NotBlank(message = "O bairro não pode estar em branco.")
    private String bairro;
    @NotBlank(message = "O cidade não pode estar em branco.")
    private String cidade;
    @NotBlank(message = "O estado não pode estar em branco.")
    private String estado;
    @NotBlank(message = "O cep não pode estar em branco.")
    private String cep;
    
    @NotNull(message = "O ID do usuário é obrigatório.")
    private Long usuarioId;

}