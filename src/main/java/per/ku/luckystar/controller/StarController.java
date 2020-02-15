package per.ku.luckystar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import per.ku.luckystar.crawler.Crawler;
import per.ku.luckystar.mybatis.entity.User;
import per.ku.luckystar.service.LoginService;
import per.ku.luckystar.service.StarService;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class StarController {
    @Autowired
    private StarService starService;
    @Autowired
    private LoginService loginService;

    private static Map<String, String> comic2Id = new HashMap<>();
    {
        comic2Id.put("DouPoCangQiong", "49733");
        comic2Id.put("WuDongQianKun", "209107");
        comic2Id.put("DaZhuZai", "211516");
        comic2Id.put("TouXingJiuYueTian", "43");
    }

    @GetMapping("qryUpdateChapter")
    public List qryUpdateChapter() {
        Integer userId = 1;
        Integer starId = 1;
        return starService.qryUpdateChapter(userId, starId);
    }

    @GetMapping("qryChapter")
    public List<Map<String, String>> qryChapter(String comic) {

        return Crawler.qryComicChapter(comic2Id.get(comic));
    }

    @GetMapping("qryComicChapter")
    public List<Map<String, String>> qryComicChapter(String comicId) {
        return Crawler.qryComicChapter(comicId);
    }

    @GetMapping("qryChapterImages")
    public Map<String, Object> qryChapterImages(String comic, String chapterId) {
        return Crawler.qryChapterImages(comic2Id.get(comic), chapterId);
    }

    @GetMapping("qryChapterImagesBefore")
    public Map<String, Object> qryChapterImagesBefore(String comic, String chapterId) {
        return Crawler.qryChapterImagesBefore(comic2Id.get(comic), chapterId);
    }

    @GetMapping("qryChapterImagesAfter")
    public Map<String, Object> qryChapterImagesAfter(String comic, String chapterId) {
        return Crawler.qryChapterImagesAfter(comic2Id.get(comic), chapterId);
    }

    @GetMapping("searchComic")
    public List<Map<String, String>> searchComic(String comicName) {
        return Crawler.searchComic(comicName);
    }

    @GetMapping("qryStars")
    public List<Map<String, String>> qryStars(HttpServletRequest request) {
        String token = request.getHeader("token");
        User user = loginService.getUserInfo(token);
        if (user == null)
            return null;

        Integer userId = user.getUserId();

        return starService.qryStars(userId);
    }

}
