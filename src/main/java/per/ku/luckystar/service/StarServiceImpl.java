package per.ku.luckystar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import per.ku.luckystar.crawler.Crawler;
import per.ku.luckystar.mybatis.dao.StarMapper;
import per.ku.luckystar.mybatis.entity.Star;
import per.ku.luckystar.tool.RedisUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class StarServiceImpl implements StarService {
    @Autowired
    private StarMapper starMapper;
    @Autowired
    private RedisUtil redisUtil;

    @Override
    public Integer qryStarId() {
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
            String cacheName = "LATEST_CHAPTER_" + s.getStarCode() + "_" + s.getStarSourceCode();
            String latestChapterName = String.valueOf(redisUtil.get(cacheName));
            if (latestChapterName == "null") {
                latestChapterName = Crawler.qryLatestComicChapter(s.getStarCode(), s.getStarSourceCode());
                redisUtil.set(cacheName, latestChapterName, 60*60);
            }
            map.put("latestChapterName", latestChapterName);
            map.put("starSource", s.getStarSource());
            map.put("starSourceCode", s.getStarSourceCode());
            list.add(map);
        }
        return list;
    }

    @Override
    public void updateChapter(Star star) {
        starMapper.updateChapter(star);
    }

    @Override
    public String starComic(Integer userId, String starCode, String starName, String starSource, String starSourceCode) {
        Star star = new Star();
        star.setUserId(userId);
        star.setStarCode(starCode);
        star.setStarName(starName);
        star.setStarSource(starSource);
        star.setStarSourceCode(starSourceCode);
        boolean isExist =  starMapper.qryStar(star).size() > 0;
        if (isExist) {
            // delete
            starMapper.cancelStar(star);
            return "取消收藏成功";
        } else {
            //add
            starMapper.addStar(star);
            return "收藏成功";
        }

    }


}
