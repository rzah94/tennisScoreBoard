package org.example.tennisscoreboard.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;
import org.example.tennisscoreboard.service.FinishedMatchesPersistenceService;

@WebServlet(value = "/matches")
public class MatchesServlet extends HttpServlet {
    private static final int MATCHES_PER_PAGE = 5;
    private FinishedMatchesPersistenceService finishedMatchesPersistenceService;

    @Override
    public void init() throws ServletException {
        super.init();
        finishedMatchesPersistenceService = (FinishedMatchesPersistenceService) getServletContext()
                .getAttribute("finishedMatchesPersistenceService");
        finishedMatchesPersistenceService.saveRandomMatches();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String filterByPlayerName = request.getParameter("filter_by_player_name");
        int currentPageNumber = getCurrentPageNumber(request);

        // Работа с фильтром по имени игрока
        if (filterByPlayerName == null || filterByPlayerName.isEmpty()) {
            request.setAttribute("matchPage",
                    finishedMatchesPersistenceService.getAllMatches(currentPageNumber, MATCHES_PER_PAGE));
        } else {
            request.setAttribute("matchPage",
                    finishedMatchesPersistenceService.getAllMatchesByPlayerName(filterByPlayerName,
                            currentPageNumber, MATCHES_PER_PAGE));
        }

        request.setAttribute("filterByPlayerName", filterByPlayerName);

        request.getRequestDispatcher("/matches.jsp").forward(request, response);
    }

    private int getCurrentPageNumber(HttpServletRequest request) {
        return Optional.ofNullable(request.getParameter("page"))
                .map(page -> {
                    try {
                        return Integer.parseInt(page);
                    } catch (NumberFormatException e) {
                        return 1;
                    }
                })
                .filter(page -> page > 0)
                .orElse(1);
    }
}