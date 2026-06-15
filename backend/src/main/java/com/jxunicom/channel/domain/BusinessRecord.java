package com.jxunicom.channel.domain;

public class BusinessRecord {
    private Long id;
    private String recordNo;
    private String customerName;
    private String businessType;
    private String developer;
    private String submitTime;
    private String auditStatus;
    private String auditor;
    private String auditTime;

    public BusinessRecord() {
    }

    public BusinessRecord(Long id, String recordNo, String customerName, String businessType, String developer, String submitTime, String auditStatus) {
        this.id = id;
        this.recordNo = recordNo;
        this.customerName = customerName;
        this.businessType = businessType;
        this.developer = developer;
        this.submitTime = submitTime;
        this.auditStatus = auditStatus;
        this.auditor = "刘经理";
        this.auditTime = "-";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRecordNo() {
        return recordNo;
    }

    public void setRecordNo(String recordNo) {
        this.recordNo = recordNo;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public String getSubmitTime() {
        return submitTime;
    }

    public void setSubmitTime(String submitTime) {
        this.submitTime = submitTime;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getAuditor() {
        return auditor;
    }

    public void setAuditor(String auditor) {
        this.auditor = auditor;
    }

    public String getAuditTime() {
        return auditTime;
    }

    public void setAuditTime(String auditTime) {
        this.auditTime = auditTime;
    }
}
