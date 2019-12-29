package per.ku.luckystar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import per.ku.luckystar.mybatis.dao.UserMapper;
import per.ku.luckystar.mybatis.entity.User;
import per.ku.luckystar.tool.RedisUtil;
import per.ku.luckystar.vo.UserInfo;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private RedisUtil redisUtil;

    @Override
    public boolean login(UserInfo userInfo) {
        try {
            User user = new User();
            user.setUserCode(userInfo.getUserCode());
            user.setPassword(userInfo.getPassword());
            user = userMapper.qryUser(user);
            if (user != null) {
                redisUtil.set(userInfo.getToken(), user, 2 * 60 * 60);
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean register(UserInfo userInfo) {
        try {
            User user = new User();
            user.setUserCode(userInfo.getUserCode());
            user.setPassword(userInfo.getPassword());
            userMapper.create(user);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean isLogin(String token) {
        Long expire = redisUtil.getExpire(token);
        if (expire == -2) {
            return false;
        }
        // 如果小于半小时则重新赋值为2小时
        if (expire < 30 * 60) {
            redisUtil.setExpire(token, 2 * 60 * 60);
        }
        return true;
    }
}
