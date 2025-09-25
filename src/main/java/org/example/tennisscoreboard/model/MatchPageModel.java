package org.example.tennisscoreboard.model;

import java.util.ArrayList;
import java.util.List;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatchPageModel {
    // Всего матчей
    private long totalMatches;
    // Общее количество страниц
    private long totalPages;
    // Матчи
    private List<MatchScoreModel> matchesOnPage = new ArrayList<>();
    // Текущая страница
    private long currentPage;
    // Количество матчей на одной странице
    private long pageSize;
}
