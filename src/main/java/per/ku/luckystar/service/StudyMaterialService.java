package per.ku.luckystar.service;

import per.ku.luckystar.mybatis.entity.StudyMaterialClassification;
import per.ku.luckystar.mybatis.entity.StudyMaterialContent;
import per.ku.luckystar.mybatis.entity.StudyMaterialTitle;

import java.util.List;

public interface StudyMaterialService {
    List<StudyMaterialClassification> qryClassification();
    List<StudyMaterialTitle> qryTitle(String classId);
    List<StudyMaterialContent> qryContent(String titleId);
}
