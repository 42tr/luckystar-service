package per.ku.luckystar.vo;

import lombok.Data;

@Data
public class Result<T> {
    private Integer code;
    private String msg;
    private T data;

    private Result(){}

    private Result(Integer code, String msg){
        this.code = code;
        this.msg = msg;
    }

    public static Result success(Object...data){
        Result result = new Result();
        result.setCode(ResultEnum.SUCCESS.getCode());
        result.setMsg(ResultEnum.SUCCESS.getMsg());
        if (data.length > 0){
            result.setData(data[0]);
        }

        return result;
    }

    public static Result error(Integer code, String msg){
        Result result = new Result();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }

    public static Result error(ResultEnum resultEnum){
        return new Result(resultEnum.getCode(), resultEnum.getMsg());
    }
}
