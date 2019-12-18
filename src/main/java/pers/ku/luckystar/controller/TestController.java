package pers.ku.luckystar.controller;

import io.swagger.annotations.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import pers.ku.luckystar.vo.TestVo;

import java.util.HashMap;
import java.util.Map;

@Api("JUST FOR TEST")
@RestController
public class TestController {

    @ApiOperation(value="TEST FUNCTION", notes = "Ki Test")
    @GetMapping("test")
    public Map test(TestVo testVo, int v){
        Map map = new HashMap();
        map.put("x", testVo.getX());
        map.put("y", testVo.getY());
        map.put("v", v);
        return map;
    }

    @GetMapping("get")
    public Map testGet(){
        Map map = new HashMap();
        map.put("x", "x");
        return map;
    }
}
