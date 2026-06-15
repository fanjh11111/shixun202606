package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.AjaxResult;
import com.jxunicom.channel.common.TableDataInfo;
import com.jxunicom.channel.domain.YouthClub;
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
@RequestMapping("/channel/club")
public class ChannelClubController {
    private final DemoDataService demoDataService;

    public ChannelClubController(DemoDataService demoDataService) {
        this.demoDataService = demoDataService;
    }

    @GetMapping("/list")
    public TableDataInfo list() {
        return TableDataInfo.of(demoDataService.listClubs());
    }

    @GetMapping("/{id}")
    public AjaxResult get(@PathVariable Long id) {
        return AjaxResult.success(demoDataService.getClub(id));
    }

    @PostMapping
    public AjaxResult add(@RequestBody YouthClub club) {
        return AjaxResult.success(demoDataService.saveClub(club));
    }

    @PutMapping
    public AjaxResult update(@RequestBody YouthClub club) {
        return AjaxResult.success(demoDataService.saveClub(club));
    }

    @DeleteMapping("/{id}")
    public AjaxResult delete(@PathVariable Long id) {
        demoDataService.removeClub(id);
        return AjaxResult.success();
    }
}
