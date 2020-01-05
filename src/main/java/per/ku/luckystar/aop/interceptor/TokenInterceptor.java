package per.ku.luckystar.aop.interceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import per.ku.luckystar.service.LoginService;
import per.ku.luckystar.tool.RedisUtil;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Map;

@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private LoginService loginService;

    //请求处理前调用,我们只需要在这里写验证登陆状态的业务逻辑，就可以在用户调用指定接口之前验证登陆状态了
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        System.out.println("=============呜呜啦啦，进入拦截器了=================================");

        String token = request.getHeader("token");
        String Accept = request.getHeader("Accept");
//        Map map = request.getParameterMap();
//        request.get
//        return loginService.isLoginStatus(token);
        return true;
    }

    //请求处理后，渲染ModelAndView前调用
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        System.out.println("=============呜呜啦啦，进入拦截器了,请求处理后，渲染ModelAndView前调用。=================================");

    }

    //渲染ModelAndView后调用
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        System.out.println("=============呜呜啦啦，进入拦截器了,渲染ModelAndView后调用。=================================");
    }
}
