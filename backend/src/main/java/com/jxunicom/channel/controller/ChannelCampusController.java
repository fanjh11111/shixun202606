package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.AjaxResult;
import com.jxunicom.channel.common.TableDataInfo;
import com.jxunicom.channel.domain.Campus;
import com.jxunicom.channel.service.DemoDataService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/channel/campus")
public class ChannelCampusController {
    private final DemoDataService demoDataService;

    public ChannelCampusController(DemoDataService demoDataService) {
        this.demoDataService = demoDataService;
    }

    @GetMapping("/list")
    public TableDataInfo list() {
        return TableDataInfo.of(demoDataService.listCampuses());
    }

    @GetMapping("/{id}")
    public AjaxResult get(@PathVariable Long id) {
        return AjaxResult.success(demoDataService.getCampus(id));
    }

    @PostMapping
    public AjaxResult add(@RequestBody Campus campus) {
        return AjaxResult.success(demoDataService.saveCampus(campus));
    }

    @PutMapping
    public AjaxResult update(@RequestBody Campus campus) {
        return AjaxResult.success(demoDataService.saveCampus(campus));
    }

    @DeleteMapping("/{id}")
    public AjaxResult delete(@PathVariable Long id) {
        demoDataService.removeCampus(id);
        return AjaxResult.success();
    }
}
