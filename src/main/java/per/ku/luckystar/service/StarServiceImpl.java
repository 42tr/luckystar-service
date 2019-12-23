package per.ku.luckystar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import per.ku.luckystar.mybatis.dao.StarMapper;
import per.ku.luckystar.mybatis.entity.Star;

@Service
@Transactional
public class StarServiceImpl implements StarService {
    @Autowired
    private StarMapper starMapper;

    @Override
    public Integer qryStarId(){
        Star star = new Star();
        star.setStarName("longzu");
        star.setStarId(2);
        int id = starMapper.qryStarByName(star).getStarId();
        return id;
    }
}
