package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.AjaxResult;
import com.jxunicom.channel.common.TableDataInfo;
import com.jxunicom.channel.domain.Organization;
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
@RequestMapping("/channel/organization")
public class ChannelOrganizationController {
    private final DemoDataService demoDataService;

    public ChannelOrganizationController(DemoDataService demoDataService) {
        this.demoDataService = demoDataService;
    }

    @GetMapping("/list")
    public TableDataInfo list() {
        return TableDataInfo.of(demoDataService.listOrganizations());
    }

    @GetMapping("/{id}")
    public AjaxResult get(@PathVariable Long id) {
        return AjaxResult.success(demoDataService.getOrganization(id));
    }

    @PostMapping
    public AjaxResult add(@RequestBody Organization organization) {
        return AjaxResult.success(demoDataService.saveOrganization(organization));
    }

    @PutMapping
    public AjaxResult update(@RequestBody Organization organization) {
        return AjaxResult.success(demoDataService.saveOrganization(organization));
    }

    @DeleteMapping("/{id}")
    public AjaxResult delete(@PathVariable Long id) {
        demoDataService.removeOrganization(id);
        return AjaxResult.success();
    }
}
