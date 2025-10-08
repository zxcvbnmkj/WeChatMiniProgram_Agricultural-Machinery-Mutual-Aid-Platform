package com.machine.platform1.exceps;

import com.machine.platform1.common.ResultCode;

public class CustomException extends Exception {
    private String code;
    private String msg;
    public CustomException(String message, String code, String msg) {
        super(message);
        this.code = code;
        this.msg = msg;
    }
    public CustomException(ResultCode rc) {
        this.code = rc.code;
        this.msg = rc.msg;
    }
    public String getCode() {
        return code;
    }
    public String getMsg() {
        return msg;
    }
}
