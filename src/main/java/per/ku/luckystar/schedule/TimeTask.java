package per.ku.luckystar.schedule;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import per.ku.luckystar.crawler.Crawler;
import per.ku.luckystar.mybatis.dao.StarMapper;
import per.ku.luckystar.mybatis.entity.LatestChapter;
import per.ku.luckystar.mybatis.entity.Star;
import per.ku.luckystar.tool.EmailUtil;
import per.ku.luckystar.tool.RedisUtil;

import java.security.GeneralSecurityException;
import java.util.List;

@Slf4j
@Component
public class TimeTask {
    @Autowired
    private StarMapper starMapper;
    @Autowired
    private RedisUtil redisUtil;

    @Scheduled(cron = "0 0/30 * * * ?")
    public void qryLatestChapter() {
        log.info("----------------- TIME SCHEDULE START -----------------");
        log.info("(((qryLatestChapter START)))");
        List<LatestChapter> latestChapters = starMapper.qryLatestChapter();
        log.info("(((qryLatestChapter END)))");

        log.info("(((qryAllStar START)))");
        List<Star> stars = starMapper.qryAllStar();
        log.info("(((qryAllStar END)))");
        String updateComic = "";
        for (Star star : stars) {
            String cacheName = "LATEST_CHAPTER_" + star.getStarCode() + "_" + star.getStarSourceCode();
            log.info(cacheName);
            String latestChapterName;
            try {
                latestChapterName = Crawler.qryLatestComicChapter(star.getStarCode(), star.getStarSourceCode());
            } catch (Exception e) {
                log.error("~~~~~~~~ ERROR CRAWLER ~~~~~~~~");
                continue;
            }

            log.info("(((SET REDIS START)))");
            redisUtil.set(cacheName, latestChapterName, 60 * 60);
            log.info("(((SET REDIS END)))");
            for (LatestChapter latestChapter : latestChapters) {
                if (!latestChapter.getCode().equals(star.getStarCode())) {
                    continue;
                }
                if (!latestChapter.getLatestChapter().equals(latestChapterName)) {
                    updateComic += updateComic.length() == 0 ? "" : "、";
                    updateComic += latestChapter.getName();
                    latestChapter.setLatestChapter(latestChapterName);
                    log.info("(((updateLatestChapter START)))");
                    starMapper.updateLatestChapter(latestChapter);
                    log.info("(((updateLatestChapter END)))");
                }
            }
        }
        if (updateComic.length() > 0) {
            String acceptor = "1055894396@qq.com";
            String title = "漫画更新啦";
            String content = updateComic + "已更新";
            try {
                EmailUtil.sendMail(acceptor, title, content);
            } catch (GeneralSecurityException e) {
                log.error(e.getMessage());
            }
        }
        log.info("----------------- TIME SCHEDULE END -----------------");
    }
}
