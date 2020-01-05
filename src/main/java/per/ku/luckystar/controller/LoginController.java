package per.ku.luckystar.controller;

import com.alibaba.fastjson.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import per.ku.luckystar.exception.LuckystarException;
import per.ku.luckystar.service.LoginService;
import per.ku.luckystar.tool.CommonUtil;
import per.ku.luckystar.tool.DESUtil;
import per.ku.luckystar.vo.ResultEnum;
import per.ku.luckystar.vo.UserInfo;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin
public class LoginController {
    @Autowired
    private LoginService loginService;

    /**
     * @param param user login info
     * @return token
     */
    @GetMapping(value = "login")
    public Map login(String param) {
        param = DESUtil.decryption(param);
        UserInfo userInfo = JSONObject.parseObject(param, UserInfo.class);
        if (userInfo == null
                || StringUtils.isEmpty(userInfo.getUserCode())
                || StringUtils.isEmpty(userInfo.getPassword())) {
            throw new LuckystarException(ResultEnum.LOGIN_ERROR);
        }

        String userCode = userInfo.getUserCode();
        String token = CommonUtil.generateToken(userCode);
        userInfo.setToken(token);
        String userName = loginService.login(userInfo);
        if (userName == null) {
            throw new LuckystarException(ResultEnum.LOGIN_ERROR);
        }

        Map<String, String> map = new HashMap<>();
        map.put("token", token);
        map.put("userName", userName);
        return map;
    }

//    @PostMapping("register")
//    public Map<String, String> register(User user, HttpServletRequest request, HttpSession session){
//
//    }
}
