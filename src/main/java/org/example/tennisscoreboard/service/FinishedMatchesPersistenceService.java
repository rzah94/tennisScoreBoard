package org.example.tennisscoreboard.service;

import java.util.List;
import java.util.stream.Collectors;
import org.example.tennisscoreboard.dao.MatchDao;
import org.example.tennisscoreboard.mapper.MatchMapper;
import org.example.tennisscoreboard.model.MatchEntity;
import org.example.tennisscoreboard.model.MatchPageModel;
import org.example.tennisscoreboard.model.MatchScoreModel;
import org.example.tennisscoreboard.model.PlayerScoreModel;

/*
* Инкапсулирует чтение и запись законченных матчей в БД
 */
public class FinishedMatchesPersistenceService {
    private final MatchDao matchDao = new MatchDao();

    public void saveMatch(MatchScoreModel matchModel) {
        MatchEntity matchEntity = MatchMapper.toEntity(matchModel);
        matchDao.save(matchEntity);
    }

    public MatchPageModel getAllMatches(int currentPageNumber, int pageSize) {
        List<MatchScoreModel> matches = matchDao.findAll(currentPageNumber, pageSize).stream()
                .map(MatchMapper::toModel)
                .collect(Collectors.toList());
        long totalMatches = matchDao.getTotalCount();
        long totalPages = totalMatches == 0 ? 0 : (int) Math.ceil((double) totalMatches / pageSize);

        return MatchPageModel.builder()
                .totalMatches(totalMatches)
                .totalPages(totalPages)
                .matchesOnPage(matches)
                .currentPage(currentPageNumber)
                .pageSize(pageSize)
                .build();
    }

    public MatchPageModel getAllMatchesByPlayerName(String playerName, int currentPageNumber, int pageSize) {
        List<MatchScoreModel> matches = matchDao.findByPlayerName(playerName, currentPageNumber, pageSize).stream()
                .map(MatchMapper::toModel)
                .collect(Collectors.toList());

        long totalMatches = matchDao.getTotalCountByPlayerName(playerName);
        long totalPages = totalMatches == 0 ? 0 : (int) Math.ceil((double) totalMatches / pageSize);

        return MatchPageModel.builder()
                .totalMatches(totalMatches)
                .totalPages(totalPages)
                .matchesOnPage(matches)
                .currentPage(currentPageNumber)
                .pageSize(pageSize)
                .build();
    }

    public void saveRandomMatches() {
        PlayerService playerService = new PlayerService();

        for (int i = 0; i < 30; i++) {
            PlayerScoreModel player1 = playerService.savePlayer("Ваня-" + i);
            PlayerScoreModel player2 = playerService.savePlayer("Петя-" + i);
            MatchScoreModel match = new MatchScoreModel(player1, player2, player1);
            saveMatch(match);
        }
    }
}
