package per.ku.luckystar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import per.ku.luckystar.exception.LuckystarException;
import per.ku.luckystar.mybatis.dao.UserMapper;
import per.ku.luckystar.mybatis.entity.User;
import per.ku.luckystar.tool.RedisUtil;
import per.ku.luckystar.vo.ResultEnum;
import per.ku.luckystar.vo.UserInfo;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private RedisUtil redisUtil;

    @Override
    public String login(UserInfo userInfo) {
        try {
            User user = new User();
            user.setUserCode(userInfo.getUserCode());
            user.setPassword(userInfo.getPassword());
            user = userMapper.qryUser(user);
            if (user != null) {
                user.setPassword(null);
                redisUtil.set(userInfo.getToken(), user, 2 * 60 * 60);
                return user.getUserName();
            }
            return null;
        } catch (Exception e) {
            return null;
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
    public boolean isLoginStatus(String token) {
        if (StringUtils.isEmpty(token)){
            throw new LuckystarException(ResultEnum.NOT_LOGIN);
        }
        Long expire = redisUtil.getExpire(token);
        if (expire == -2) {
            throw new LuckystarException(ResultEnum.NOT_LOGIN);
        }
        // 如果小于半小时则重新赋值为2小时
        if (expire < 30 * 60) {
            redisUtil.setExpire(token, 2 * 60 * 60);
        }
        return true;
    }

    public User getUserInfo(String token) {
        return (User) redisUtil.get(token);
    }
}
