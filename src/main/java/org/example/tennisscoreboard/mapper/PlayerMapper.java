package org.example.tennisscoreboard.mapper;

import org.example.tennisscoreboard.model.PlayerEntity;
import org.example.tennisscoreboard.model.PlayerScoreModel;

public class PlayerMapper {
    public static PlayerScoreModel toModel(PlayerEntity playerEntity) {
        return PlayerScoreModel.builder()
                .id(playerEntity.getId())
                .name(playerEntity.getName())
                .build();
    }

    public static PlayerEntity toEntity(PlayerScoreModel playerScoreModel) {
        return PlayerEntity.builder()
                .id(playerScoreModel.getId())
                .name(playerScoreModel.getName())
                .build();
    }
}
