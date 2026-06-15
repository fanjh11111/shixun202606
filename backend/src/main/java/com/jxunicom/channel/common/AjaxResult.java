package com.jxunicom.channel.common;

import java.util.HashMap;

public class AjaxResult extends HashMap<String, Object> {
    private static final long serialVersionUID = 1L;

    public static final int SUCCESS = 200;
    public static final int ERROR = 500;

    public AjaxResult() {
    }

    public AjaxResult(int code, String msg) {
        put("code", code);
        put("msg", msg);
    }

    public static AjaxResult success() {
        return new AjaxResult(SUCCESS, "操作成功");
    }

    public static AjaxResult success(Object data) {
        AjaxResult result = success();
        result.put("data", data);
        return result;
    }

    public static AjaxResult success(String msg, Object data) {
        AjaxResult result = new AjaxResult(SUCCESS, msg);
        result.put("data", data);
        return result;
    }

    public static AjaxResult error(String msg) {
        return new AjaxResult(ERROR, msg);
    }

    public AjaxResult token(String token) {
        put("token", token);
        return this;
    }
}
