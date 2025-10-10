package br.com.alura.events;


public record AuthEventDTO(
    String token,
    String nome,
    UserStatus status,
    EventType tipo
) {}