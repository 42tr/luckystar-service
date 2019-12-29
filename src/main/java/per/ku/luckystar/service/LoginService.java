package per.ku.luckystar.service;

import per.ku.luckystar.vo.UserInfo;

public interface LoginService {
    boolean login(UserInfo userInfo);
    boolean register(UserInfo userInfo);
    boolean isLogin(String token);
}
