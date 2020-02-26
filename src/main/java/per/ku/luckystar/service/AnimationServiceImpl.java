package per.ku.luckystar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import per.ku.luckystar.mybatis.dao.AnimationMapper;
import per.ku.luckystar.mybatis.entity.Animation;
import per.ku.luckystar.mybatis.entity.AnimationChapter;

import java.util.List;

@Service
public class AnimationServiceImpl implements AnimationService {
    @Autowired
    private AnimationMapper animationMapper;

    @Override
    public List<Animation> qryAnimations() {
        return animationMapper.qryAnimations();
    }

    @Override
    public List<AnimationChapter> qryAnimationChapters(String animationId) {
        return animationMapper.qryAnimationChapters(animationId);
    }
}
