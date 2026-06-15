package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.AjaxResult;
import com.jxunicom.channel.common.TableDataInfo;
import com.jxunicom.channel.domain.ChannelMember;
import com.jxunicom.channel.domain.RelationAdjustRequest;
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
@RequestMapping("/channel/member")
public class ChannelMemberController {
    private final DemoDataService demoDataService;

    public ChannelMemberController(DemoDataService demoDataService) {
        this.demoDataService = demoDataService;
    }

    @GetMapping("/list")
    public TableDataInfo list() {
        return TableDataInfo.of(demoDataService.listMembers());
    }

    @PostMapping
    public AjaxResult add(@RequestBody ChannelMember member) {
        return AjaxResult.success(demoDataService.saveMember(member));
    }

    @GetMapping("/{id}")
    public AjaxResult get(@PathVariable Long id) {
        return AjaxResult.success(demoDataService.getMember(id));
    }

    @PutMapping
    public AjaxResult update(@RequestBody ChannelMember member) {
        return AjaxResult.success(demoDataService.saveMember(member));
    }

    @DeleteMapping("/{id}")
    public AjaxResult delete(@PathVariable Long id) {
        demoDataService.removeMember(id);
        return AjaxResult.success();
    }

    @PutMapping("/status")
    public AjaxResult status(@RequestBody ChannelMember member) {
        return AjaxResult.success(demoDataService.changeMemberStatus(member));
    }

    @PostMapping("/relation/adjust")
    public AjaxResult adjustRelation(@RequestBody RelationAdjustRequest request) {
        return AjaxResult.success(demoDataService.adjustRelation(request));
    }
}
