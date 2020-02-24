package per.ku.luckystar.mybatis.entity;

import lombok.Data;

@Data
public class Star {
    private int starId;
    private int userId;
    private String starCode;
    private String chapterId;
    private String chapterName;
    private String starName;
    private String starSource;
    private String starSourceCode;
}
