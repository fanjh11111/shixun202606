package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.TableDataInfo;
import com.jxunicom.channel.service.DemoDataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/channel/log")
public class ChannelLogController {
    private final DemoDataService demoDataService;

    public ChannelLogController(DemoDataService demoDataService) {
        this.demoDataService = demoDataService;
    }

    @GetMapping("/operation/list")
    public TableDataInfo listOperationLog() {
        return TableDataInfo.of(demoDataService.listOperationLogs());
    }
}
