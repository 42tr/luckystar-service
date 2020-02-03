package per.ku.luckystar.service;

import java.util.List;
import java.util.Map;

public interface StarService {
    Integer qryStarId();

    List qryUpdateChapter(Integer userId, Integer starId);

    List<Map<String, String>> qryStars(Integer userId);
}
