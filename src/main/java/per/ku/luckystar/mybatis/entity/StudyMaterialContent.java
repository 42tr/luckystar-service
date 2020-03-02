package per.ku.luckystar.mybatis.entity;

import lombok.Data;

@Data
public class StudyMaterialContent {
    private int contentId;
    private String contentContent;
    private String contentImgUrl;
    private String contentChoice;
    private String contentCorrectChoice;
}
