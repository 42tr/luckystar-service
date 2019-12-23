package per.ku.luckystar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import per.ku.luckystar.service.StarService;

import java.util.Map;

@RestController
public class StarController {
    @Autowired
    private StarService starService;

    @GetMapping("qryUpdateChapter")
    public Map<String, String> qryUpdateChapter(){
        Integer userId = 1;
        Integer starId = 1;
        Map<String, String> result = starService.qryUpdateChapter(userId, starId);
        return result;
    }
}
