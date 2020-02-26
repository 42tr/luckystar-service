package per.ku.luckystar.service;

import per.ku.luckystar.mybatis.entity.Animation;
import per.ku.luckystar.mybatis.entity.AnimationChapter;

import java.util.List;

public interface AnimationService {
    List<Animation> qryAnimations();
    List<AnimationChapter> qryAnimationChapters(String animationId);
}
