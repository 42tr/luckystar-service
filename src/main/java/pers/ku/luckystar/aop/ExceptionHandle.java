package pers.ku.luckystar.aop;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import pers.ku.luckystar.exception.LuckymoneyException;
import pers.ku.luckystar.vo.Result;

@ControllerAdvice
public class ExceptionHandle {

    @ExceptionHandler(value = Exception.class)
    @ResponseBody
    public Result handle(Exception e){
        if (e instanceof LuckymoneyException){
            LuckymoneyException luckymoneyException = (LuckymoneyException) e;
            return Result.error(luckymoneyException.getCode(), luckymoneyException.getMessage());
        }

        return Result.error(-1, e.getMessage());
    }
}
