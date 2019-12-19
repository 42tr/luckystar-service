package pers.ku.luckystar.controller;

import io.swagger.annotations.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import pers.ku.luckystar.exception.LuckymoneyException;
import pers.ku.luckystar.vo.ResultEnum;
import pers.ku.luckystar.vo.TestVo;

import java.util.HashMap;
import java.util.Map;

@Api("JUST FOR TEST")
@RestController
public class TestController {

    @ApiOperation(value="TEST FUNCTION", notes = "Ki Test")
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

    @GetMapping("get2")
    public Map testGet2(){
        throw new LuckymoneyException(ResultEnum.UNKNOWN_ERROR);
    }

}
