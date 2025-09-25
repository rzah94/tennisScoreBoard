package org.example.tennisscoreboard.service;

import org.example.tennisscoreboard.model.MatchScoreModel;
import org.example.tennisscoreboard.model.Player;
import org.example.tennisscoreboard.model.PlayerScoreModel;
import org.example.tennisscoreboard.model.PointScore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.example.tennisscoreboard.service.MatchScoreCalculationService.*;
import static org.junit.jupiter.api.Assertions.*;

class MatchScoreCalculationServiceTest {

    private MatchScoreCalculationService matchScoreCalculationService;
    private MatchScoreModel match;
    private PlayerScoreModel playerOne;
    private PlayerScoreModel playerTwo;

    @BeforeEach
    void setup() {
        matchScoreCalculationService = new MatchScoreCalculationService();
        playerOne = new PlayerScoreModel(1L, "Player One");
        playerTwo = new PlayerScoreModel(2L, "Player Two");
        match = new MatchScoreModel(UUID.randomUUID(), playerOne, playerTwo);
    }

    @Test
    void testAddPoint_PlayerOneScoresFromLoveToForty() {
        // Тест для проверки начисления очков от LOVE до FORTY
        // 0:0
        assertEquals(PointScore.LOVE, playerOne.getPoints());
        assertEquals(PointScore.LOVE, playerTwo.getPoints());

        // 15:0
        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);
        assertEquals(PointScore.FIFTEEN, playerOne.getPoints());
        assertEquals(PointScore.LOVE, playerTwo.getPoints());

        // 30:0
        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);
        assertEquals(PointScore.THIRTY, playerOne.getPoints());
        assertEquals(PointScore.LOVE, playerTwo.getPoints());

        // 40:0
        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);
        assertEquals(PointScore.FORTY, playerOne.getPoints());
        assertEquals(PointScore.LOVE, playerTwo.getPoints());
    }

    @Test
    void testAddGame_PlayerOneWinsGame() {
        playerOne.setPoints(PointScore.FORTY);
        playerTwo.setPoints(PointScore.THIRTY);

        assertEquals(0, playerOne.getGames());
        assertEquals(0, playerTwo.getGames());

        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);

        assertAll(
                () -> assertEquals(1, playerOne.getGames()),
                () -> assertEquals(0, playerTwo.getGames()),
                () -> assertEquals(PointScore.LOVE, playerOne.getPoints()),
                () -> assertEquals(PointScore.LOVE, playerTwo.getPoints())
        );
    }

    @Test
    void testDeuce_PlayersReturnToDeuceAfterAdvantage() {
        // Проверка сценария, когда игроки возвращаются к счету 40:40 после преимущества
        playerOne.setPoints(PointScore.FORTY);
        playerTwo.setPoints(PointScore.FORTY);

        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);
        assertEquals(0, playerOne.getGames());
        assertEquals(0, playerTwo.getGames());
        assertEquals(PointScore.AD, playerOne.getPoints());
        assertEquals(PointScore.FORTY, playerTwo.getPoints());

        matchScoreCalculationService.updateScore(match, Player.PLAYER_TWO);
        assertEquals(0, playerOne.getGames());
        assertEquals(0, playerTwo.getGames());
        assertEquals(PointScore.FORTY, playerOne.getPoints());
        assertEquals(PointScore.FORTY, playerTwo.getPoints());

        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);
        assertEquals(0, playerOne.getGames());
        assertEquals(0, playerTwo.getGames());
        assertEquals(PointScore.AD, playerOne.getPoints());
        assertEquals(PointScore.FORTY, playerTwo.getPoints());

        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);
        assertEquals(1, playerOne.getGames());
        assertEquals(0, playerTwo.getGames());
        assertEquals(PointScore.LOVE, playerOne.getPoints());
        assertEquals(PointScore.LOVE, playerTwo.getPoints());
    }

    @Test
    void testAddSet_PlayerOneWinsSet() {
        playerOne.setGames(REQUIRED_GAMES_TO_WIN_SET - 1);
        playerOne.setPoints(PointScore.FORTY);
        playerTwo.setGames(0);

        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);
        assertEquals(0, playerOne.getGames());
        assertEquals(0, playerTwo.getGames());
        assertEquals(1, playerOne.getSets());
        assertEquals(0, playerTwo.getSets());
        assertEquals(PointScore.LOVE, playerOne.getPoints());
        assertEquals(PointScore.LOVE, playerTwo.getPoints());
        assertFalse(match.isMatchFinished());
    }

    @Test
    void testMatchIsFinished() {
        assertFalse(match.isMatchFinished());

        playerOne.setSets(REQUIRED_SETS_TO_WIN - 1);
        playerOne.setGames(REQUIRED_GAMES_TO_WIN_SET - 1);
        playerOne.setPoints(PointScore.FORTY);
        playerTwo.setSets(REQUIRED_SETS_TO_WIN - 1);

        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);

        assertTrue(match.isMatchFinished());
    }

    @Test
    void testGamesForFiveFive() {
        assertFalse(match.isGameIsFiveFive());
        playerOne.setGames(GAMES_FOR_FIVE_FIVE - 1);
        playerOne.setPoints(PointScore.FORTY);

        playerTwo.setGames(GAMES_FOR_FIVE_FIVE);

        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);

        assertTrue(match.isGameIsFiveFive());
    }

    @Test
    void testTieBreak_TieBreakStart() {
        assertFalse(match.isTieBreak());

        playerOne.setGames(MatchScoreCalculationService.GAMES_FOR_TIE_BREAK - 1);
        playerOne.setPoints(PointScore.FORTY);

        playerTwo.setGames(MatchScoreCalculationService.GAMES_FOR_TIE_BREAK);
        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);

        assertTrue(match.isTieBreak());
    }

    @Test
    void testTieBreak_PlayerOneWinsWithDifferenceOfTwoPoints() {
        playerOne.setGames(GAMES_FOR_TIE_BREAK);
        playerTwo.setGames(GAMES_FOR_TIE_BREAK);
        match.setTieBreak(true);

        for (int i = 0; i < 5; i++) {
            matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);
            matchScoreCalculationService.updateScore(match, Player.PLAYER_TWO);
        }

        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);

        assertEquals(6, playerOne.getTieBreakPoints());
        assertEquals(5, playerTwo.getTieBreakPoints());

        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);

        assertEquals(1, playerOne.getSets());
        assertEquals(0, playerOne.getTieBreakPoints());
        assertEquals(0, playerTwo.getTieBreakPoints());
        assertFalse(match.isTieBreak());
    }

    @Test
    void testUpdateScore_MatchAlreadyFinished() {
        match.setMatchFinished(true);
        matchScoreCalculationService.updateScore(match, Player.PLAYER_ONE);
        assertEquals(PointScore.LOVE, playerOne.getPoints()); // Счет не должен измениться
    }
}