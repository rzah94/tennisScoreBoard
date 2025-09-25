package org.example.tennisscoreboard.service;

import org.example.tennisscoreboard.model.MatchScoreModel;
import org.example.tennisscoreboard.model.Player;
import org.example.tennisscoreboard.model.PlayerScoreModel;
import static org.example.tennisscoreboard.model.PointScore.*;

// Обновляет счёт в матче. Реализует логику подсчёта счёта матча по очкам/геймам/сетам
public class MatchScoreCalculationService {
    // Количество сетов для выигрыша матча
    public static final int REQUIRED_SETS_TO_WIN = 2;
    // Количество геймов для получения сета
    public static final int REQUIRED_GAMES_TO_WIN_SET = 6;
    // В тай-брейке игрок должен набрать 7 очков с разницей в 2 очка.
    public static final int REQUIRED_TIE_BREAK_POINTS = 7;
    // В тай-брейке игрок должен выиграть с разницей в 2 очка.
    public static final int MIN_TIE_BREAK_POINT_DIFFERENCE = 2;
    // Тай-брейк активируется, когда счет в сете достигает 6:6.
    public static final int GAMES_FOR_TIE_BREAK = 6;
    // Режим "5:5" активируется, когда оба игрока набирают по 5 геймов.
    public static final int GAMES_FOR_FIVE_FIVE = 5;
    // Для выигрыша сета игрок должен выиграть с разницей в 2 гейма.
    public static final int MIN_GAME_DIFFERENCE_TO_WIN_SET = 2;

    public void updateScore(MatchScoreModel match, Player player) {
        // Матч уже закончился - ничего не делаем
        if (match.isMatchFinished()) {
            return;
        }

        PlayerScoreModel currentPlayer = getCurrentPlayer(player, match);
        PlayerScoreModel opponent = getOpponent(player, match);

        if (match.isTieBreak()) {
            addTieBreakPoint(currentPlayer, opponent, match);
        } else {
            addPoint(currentPlayer, opponent, match);
        }
    }

    public PlayerScoreModel getCurrentPlayer(Player player, MatchScoreModel match) {
        return (player == Player.PLAYER_ONE) ?
                match.getPlayerOne() :
                match.getPlayerTwo();
    }

    public PlayerScoreModel getOpponent(Player player, MatchScoreModel match) {
        return (player == Player.PLAYER_ONE) ?
                match.getPlayerTwo() :
                match.getPlayerOne();
    }

    public void addTieBreakPoint(PlayerScoreModel currentPlayer, PlayerScoreModel opponent, MatchScoreModel match) {
        currentPlayer.incrementTieBreakPoints();

        // Набрано REQUIRED_TIE_BREAK_POINTS очков, а у противника на MIN_TIE_BREAK_POINT_DIFFERENCE очка меньше - сет выигран
        if (currentPlayer.getTieBreakPoints() >= REQUIRED_TIE_BREAK_POINTS &&
                opponent.getTieBreakPoints() <= currentPlayer.getTieBreakPoints() - MIN_TIE_BREAK_POINT_DIFFERENCE) {
            addSet(currentPlayer, opponent, match);
            currentPlayer.setGames(0);
            opponent.setGames(0);
            currentPlayer.setTieBreakPoints(0);
            opponent.setTieBreakPoints(0);
            match.setTieBreak(false);
        }
    }

    public void addPoint(PlayerScoreModel currentPlayer, PlayerScoreModel opponent, MatchScoreModel match) {
        switch (currentPlayer.getPoints()) {
            case LOVE:
            case FIFTEEN:
            case THIRTY:
                currentPlayer.setPoints(currentPlayer.getPoints().next());
                break;
            case FORTY:
                if (opponent.getPoints() == AD) {
                    // Если у соперника AD, сбрасываем счёт обоих игроков до FORTY
                    currentPlayer.setPoints(FORTY);
                    opponent.setPoints(FORTY);
                } else if (opponent.getPoints() == FORTY) {
                    // Если у соперника FORTY, устанавливаем AD текущему игроку
                    currentPlayer.setPoints(AD);
                } else {
                    // В остальных случаях сбрасываем счёт текущего игрока и добавляем гейм
                    currentPlayer.setPoints(LOVE);
                    opponent.setPoints(LOVE);
                    addGame(currentPlayer, opponent, match);
                }
                break;
            case AD:
                currentPlayer.setPoints(LOVE);
                opponent.setPoints(LOVE);
                addGame(currentPlayer, opponent, match);
                break;
            default:
        }
    }

    public void addGame(PlayerScoreModel currentPlayer, PlayerScoreModel opponent, MatchScoreModel match) {
        currentPlayer.incrementGames();

        // Если счет геймов 5:5, то играется еще 2 гейма
        if (currentPlayer.getGames() == GAMES_FOR_FIVE_FIVE && opponent.getGames() == GAMES_FOR_FIVE_FIVE) {
            match.setGameIsFiveFive(true);
            return;
        }

        // Был счет 5:5, выигрывается сет с разницей в 2 очка (например, 7:5)
        if (match.isGameIsFiveFive() &&
                Math.abs(currentPlayer.getGames() - opponent.getGames()) >= MIN_GAME_DIFFERENCE_TO_WIN_SET) {
            addSet(currentPlayer, opponent, match);
            currentPlayer.setGames(0);
            opponent.setGames(0);
            return;
        }

        // Счет 6:6 - играется tie-break
        if (currentPlayer.getGames() == GAMES_FOR_TIE_BREAK && opponent.getGames() == GAMES_FOR_TIE_BREAK) {
            match.setTieBreak(true);
            return;
        }

        // Чтобы выиграть 1 сет, нужно выиграть 6 геймов
        if (!match.isGameIsFiveFive() && currentPlayer.getGames() == REQUIRED_GAMES_TO_WIN_SET) {
            addSet(currentPlayer, opponent, match);
            currentPlayer.setGames(0);
            opponent.setGames(0);
        }
    }

    public void addSet(PlayerScoreModel currentPlayer, PlayerScoreModel opponent, MatchScoreModel match) {
        currentPlayer.incrementSets();

        if (currentPlayer.getSets() >= REQUIRED_SETS_TO_WIN) {
            match.setMatchFinished(true);
            match.setWinner(currentPlayer);
        }
    }
}
