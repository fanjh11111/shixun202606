package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.AjaxResult;
import com.jxunicom.channel.common.TableDataInfo;
import com.jxunicom.channel.domain.CommissionRule;
import com.jxunicom.channel.service.DemoDataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/channel/commission")
public class ChannelCommissionController {
    private final DemoDataService demoDataService;

    public ChannelCommissionController(DemoDataService demoDataService) {
        this.demoDataService = demoDataService;
    }

    @GetMapping("/rule/list")
    public TableDataInfo listRules() {
        return TableDataInfo.of(demoDataService.listCommissionRules());
    }

    @PostMapping("/rule")
    public AjaxResult addRule(@RequestBody CommissionRule rule) {
        return AjaxResult.success(demoDataService.saveCommissionRule(rule));
    }

    @PutMapping("/rule")
    public AjaxResult updateRule(@RequestBody CommissionRule rule) {
        return AjaxResult.success(demoDataService.saveCommissionRule(rule));
    }

    @GetMapping("/detail/list")
    public TableDataInfo listDetails() {
        return TableDataInfo.of(demoDataService.listCommissionDetails());
    }

    @PostMapping("/calculate/{recordId}")
    public AjaxResult calculate(@PathVariable Long recordId) {
        return AjaxResult.success(demoDataService.calculateCommission(recordId));
    }

    @PostMapping("/export")
    public AjaxResult export() {
        return AjaxResult.success("演示环境暂不生成文件，数据库接入后可改为 Excel 导出。", demoDataService.listCommissionDetails());
    }
}
