package org.example.tennisscoreboard.servlet;

/*
Обрабатывает POST запросы к /match-score
Через OngoingMatchesService получает экземпляр класса Match для текущего матча, который является моделью/частью модели MatchScoreModel
Через MatchScoreCalculationService обновляет счёт в матче
Если матч закончился - через FinishedMatchesPersistenceService сохраняет законченный матч в базу данных
С помощью JSP шаблона отображает MatchScoreModel в виде отрендеренного HTML
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;
import java.util.UUID;
import org.example.tennisscoreboard.model.MatchScoreModel;
import org.example.tennisscoreboard.model.Player;
import org.example.tennisscoreboard.service.FinishedMatchesPersistenceService;
import org.example.tennisscoreboard.service.MatchScoreCalculationService;
import org.example.tennisscoreboard.service.OngoingMatchesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@WebServlet(value = "/match-score")
public class MatchScoreServlet extends HttpServlet {
    private OngoingMatchesService ongoingMatchesService;
    private MatchScoreCalculationService matchScoreCalculationService;
    private FinishedMatchesPersistenceService finishedMatchesPersistenceService;
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchScoreServlet.class);

    @Override
    public void init() throws ServletException {
        super.init();
        ongoingMatchesService = (OngoingMatchesService) getServletContext().getAttribute("ongoingMatchesService");
        matchScoreCalculationService = (MatchScoreCalculationService) getServletContext().getAttribute("matchScoreCalculationService");
        finishedMatchesPersistenceService = (FinishedMatchesPersistenceService) getServletContext().getAttribute("finishedMatchesPersistenceService");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Optional<MatchScoreModel> maybeMatch = getMatch(request.getParameter("uuid"));

        if (maybeMatch.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/new-match");
            return;
        }

        request.setAttribute("match", maybeMatch.get());
        request.getRequestDispatcher("match-score.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Optional<MatchScoreModel> maybeMatch = getMatch(request.getParameter("matchId"));
        String playerIdString = request.getParameter("playerId");
        String playerString = request.getParameter("player");

        if (maybeMatch.isEmpty() || playerIdString == null || playerString == null) {
            response.sendRedirect(getReferer(request));
        }

        LOGGER.info("Received POST request for player: {}", playerString);

        Player player = playerString.equals((Player.PLAYER_ONE.getPlayerName())) ? Player.PLAYER_ONE : Player.PLAYER_TWO;

        LOGGER.info(player.getPlayerName());

        MatchScoreModel matchModel = maybeMatch.get();

        if (!matchModel.isMatchFinished()) {
            matchScoreCalculationService.updateScore(matchModel, player);
            response.sendRedirect(getReferer(request));
        } else {
            finishedMatchesPersistenceService.saveMatch(matchModel);
            ongoingMatchesService.finishMatch(matchModel.getId());
            response.sendRedirect(request.getContextPath() + "/matches");
        }
    }

    private Optional<MatchScoreModel> getMatch(String matchId) {
        if (matchId == null) {
            return Optional.empty();
        }

        return ongoingMatchesService.getMatch(UUID.fromString(matchId));
    }

    private static String getReferer(HttpServletRequest request) {
        if (request.getHeader("Referer") != null) {
            return request.getHeader("Referer");
        }
        return request.getContextPath() + "/new-match";
    }
}
