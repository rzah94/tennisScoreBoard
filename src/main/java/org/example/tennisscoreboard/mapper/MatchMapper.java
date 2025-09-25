package org.example.tennisscoreboard.mapper;

import org.example.tennisscoreboard.model.MatchEntity;
import org.example.tennisscoreboard.model.MatchScoreModel;

public class MatchMapper {
    public static MatchScoreModel toModel(MatchEntity entity) {
        return MatchScoreModel.builder()
                .playerOne(PlayerMapper.toModel(entity.getPlayerEntity1()))
                .playerTwo(PlayerMapper.toModel(entity.getPlayerEntity2()))
                .winner(PlayerMapper.toModel(entity.getWinner()))
                .build();
    }

    public static MatchEntity toEntity(MatchScoreModel matchScoreModel) {
        return MatchEntity.builder()
                .playerEntity1(PlayerMapper.toEntity(matchScoreModel.getPlayerOne()))
                .playerEntity2(PlayerMapper.toEntity(matchScoreModel.getPlayerTwo()))
                .winner(PlayerMapper.toEntity(matchScoreModel.getWinner()))
                .build();
    }
}
