package per.ku.luckystar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import per.ku.luckystar.service.StarService;

import java.util.List;

@RestController
public class StarController {
    @Autowired
    private StarService starService;

    @GetMapping("qryUpdateChapter")
    public List qryUpdateChapter(){
        Integer userId = 1;
        Integer starId = 1;
        return starService.qryUpdateChapter(userId, starId);
    }
}
