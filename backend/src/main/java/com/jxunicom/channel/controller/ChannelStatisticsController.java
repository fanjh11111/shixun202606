package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.AjaxResult;
import com.jxunicom.channel.service.DemoDataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/channel/statistics")
public class ChannelStatisticsController {
    private final DemoDataService demoDataService;

    public ChannelStatisticsController(DemoDataService demoDataService) {
        this.demoDataService = demoDataService;
    }

    @GetMapping("/overview")
    public AjaxResult overview() {
        return AjaxResult.success(demoDataService.overview());
    }

    @GetMapping("/business-trend")
    public AjaxResult businessTrend() {
        return AjaxResult.success(demoDataService.businessTrend());
    }

    @GetMapping("/campus-ranking")
    public AjaxResult campusRanking() {
        return AjaxResult.success(demoDataService.campusRanking());
    }

    @GetMapping("/commission-compare")
    public AjaxResult commissionCompare() {
        return AjaxResult.success(demoDataService.commissionCompare());
    }
}
