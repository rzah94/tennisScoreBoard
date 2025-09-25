package org.example.tennisscoreboard.exception;

import lombok.Getter;

public class PlayerAlreadyExistsException extends RuntimeException {
    @Getter
    private final String playerName;

    public PlayerAlreadyExistsException(String message, String playerName) {
        super(message);
        this.playerName = playerName;
    }
}
