package org.example.tennisscoreboard.model;

import lombok.Getter;

@Getter
public enum Player {
    PLAYER_ONE("playerOne"),
    PLAYER_TWO("playerTwo");
    
    private final String playerName;

    Player(String playerName) {
        this.playerName = playerName;
    }
}
