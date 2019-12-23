package per.ku.luckystar.mybatis.dao;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;
import per.ku.luckystar.mybatis.entity.HistoryStar;

@Mapper
@Component
public interface HistoryStarMapper {
    HistoryStar qryHistoryStar(HistoryStar historyStar);
}
