package org.example.tennisscoreboard.config;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.example.tennisscoreboard.service.FinishedMatchesPersistenceService;
import org.example.tennisscoreboard.service.MatchScoreCalculationService;
import org.example.tennisscoreboard.service.OngoingMatchesService;
import org.example.tennisscoreboard.service.PlayerService;

@WebListener
public class ApplicationContextListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext servletContext = sce.getServletContext();
        servletContext.setAttribute("ongoingMatchesService", new OngoingMatchesService());
        servletContext.setAttribute("playerService", new PlayerService());
        servletContext.setAttribute("matchScoreCalculationService", new MatchScoreCalculationService());
        servletContext.setAttribute("finishedMatchesPersistenceService", new FinishedMatchesPersistenceService());
    }
}
