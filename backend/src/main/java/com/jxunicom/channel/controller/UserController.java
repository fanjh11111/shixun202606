package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.AjaxResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RestController
public class UserController {
    @GetMapping("/getInfo")
    public AjaxResult getInfo() {
        Map<String, Object> user = new HashMap<String, Object>();
        user.put("userId", 1);
        user.put("userName", "admin");
        user.put("nickName", "省分管理员");
        user.put("avatar", "");

        AjaxResult result = AjaxResult.success();
        result.put("user", user);
        result.put("roles", Arrays.asList("admin"));
        result.put("permissions", Arrays.asList("*:*:*"));
        result.put("isDefaultModifyPwd", false);
        result.put("isPasswordExpired", false);
        result.put("pwdChrtype", "");
        return result;
    }

    @GetMapping("/getRouters")
    public AjaxResult getRouters() {
        return AjaxResult.success(Arrays.asList());
    }
}
