package pers.ku.luckystar.exception;

import pers.ku.luckystar.vo.ResultEnum;

// 声明自己需要的异常(注：继承 Exception 不会进行事务回滚， RuntimeException 才会进行事务回滚)
public class LuckymoneyException extends RuntimeException {
    private Integer code;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public LuckymoneyException(ResultEnum resultEnum){
        super(resultEnum.getMsg());
        this.code = resultEnum.getCode();
    }
}
