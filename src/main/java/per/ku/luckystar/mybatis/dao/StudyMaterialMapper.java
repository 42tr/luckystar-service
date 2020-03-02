package per.ku.luckystar.mybatis.dao;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;
import per.ku.luckystar.mybatis.entity.StudyMaterialClassification;
import per.ku.luckystar.mybatis.entity.StudyMaterialContent;
import per.ku.luckystar.mybatis.entity.StudyMaterialTitle;

import java.util.List;

@Mapper
@Component
public interface StudyMaterialMapper {
    List<StudyMaterialClassification> qryClassification();

    List<StudyMaterialTitle> qryTitle(String classId);

    List<StudyMaterialContent> qryContent(String titleId);
}
