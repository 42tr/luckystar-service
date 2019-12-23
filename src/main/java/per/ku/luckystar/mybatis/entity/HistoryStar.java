package per.ku.luckystar.mybatis.entity;

import lombok.Data;

import java.util.Date;

@Data
public class HistoryStar {
    private Integer historyStarId;
    private Integer userId;
    private Integer starId;
    private String chapter;
    private Date lastCheckData;
}
