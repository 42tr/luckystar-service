package per.ku.luckystar.service;

import java.util.Map;

public interface StarService {
    Integer qryStarId();

    Map<String, String> qryUpdateChapter(Integer userId, Integer starId);
}
