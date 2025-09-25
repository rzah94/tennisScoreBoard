package org.example.tennisscoreboard.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.example.tennisscoreboard.model.MatchScoreModel;
import org.example.tennisscoreboard.model.PlayerScoreModel;

/*
 получает экземпляр класса Match для текущего матча,
 который является моделью/частью модели MatchScoreModel

 хранит текущие матчи и позволяет их записывать/читать
 */
public class OngoingMatchesService {
    private final Map<UUID, MatchScoreModel> ongoingMatches = new HashMap<>();

    public UUID createNewMatch(PlayerScoreModel player1, PlayerScoreModel player2) {
        UUID matchId = UUID.randomUUID();

        MatchScoreModel match = new MatchScoreModel(matchId, player1, player2);
        ongoingMatches.put(matchId, match);
        return matchId;
    }

    public Optional<MatchScoreModel> getMatch(UUID matchId) {
        return Optional.ofNullable(ongoingMatches.get(matchId));
    }

    public void finishMatch(UUID matchId) {
        ongoingMatches.remove(matchId);
    }
}
