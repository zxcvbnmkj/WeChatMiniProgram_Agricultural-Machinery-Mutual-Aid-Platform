package com.machine.platform1.common;

//统一返回前端结果的类,3个成员变量
public class Result<T> {
    //返回码
    private String code;
    //返回的中文信息
    private String msg;
    //返回的对象(数据库的表，T就是表名对应的类)
    private T data;
    //....

    //2个构造方法
    public Result(T data)
    {
        this.data=data;
    }
    public Result(){}


    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    //以下2个方法是不带参数的成功/错误提示。也可以重载该方法，为方法添加参数（即那3个成员变量作为参数）
    //调用这个方法，可以返回这个类本身的一个参数被设置为成功的对象
    public static Result success(){
        Result rt=new Result<>();
        rt.setCode(ResultCode.SUCCESS.code);
        rt.setMsg(ResultCode.SUCCESS.msg);
        return rt;
    }
    public static Result success(Object data){
        Result rt=new Result<>();
        rt.setCode(ResultCode.SUCCESS.code);
        rt.setMsg(ResultCode.SUCCESS.msg);
        rt.setData(data);
        return rt;
    }
    public static Result error(){
        Result rt=new Result<>();
        rt.setCode(ResultCode.ERROR.code);
        rt.setMsg(ResultCode.ERROR.msg);
        return rt;
    }
    //错误码和错误信息不用本类中的，靠外部传入
    public static Result error(String code,String msg){
        Result rt=new Result<>();
        rt.setCode(code);
        rt.setMsg(msg);
        return rt;
    }
}
