package org.example.tennisscoreboard.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "matches")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class MatchEntity {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "player_one_id")
    private PlayerEntity playerEntity1;

    @ManyToOne
    @JoinColumn(name = "player_two_id")
    private PlayerEntity playerEntity2;

    @ManyToOne
    @JoinColumn(name = "winner_id")
    private PlayerEntity winner;

    public MatchEntity(PlayerEntity playerEntity1, PlayerEntity playerEntity2) {
        this.playerEntity1 = playerEntity1;
        this.playerEntity2 = playerEntity2;
    }
}
