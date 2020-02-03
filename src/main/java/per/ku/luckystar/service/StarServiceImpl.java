package per.ku.luckystar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import per.ku.luckystar.crawler.Crawler;
import per.ku.luckystar.mybatis.dao.HistoryStarMapper;
import per.ku.luckystar.mybatis.dao.StarMapper;
import per.ku.luckystar.mybatis.entity.HistoryStar;
import per.ku.luckystar.mybatis.entity.Star;
import per.ku.luckystar.mybatis.entity.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class StarServiceImpl implements StarService {
    @Autowired
    private StarMapper starMapper;
    @Autowired
    private HistoryStarMapper historyStarMapper;

    @Override
    public Integer qryStarId(){
        Star star = new Star();
        star.setStarName("longzu");
        star.setStarId(2);
        int id = starMapper.qryStar(star).getStarId();
        return id;
    }

    @Override
    public List qryUpdateChapter(Integer userId, Integer starId){
//        HistoryStar historyStar = new HistoryStar();
//        historyStar.setUserId(userId);
//        historyStar.setStarId(starId);
//        HistoryStar historyStarInfo = historyStarMapper.qryHistoryStar(historyStar);
//        Map<String, String> latestChapterInfo = new HashMap<>();
//        // TODO add the logic of other star
//        if (starId==1){
//            latestChapterInfo = Crawler.getLongzuLatestChapter();
//        }
//        String latestChapter = latestChapterInfo.get("chapter");
//        String latestChapterHref = latestChapterInfo.get("href");
//        boolean isLatestChapter = historyStarInfo==null?true:!latestChapter.equals(historyStarInfo.getChapter());
//
//        Map<String, String> resultMap = new HashMap<>();
//        resultMap.put("isUpdate", String.valueOf(isLatestChapter));
//        resultMap.put("chapter", latestChapter);
//        resultMap.put("href", latestChapterHref);

        List resultList = new ArrayList();
//        resultList.add(resultMap);
        return resultList;
    }

    @Override
    public List<Map<String, String>> qryStars(Integer userId) {
        List<Map<String, String>> list = new ArrayList<>();

        HistoryStar historyStarInfo = new HistoryStar();
        historyStarInfo.setUserId(userId);
        List<HistoryStar> historyStars = historyStarMapper.qryHistoryStar(historyStarInfo);
        if (historyStars.size()==0)
            return list;

        for (HistoryStar historyStar : historyStars) {
            Map<String, String> map = new HashMap<>();

            Integer starId = historyStar.getStarId();
            Star starInfo = new Star();
            starInfo.setStarId(starId);
            Star star = starMapper.qryStar(starInfo);
            String source = star.getStarSource();
            String id = star.getStarCode();
            if (source.equals("mankezhan")){
                Map<String, String> latest = Crawler.qryLatestComicChapter(id);
                map.putAll(latest);
            }

            map.put("history", historyStar.getChapter());
            map.put("starName", star.getStarName());
            map.put("starCode", star.getStarCode());
            list.add(map);
        }

        return list;
    }


}
