package per.ku.luckystar.aop;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import per.ku.luckystar.exception.LuckymoneyException;
import per.ku.luckystar.vo.Result;
import per.ku.luckystar.vo.ResultEnum;

@ControllerAdvice
public class ExceptionHandle {

    @ExceptionHandler(value = Exception.class)
    @ResponseBody
    public Result handle(Exception e){
        if (e instanceof LuckymoneyException){
            LuckymoneyException luckymoneyException = (LuckymoneyException) e;
            return Result.error(luckymoneyException.getCode(), luckymoneyException.getMessage());
        }

        return Result.error(ResultEnum.UNKNOWN_ERROR.getCode(), e.getMessage());
    }
}
