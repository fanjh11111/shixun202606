package com.jxunicom.channel.domain;

public class CommissionDetail {
    private Long id;
    private String recordNo;
    private String receiver;
    private String commissionType;
    private String baseAmount;
    private String rate;
    private String amount;
    private String settleStatus;

    public CommissionDetail() {
    }

    public CommissionDetail(Long id, String recordNo, String receiver, String commissionType, String baseAmount, String rate, String amount, String settleStatus) {
        this.id = id;
        this.recordNo = recordNo;
        this.receiver = receiver;
        this.commissionType = commissionType;
        this.baseAmount = baseAmount;
        this.rate = rate;
        this.amount = amount;
        this.settleStatus = settleStatus;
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

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getCommissionType() {
        return commissionType;
    }

    public void setCommissionType(String commissionType) {
        this.commissionType = commissionType;
    }

    public String getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(String baseAmount) {
        this.baseAmount = baseAmount;
    }

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getSettleStatus() {
        return settleStatus;
    }

    public void setSettleStatus(String settleStatus) {
        this.settleStatus = settleStatus;
    }
}
