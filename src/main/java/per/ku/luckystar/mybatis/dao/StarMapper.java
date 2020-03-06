package per.ku.luckystar.mybatis.dao;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;
import per.ku.luckystar.mybatis.entity.LatestChapter;
import per.ku.luckystar.mybatis.entity.Star;

import java.util.List;

@Mapper
@Component
public interface StarMapper {
    List<Star> qryStar(Star star);

    List<Star> qryAllStar();

    int updateChapter(Star star);

    int cancelStar(Star star);

    int addStar(Star star);

    List<LatestChapter> qryLatestChapter();

    int updateLatestChapter(LatestChapter latestChapter);

    int insertLatestChapter(LatestChapter latestChapter);
}
