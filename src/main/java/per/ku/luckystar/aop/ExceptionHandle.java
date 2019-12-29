package per.ku.luckystar.aop;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import per.ku.luckystar.exception.LuckystarException;
import per.ku.luckystar.vo.Result;
import per.ku.luckystar.vo.ResultEnum;

@ControllerAdvice
public class ExceptionHandle {

    @ExceptionHandler(value = Exception.class)
    @ResponseBody
    public Result handle(Exception e){
        if (e instanceof LuckystarException){
            LuckystarException luckystarException = (LuckystarException) e;
            return Result.error(luckystarException.getCode(), luckystarException.getMessage());
        }

        return Result.error(ResultEnum.UNKNOWN_ERROR.getCode(), e.getMessage());
    }
}
