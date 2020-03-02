package per.ku.luckystar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import per.ku.luckystar.mybatis.dao.StudyMaterialMapper;
import per.ku.luckystar.mybatis.entity.StudyMaterialClassification;
import per.ku.luckystar.mybatis.entity.StudyMaterialContent;
import per.ku.luckystar.mybatis.entity.StudyMaterialTitle;

import java.util.List;

@Service
public class StudyMaterialServiceImpl implements StudyMaterialService {
    @Autowired
    private StudyMaterialMapper studyMaterialMapper;

    @Override
    public List<StudyMaterialClassification> qryClassification() {
        return studyMaterialMapper.qryClassification();
    }

    @Override
    public List<StudyMaterialTitle> qryTitle(String classId) {
        return studyMaterialMapper.qryTitle(classId);
    }

    @Override
    public List<StudyMaterialContent> qryContent(String titleId) {
        return studyMaterialMapper.qryContent(titleId);
    }
}
