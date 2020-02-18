package per.ku.luckystar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import per.ku.luckystar.crawler.Crawler;
import per.ku.luckystar.mybatis.dao.HistoryStarMapper;
import per.ku.luckystar.mybatis.dao.StarMapper;
import per.ku.luckystar.mybatis.entity.HistoryStar;
import per.ku.luckystar.mybatis.entity.Star;
import per.ku.luckystar.mybatis.entity.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class StarServiceImpl implements StarService {
    @Autowired
    private StarMapper starMapper;

    @Override
    public Integer qryStarId(){
        Star star = new Star();
        star.setStarName("longzu");
        star.setStarId(2);
        int id = starMapper.qryStar(star).get(0).getStarId();
        return id;
    }

    @Override
    public List<Map<String, String>> qryStars(Integer userId) {
        Star star = new Star();
        star.setUserId(userId);
        List<Star> stars = starMapper.qryStar(star);
        List<Map<String, String>> list = new ArrayList<>();
        for (Star s : stars) {
            Map<String, String> map = new HashMap<>();
            map.put("starName", s.getStarName());
            map.put("starCode", s.getStarCode());
            map.put("chapterId", s.getChapterId());
            map.put("chapterName", s.getChapterName());
            map.put("latestChapterName", Crawler.qryLatestComicChapter(s.getStarCode()));
            list.add(map);
        }
        return list;
    }

    @Override
    public void updateChapter(Star star){
        starMapper.updateChapter(star);
    }


}
