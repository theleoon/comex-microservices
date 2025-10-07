package br.com.alura.comex.rabbit;

import java.time.Instant;

public class AuthUserEvent {

    private String token;
    private String userName;
    private Boolean active;
    private String type;
    private Instant occurredAt;

    public AuthUserEvent(String token, String userName, Boolean active, String type, Instant occurredAt) {
        this.token = token;
        this.userName = userName;
        this.active = active;
        this.type = type;
        this.occurredAt = occurredAt;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(Instant occurredAt) {
        this.occurredAt = occurredAt;
    }

    @Override
    public String toString() {
        return "AuthUserEvent{" +
                "token='" + token + '\'' +
                ", userName='" + userName + '\'' +
                ", active=" + active +
                ", type='" + type + '\'' +
                ", occurredAt=" + occurredAt +
                '}';
    }
}