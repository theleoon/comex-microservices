package br.com.alura.comex.model;

public record LoginEventDTO(String token, String email, boolean status, String tipo) {
}
