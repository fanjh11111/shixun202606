package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.AjaxResult;
import com.jxunicom.channel.domain.LoginBody;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    @Value("${channel.demo.token:mock-token-admin}")
    private String demoToken;

    @PostMapping("/login")
    public AjaxResult login(@Validated @RequestBody LoginBody loginBody) {
        if (!"admin".equals(loginBody.getUsername()) || !"admin123".equals(loginBody.getPassword())) {
            return AjaxResult.error("账号或密码错误，演示账号为 admin/admin123");
        }
        return AjaxResult.success("登录成功", null).token(demoToken);
    }

    @PostMapping("/logout")
    public AjaxResult logout() {
        return AjaxResult.success();
    }

    @GetMapping("/captchaImage")
    public AjaxResult captchaImage() {
        AjaxResult result = AjaxResult.success();
        result.put("captchaEnabled", false);
        result.put("uuid", "");
        result.put("img", "");
        return result;
    }
}
