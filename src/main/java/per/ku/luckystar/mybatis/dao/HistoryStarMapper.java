package per.ku.luckystar.mybatis.dao;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;
import per.ku.luckystar.mybatis.entity.HistoryStar;

import java.util.List;

@Mapper
@Component
public interface HistoryStarMapper {
    List<HistoryStar> qryHistoryStar(HistoryStar historyStar);
}
