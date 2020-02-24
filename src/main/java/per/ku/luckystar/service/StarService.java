package per.ku.luckystar.service;

import per.ku.luckystar.mybatis.entity.Star;

import java.util.List;
import java.util.Map;

public interface StarService {
    Integer qryStarId();

    List<Map<String, String>> qryStars(Integer userId);

    void updateChapter(Star star);

    String starComic(Integer userId, String starId, String starName, String starSource, String starSourceCode);
}
