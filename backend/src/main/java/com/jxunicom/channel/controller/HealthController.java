package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.AjaxResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/channel/health")
    public AjaxResult health() {
        return AjaxResult.success("后端服务运行正常");
    }
}
