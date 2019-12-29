package per.ku.luckystar.controller;

import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import per.ku.luckystar.service.StarService;
import per.ku.luckystar.tool.RedisUtil;
import per.ku.luckystar.vo.TestVo;

import java.util.HashMap;
import java.util.Map;

@Api("JUST FOR TEST")
@RestController
public class TestController {
    @Autowired
    private StarService starService;
    @Autowired
    private RedisUtil redisUtil;

    @GetMapping("mybatis")
    public String qryStarId(){
        Integer id = starService.qryStarId();
        return String.valueOf(id);
    }

    @ApiOperation(value="TEST FUNCTION", notes = "Ki test")
    @GetMapping("test")
    public Map<String, String> test(TestVo testVo, int v){
        Map<String, String> map = new HashMap<>();
        map.put("x", String.valueOf(testVo.getX()));
        map.put("y", String.valueOf(testVo.getY()));
        map.put("v", String.valueOf(v));
        return map;
    }

    @GetMapping("get")
    public Map<String, String> testGet(){
        Map<String, String> map = new HashMap<>();
        map.put("x", "x");
        return map;
    }

    @GetMapping("redis")
    public Map testRedis(){
        String str = (String) redisUtil.get("caches1");
        redisUtil.set("k", "kiss", 30);
        redisUtil.set("v", "vi");
        Map map = new HashMap();
        map.put("x", str);
        return map;
    }

    @GetMapping("redisTime")
    public Long redisTime(String key){
        System.out.println(key);
        Long time = redisUtil.getExpire(key);
        return time;
    }



}
