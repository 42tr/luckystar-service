package per.ku.luckystar.schedule;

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
import java.util.Date;
import java.util.List;

@Component
public class TimeTask {
    @Autowired
    private StarMapper starMapper;
    @Autowired
    private RedisUtil redisUtil;

    @Scheduled(fixedRate = 1000 * 60 * 30)
    public void qryLatestChapter() {
        List<LatestChapter> latestChapters = starMapper.qryLatestChapter();

        List<Star> stars = starMapper.qryAllStar();
        String updateComic = "";
        for (Star star : stars) {
            String cacheName = "LATEST_CHAPTER_" + star.getStarCode() + "_" + star.getStarSourceCode();
            String latestChapterName = Crawler.qryLatestComicChapter(star.getStarCode(), star.getStarSourceCode());
            redisUtil.set(cacheName, latestChapterName, 60 * 60);
            for (LatestChapter latestChapter : latestChapters) {
                if (!latestChapter.getCode().equals(star.getStarCode())) {
                    continue;
                }
                if (!latestChapter.getLatestChapter().equals(latestChapterName)) {
                    updateComic += updateComic.length() == 0 ? "" : "、";
                    updateComic += latestChapter.getName();
                    latestChapter.setLatestChapter(latestChapterName);
                    starMapper.updateLatestChapter(latestChapter);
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
                System.out.println(e.getMessage());
            }
        }
    }

    @Scheduled(fixedRate = 1000 * 6)
    public void test() {
        System.out.println(new Date());
    }
}
