package per.ku.luckystar.mybatis.entity;

import lombok.Data;

@Data
public class AnimationChapter {
    private int animationChapterId;
    private int animationId;
    private int animationChapterIndex;
    private String animationChapterName;
    private String source;
}
