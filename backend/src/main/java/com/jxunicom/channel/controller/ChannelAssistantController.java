package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.AjaxResult;
import com.jxunicom.channel.common.TableDataInfo;
import com.jxunicom.channel.domain.AssistantAskRequest;
import com.jxunicom.channel.domain.AssistantKnowledge;
import com.jxunicom.channel.service.DemoDataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/channel/assistant")
public class ChannelAssistantController {
    private final DemoDataService demoDataService;

    public ChannelAssistantController(DemoDataService demoDataService) {
        this.demoDataService = demoDataService;
    }

    @GetMapping("/knowledge/list")
    public TableDataInfo listKnowledge() {
        return TableDataInfo.of(demoDataService.listAssistantKnowledge());
    }

    @PostMapping("/knowledge")
    public AjaxResult addKnowledge(@RequestBody AssistantKnowledge knowledge) {
        return AjaxResult.success(demoDataService.saveAssistantKnowledge(knowledge));
    }

    @PutMapping("/knowledge")
    public AjaxResult updateKnowledge(@RequestBody AssistantKnowledge knowledge) {
        return AjaxResult.success(demoDataService.saveAssistantKnowledge(knowledge));
    }

    @PostMapping("/ask")
    public AjaxResult ask(@RequestBody AssistantAskRequest request) {
        return AjaxResult.success(demoDataService.askAssistant(request.getQuestion()));
    }
}
