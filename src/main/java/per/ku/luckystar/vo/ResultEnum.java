package per.ku.luckystar.vo;

//创建返回结果的枚举，将所有返回结果写入其中，方便维护
public enum ResultEnum {
    SUCCESS(0, "成功"),
    UNKNOWN_ERROR(-1, "未知错误"),
    NOT_LOGIN(-2, "请先登录"),
    LOGIN_ERROR(-3, "账号或密码错误"),
    LAST_CHAPTER(-4001, "该章为最后一章"),
    FIRST_CHAPTER(-4002, "该章为第一章")
    ;
    private Integer code;
    private String msg;

    ResultEnum(Integer code, String msg){
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}

