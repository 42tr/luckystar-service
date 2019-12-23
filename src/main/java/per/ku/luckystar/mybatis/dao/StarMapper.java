package per.ku.luckystar.mybatis.dao;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;
import per.ku.luckystar.mybatis.entity.Star;

@Mapper
@Component
public interface StarMapper {
    Star qryStarByName(Star star);
}
