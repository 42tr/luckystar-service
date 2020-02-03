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
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class StarController {
    @Autowired
    private StarService starService;
    @Autowired
    private LoginService loginService;

    @GetMapping("qryUpdateChapter")
    public List qryUpdateChapter() {
        Integer userId = 1;
        Integer starId = 1;
        return starService.qryUpdateChapter(userId, starId);
    }

    @GetMapping("qryDoupoChapter")
    public List<Map<String, String>> qryDoupoChapter(HttpServletRequest request) {

        String token = request.getHeader("token");
        User user = loginService.getUserInfo(token);
        System.out.println(user);
        return Crawler.qryComicChapter("49733");
    }

    @GetMapping("qryComicChapter")
    public List<Map<String, String>> qryComicChapter(String comicId) {
        return Crawler.qryComicChapter(comicId);
    }

    @GetMapping("qryDoupoChapterImages")
    public List<Map<String, String>> qryDoupoChapterImages(String chapterId) {

        return Crawler.qryChapterImages("49733", chapterId);
    }

    @GetMapping("qryDoupoChapterImagesBefore")
    public Map<String, Object> qryDoupoChapterImagesBefore(String chapterId) {
        return Crawler.qryChapterImagesBefore("49733", chapterId);
    }

    @GetMapping("qryDoupoChapterImagesAfter")
    public Map<String, Object> qryDoupoChapterImagesAfter(String chapterId) {
        return Crawler.qryChapterImagesAfter("49733", chapterId);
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
