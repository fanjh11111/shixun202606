package com.jxunicom.channel.domain;

public class BusinessType {
    private Long id;
    private String typeCode;
    private String typeName;
    private String baseAmount;
    private String status;
    private String remark;

    public BusinessType() {
    }

    public BusinessType(Long id, String typeCode, String typeName, String baseAmount, String status, String remark) {
        this.id = id;
        this.typeCode = typeCode;
        this.typeName = typeName;
        this.baseAmount = baseAmount;
        this.status = status;
        this.remark = remark;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTypeCode() {
        return typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(String baseAmount) {
        this.baseAmount = baseAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
