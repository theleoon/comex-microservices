package br.com.alura.events;

// DTO que representa o payload da mensagem
public record AuthEventDTO(
    String token,
    String nome,
    UserStatus status,
    EventType tipo
) {}