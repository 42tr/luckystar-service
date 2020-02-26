package per.ku.luckystar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import per.ku.luckystar.mybatis.entity.Animation;
import per.ku.luckystar.mybatis.entity.AnimationChapter;
import per.ku.luckystar.service.AnimationService;

import java.util.List;

@RestController
@CrossOrigin
public class AnimationController {
    @Autowired
    private AnimationService animationService;

    @GetMapping("qryAnimations")
    public List<Animation> qryAnimations() {
        return animationService.qryAnimations();
    }

    @GetMapping("qryAnimationChapters")
    public List<AnimationChapter> qryAnimationChapters(String animationId) {
        return animationService.qryAnimationChapters(animationId);
    }
}
