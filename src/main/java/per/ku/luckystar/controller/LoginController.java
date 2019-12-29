package per.ku.luckystar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import per.ku.luckystar.exception.LuckystarException;
import per.ku.luckystar.service.LoginService;
import per.ku.luckystar.tool.CommonUtil;
import per.ku.luckystar.vo.ResultEnum;
import per.ku.luckystar.vo.UserInfo;

@RestController
@CrossOrigin
public class LoginController {
    @Autowired
    private LoginService loginService;

    /**
     * @param userInfo user login info
     * @return token
     */
    @GetMapping(value = "login")
    public String login(UserInfo userInfo) {
        if (userInfo == null
                || StringUtils.isEmpty(userInfo.getUserCode())
                || StringUtils.isEmpty(userInfo.getPassword())) {
            throw new LuckystarException(ResultEnum.LOGIN_ERROR);
        }

        String userCode = userInfo.getUserCode();
        String token = CommonUtil.generateToken(userCode);
        userInfo.setToken(token);
        if(!loginService.login(userInfo)){
            throw new LuckystarException(ResultEnum.LOGIN_ERROR);
        }
        return token;
    }

//    @PostMapping("register")
//    public Map<String, String> register(User user, HttpServletRequest request, HttpSession session){
//
//    }
}
