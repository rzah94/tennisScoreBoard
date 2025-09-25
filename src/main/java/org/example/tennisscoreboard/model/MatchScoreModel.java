package org.example.tennisscoreboard.model;

import lombok.*;
import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatchScoreModel {
    private UUID id;
    private PlayerScoreModel playerOne;
    private PlayerScoreModel playerTwo;
    private PlayerScoreModel winner = null;
    private boolean isMatchFinished = false;

    // Счет геймов 5:5
    private boolean gameIsFiveFive = false;
    private boolean isTieBreak = false;

    public MatchScoreModel(UUID id, PlayerScoreModel playerOne, PlayerScoreModel playerTwo) {
        this.id = id;
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
    }

    public MatchScoreModel(PlayerScoreModel playerOne, PlayerScoreModel playerTwo, PlayerScoreModel winner) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.winner = winner;
    }
}
