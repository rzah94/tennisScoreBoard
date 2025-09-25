package org.example.tennisscoreboard.service;

import java.util.Optional;
import org.example.tennisscoreboard.dao.PlayerDao;
import org.example.tennisscoreboard.exception.PlayerAlreadyExistsException;
import org.example.tennisscoreboard.model.PlayerEntity;
import org.example.tennisscoreboard.model.PlayerScoreModel;

public class PlayerService {
    private final PlayerDao playerDao = new PlayerDao();

    public PlayerScoreModel savePlayer(String name) {
        PlayerEntity playerEntity;

        try {
            playerEntity = playerDao.save(new PlayerEntity(name));
        } catch (PlayerAlreadyExistsException e) {
            playerEntity = getPlayer(name).orElseThrow(() -> new RuntimeException("Игрок не найден"));
        }

        return new PlayerScoreModel(playerEntity.getId(), playerEntity.getName());
    }

    private Optional<PlayerEntity> getPlayer(String name) {
        return playerDao.findByName(name);
    }
}
