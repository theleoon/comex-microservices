package br.com.alura.comex.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Login {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @NotBlank
    String token; 

    @NotBlank
    @Email
    String email; 

    @NotNull
    boolean status; 

    @NotBlank
    String tipo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Login(Long id, @NotBlank String token, @NotBlank @Email String email, @NotNull boolean status,
            @NotBlank String tipo) {
        this.id = id;
        this.token = token;
        this.email = email;
        this.status = status;
        this.tipo = tipo;
    }

    public Login() {
    }

    @Override
    public String toString() {
        return "Login [id=" + id + ", token=" + token + ", email=" + email + ", status=" + status + ", tipo=" + tipo
                + "]";
    }

    
}
