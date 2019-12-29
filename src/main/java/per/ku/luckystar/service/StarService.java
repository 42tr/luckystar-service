package per.ku.luckystar.service;

import java.util.List;

public interface StarService {
    Integer qryStarId();

    List qryUpdateChapter(Integer userId, Integer starId);
}
