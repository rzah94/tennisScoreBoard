package org.example.tennisscoreboard.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PlayerScoreModel {
    private Long id;
    private String name;
    private PointScore points = PointScore.LOVE;
    private int games = 0;
    private int sets = 0;
    private int tieBreakPoints = 0;

    public PlayerScoreModel(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public void incrementGames() {
        this.games++;
    }

    public void incrementSets() {
        this.sets++;
    }

    public void incrementTieBreakPoints() {
        this.tieBreakPoints++;
    }
}
