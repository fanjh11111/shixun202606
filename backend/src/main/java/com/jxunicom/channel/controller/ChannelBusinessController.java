package com.jxunicom.channel.controller;

import com.jxunicom.channel.common.AjaxResult;
import com.jxunicom.channel.common.TableDataInfo;
import com.jxunicom.channel.domain.BusinessAuditRequest;
import com.jxunicom.channel.domain.BusinessRecord;
import com.jxunicom.channel.domain.BusinessType;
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
@RequestMapping("/channel/business")
public class ChannelBusinessController {
    private final DemoDataService demoDataService;

    public ChannelBusinessController(DemoDataService demoDataService) {
        this.demoDataService = demoDataService;
    }

    @GetMapping("/record/list")
    public TableDataInfo listRecords() {
        return TableDataInfo.of(demoDataService.listBusinessRecords());
    }

    @GetMapping("/record/{id}")
    public AjaxResult getRecord(@PathVariable Long id) {
        return AjaxResult.success(demoDataService.getBusinessRecord(id));
    }

    @PostMapping("/record")
    public AjaxResult addRecord(@RequestBody BusinessRecord record) {
        return AjaxResult.success(demoDataService.addBusinessRecord(record));
    }

    @PutMapping("/record")
    public AjaxResult updateRecord(@RequestBody BusinessRecord record) {
        return AjaxResult.success(demoDataService.updateBusinessRecord(record));
    }

    @PutMapping("/record/void/{id}")
    public AjaxResult voidRecord(@PathVariable Long id) {
        return AjaxResult.success(demoDataService.voidBusinessRecord(id));
    }

    @GetMapping("/audit/list")
    public TableDataInfo listAudit() {
        return TableDataInfo.of(demoDataService.listBusinessRecords());
    }

    @PostMapping("/audit")
    public AjaxResult audit(@RequestBody BusinessAuditRequest request) {
        String status = "reject".equals(request.getAction()) ? "已驳回" : "已通过";
        if (request.getAuditStatus() != null && request.getAuditStatus().trim().length() > 0) {
            status = request.getAuditStatus();
        }
        return AjaxResult.success(demoDataService.auditBusiness(request.getRecordId(), status));
    }

    @PostMapping("/audit/{id}/approve")
    public AjaxResult approve(@PathVariable Long id) {
        return AjaxResult.success(demoDataService.auditBusiness(id, "已通过"));
    }

    @PostMapping("/audit/{id}/reject")
    public AjaxResult reject(@PathVariable Long id) {
        return AjaxResult.success(demoDataService.auditBusiness(id, "已驳回"));
    }

    @GetMapping("/type/list")
    public TableDataInfo listTypes() {
        return TableDataInfo.of(demoDataService.listBusinessTypes());
    }

    @PostMapping("/type")
    public AjaxResult addType(@RequestBody BusinessType businessType) {
        return AjaxResult.success(demoDataService.saveBusinessType(businessType));
    }

    @PutMapping("/type")
    public AjaxResult updateType(@RequestBody BusinessType businessType) {
        return AjaxResult.success(demoDataService.saveBusinessType(businessType));
    }

    @DeleteMapping("/type/{id}")
    public AjaxResult deleteType(@PathVariable Long id) {
        demoDataService.removeBusinessType(id);
        return AjaxResult.success();
    }
}
