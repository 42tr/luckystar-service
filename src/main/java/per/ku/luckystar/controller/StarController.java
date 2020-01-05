package per.ku.luckystar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import per.ku.luckystar.crawler.Crawler;
import per.ku.luckystar.service.StarService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class StarController {
    @Autowired
    private StarService starService;

    @GetMapping("qryUpdateChapter")
    public List qryUpdateChapter(){
        Integer userId = 1;
        Integer starId = 1;
        return starService.qryUpdateChapter(userId, starId);
    }

    @GetMapping("qryDoupoChapter")
    public List<Map<String, String>> qryDoupoChapter(){
        return Crawler.getDoupoChapter();
    }

    @GetMapping("qryDoupoChapterImages")
    public List<Map<String, String>> qryDoupoChapterImages(String chapterId){
        return Crawler.qryDoupoChapterImages(chapterId);
    }

    @GetMapping("qryDoupoChapterImagesBefore")
    public Map<String, Object> qryDoupoChapterImagesBefore(String chapterId){
        return Crawler.qryDoupoChapterImagesBefore(chapterId);
    }

    @GetMapping("qryDoupoChapterImagesAfter")
    public Map<String, Object> qryDoupoChapterImagesAfter(String chapterId){
        return Crawler.qryDoupoChapterImagesAfter(chapterId);
    }

}
