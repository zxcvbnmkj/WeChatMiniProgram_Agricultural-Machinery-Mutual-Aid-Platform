package com.machine.platform1.exceps;

import cn.hutool.log.Log;
import cn.hutool.log.LogFactory;
import com.machine.platform1.common.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;

//控制器全局异常拦截
//该注解指明要监控的控制器包
@ControllerAdvice(basePackages="com.machine.platform1.controller")
public class GlobalExceptionHandle {
    //私有静态常量，存储日志
    private static final Log log= LogFactory.get();

    //负责监控所有expception异常，发生则调用该方法
    @ExceptionHandler(Exception.class)
    @ResponseBody //返回json串
    public Result error(HttpServletRequest request,Exception e){
        //控制台打印异常信息，给页面返回错误码
        log.error("Exception异常信息",e.getMessage());
        e.printStackTrace();
        return Result.error();
    }

    @ExceptionHandler(CustomException.class)
    //捕捉到CustomException异常发生则执行以下方法
    @ResponseBody //返回json串（该方法的返回值会作为响应体发送到前端）
    public Result customError(HttpServletRequest request,CustomException e){
        log.error("CustomException异常信息",e.getMsg());
        return Result.error(e.getCode(),e.getMsg());
    }

}
