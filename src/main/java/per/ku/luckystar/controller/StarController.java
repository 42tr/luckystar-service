package per.ku.luckystar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import per.ku.luckystar.crawler.Crawler;
import per.ku.luckystar.mybatis.entity.Star;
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

    @GetMapping("qryChapter")
    public List<Map<String, String>> qryChapter(String comicId, String starSourceCode) {
        return Crawler.qryComicChapter(comicId, starSourceCode);
    }

    @GetMapping("qryComicChapter")
    public List<Map<String, String>> qryComicChapter(String comicId, String starSourceCode) {
        return Crawler.qryComicChapter(comicId, starSourceCode);
    }

    @GetMapping("qryChapterImages")
    public Map<String, Object> qryChapterImages(HttpServletRequest request, String comicId, String chapterId, String starSourceCode) {
        Map<String, Object> map = Crawler.qryChapterImages(comicId, chapterId, starSourceCode);
        updateChapter(getUserId(request), comicId, (String) map.get("chapterId"), (String) map.get("chapterName"), starSourceCode);
        return map;
    }

    @GetMapping("qryChapterImagesBefore")
    public Map<String, Object> qryChapterImagesBefore(HttpServletRequest request, String comicId, String chapterId, String starSourceCode) {
        Map<String, Object> map = Crawler.qryChapterImagesBefore(comicId, chapterId, starSourceCode);
        updateChapter(getUserId(request), comicId, (String) map.get("chapterId"), (String) map.get("chapterName"), starSourceCode);
        return map;
    }

    @GetMapping("qryChapterImagesAfter")
    public Map<String, Object> qryChapterImagesAfter(HttpServletRequest request, String comicId, String chapterId, String starSourceCode) {
        Map<String, Object> map = Crawler.qryChapterImagesAfter(comicId, chapterId, starSourceCode);
        updateChapter(getUserId(request), comicId, (String) map.get("chapterId"), (String) map.get("chapterName"), starSourceCode);
        return map;
    }

    @GetMapping("searchComic")
    public List<Map<String, String>> searchComic(String comicName) {
        return Crawler.searchComic(comicName);
    }

    @GetMapping("qryStars")
    public List<Map<String, String>> qryStars(HttpServletRequest request) {
        Integer userId = getUserId(request);
        return starService.qryStars(userId);
    }

    private Integer getUserId(HttpServletRequest request) {
        String token = request.getHeader("token");
        User user = loginService.getUserInfo(token);
        if (user == null)
            return null;

        return user.getUserId();
    }

    private void updateChapter(Integer userId, String starCode, String chapterId, String chapterName, String starSourceCode) {
        Star star = new Star();
        star.setUserId(userId);
        star.setStarCode(starCode);
        star.setChapterId(chapterId);
        star.setChapterName(chapterName);
        star.setStarSourceCode(starSourceCode);
        starService.updateChapter(star);
    }

    @GetMapping("starComic")
    public String starComic(HttpServletRequest request, String comicId, String comicName, String starSource, String starSourceCode) {
        Integer userId = getUserId(request);
        if (userId==null)
            return "请先登录";
        return starService.starComic(userId, comicId, comicName, starSource, starSourceCode);
    }

}
