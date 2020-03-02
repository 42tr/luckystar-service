package per.ku.luckystar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import per.ku.luckystar.mybatis.entity.StudyMaterialClassification;
import per.ku.luckystar.mybatis.entity.StudyMaterialContent;
import per.ku.luckystar.mybatis.entity.StudyMaterialTitle;
import per.ku.luckystar.service.StudyMaterialService;

import java.util.List;

@RestController
@RequestMapping("study_material")
public class StudyMaterialController {
    @Autowired
    private StudyMaterialService studyMaterialService;

    @PostMapping("qryClassification")
    public List<StudyMaterialClassification> qryClassification() {
        return studyMaterialService.qryClassification();
    }

    @PostMapping("qryTitle")
    public List<StudyMaterialTitle> qryTitle (String classId) {
        return studyMaterialService.qryTitle(classId);
    }

    @PostMapping("qryContent")
    public List<StudyMaterialContent> qryContent (String titleId) {
        return studyMaterialService.qryContent(titleId);
    }

}
