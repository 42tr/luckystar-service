package per.ku.luckystar.mybatis.dao;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;
import per.ku.luckystar.mybatis.entity.User;

@Mapper
@Component
public interface UserMapper {
    User qryUser(User user);

    void create(User user);
}
