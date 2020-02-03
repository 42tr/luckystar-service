package per.ku.luckystar.service;

import per.ku.luckystar.mybatis.entity.User;
import per.ku.luckystar.vo.UserInfo;

public interface LoginService {
    String login(UserInfo userInfo);
    boolean register(UserInfo userInfo);
    boolean isLoginStatus(String token);
    User getUserInfo(String token);
}
