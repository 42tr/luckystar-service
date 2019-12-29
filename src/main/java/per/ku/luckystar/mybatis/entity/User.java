package per.ku.luckystar.mybatis.entity;

import lombok.Data;

@Data
public class User {
    private Integer userId;
    private String userCode;
    private String userName;
    private String password;
}
