package br.com.alura.produto.auth.client;

public class TokenValidationRequest {

    private String token;

    public TokenValidationRequest(String bearerToken) {
        this.token = bearerToken;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
