package per.ku.luckystar.mybatis.dao;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;
import per.ku.luckystar.mybatis.entity.Animation;
import per.ku.luckystar.mybatis.entity.AnimationChapter;

import java.util.List;

@Mapper
@Component
public interface AnimationMapper {
    List<Animation> qryAnimations();

    List<AnimationChapter> qryAnimationChapters(String animationId);
}
