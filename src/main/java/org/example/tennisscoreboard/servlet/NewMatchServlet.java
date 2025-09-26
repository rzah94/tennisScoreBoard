package org.example.tennisscoreboard.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;
import org.example.tennisscoreboard.model.PlayerScoreModel;
import org.example.tennisscoreboard.service.OngoingMatchesService;
import org.example.tennisscoreboard.service.PlayerService;
import org.example.tennisscoreboard.validator.PlayerValidator;

@WebServlet(value = "/new-match")
public class NewMatchServlet extends HttpServlet {
    private PlayerService playerService;
    private OngoingMatchesService ongoingMatchesService;

    @Override
    public void init() throws ServletException {
        super.init();
        playerService = (PlayerService) getServletContext().getAttribute("playerService");
        ongoingMatchesService = (OngoingMatchesService) getServletContext()
                .getAttribute("ongoingMatchesService");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("playerOne", "");
        request.setAttribute("playerTwo", "");
        request.getRequestDispatcher("new-match.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String playerOneName = request.getParameter("playerOne");
        String playerTwoName = request.getParameter("playerTwo");

        request.setAttribute("playerOne", playerOneName);
        request.setAttribute("playerTwo", playerTwoName);

        if (!PlayerValidator.isNameValid(playerOneName)) {
            request.setAttribute("errorMessage", "Имя первого игрока невалидно - допускаются буквы, пробелы, " +
                    "дефисы и 2-120 символа");
            request.getRequestDispatcher("new-match.jsp").forward(request, response);
            return;
        }
        if (!PlayerValidator.isNameValid(playerTwoName)) {
            request.setAttribute("errorMessage", "Имя второго игрока невалидно - допускаются буквы, пробелы, " +
                    "дефисы и 2-120 символа");
            request.getRequestDispatcher("new-match.jsp").forward(request, response);
            return;
        }

        if (playerOneName.equalsIgnoreCase(playerTwoName)) {
            request.setAttribute("errorMessage", "Имена игроков должны отличаться");
            request.getRequestDispatcher("new-match.jsp").forward(request, response);
            return;
        }

        PlayerScoreModel playerOne = playerService.savePlayer(playerOneName.trim());
        PlayerScoreModel playerTwo = playerService.savePlayer(playerTwoName.trim());

        UUID matchId = ongoingMatchesService.createNewMatch(playerOne, playerTwo);
        response.sendRedirect(request.getContextPath() + "/match-score?uuid=" + matchId);
    }
}
