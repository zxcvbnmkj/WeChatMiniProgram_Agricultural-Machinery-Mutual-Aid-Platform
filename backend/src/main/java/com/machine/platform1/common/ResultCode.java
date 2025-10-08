package com.machine.platform1.common;

public enum ResultCode {
    SUCCESS("0","成功"),
    ERROR("-1","捕获到全局错误"),

    USER_NONEXIST_ERROR("2001","用户不存在"),
    USER_ACCOUNT_ERROR("2002","账户或密码为空"),
    PASSWORD_ERROR("2003","密码错误");
    //2个成员变量
    public String code;
    public  String msg;
    //构造方法
    //外部方法中可以通过调用构造方法来生成它们自定义的枚举值，但外部生成的枚举值不会被存到这个枚举类中
    ResultCode(String code, String msg) {
        this.code=code;
        this.msg=msg;
    }
}
