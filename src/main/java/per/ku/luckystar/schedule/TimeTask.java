package per.ku.luckystar.schedule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import per.ku.luckystar.crawler.Crawler;
import per.ku.luckystar.mybatis.dao.StarMapper;
import per.ku.luckystar.mybatis.entity.Star;
import per.ku.luckystar.tool.RedisUtil;

import java.util.List;

@Component
public class TimeTask {
    @Autowired
    private StarMapper starMapper;
    @Autowired
    private RedisUtil redisUtil;

    @Scheduled(fixedRate = 1000 * 60 * 30)
    public void qryLatestChapter() {
        List<Star> stars = starMapper.qryAllStar();
        for (Star star : stars) {
            String cacheName = "LATEST_CHAPTER_" + star.getStarCode() + "_" + star.getStarSourceCode();
            String latestChapterName = Crawler.qryLatestComicChapter(star.getStarCode(), star.getStarSourceCode());
            redisUtil.set(cacheName, latestChapterName, 60*60);
            System.out.println(cacheName);
        }
    }
}
