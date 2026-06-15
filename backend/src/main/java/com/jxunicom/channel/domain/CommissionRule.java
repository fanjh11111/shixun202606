package com.jxunicom.channel.domain;

public class CommissionRule {
    private Long id;
    private String businessType;
    private String baseAmount;
    private String leaderRate;
    private String presidentRate;
    private String effectiveRange;
    private String status;

    public CommissionRule() {
    }

    public CommissionRule(Long id, String businessType, String baseAmount, String leaderRate, String presidentRate, String effectiveRange, String status) {
        this.id = id;
        this.businessType = businessType;
        this.baseAmount = baseAmount;
        this.leaderRate = leaderRate;
        this.presidentRate = presidentRate;
        this.effectiveRange = effectiveRange;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(String baseAmount) {
        this.baseAmount = baseAmount;
    }

    public String getLeaderRate() {
        return leaderRate;
    }

    public void setLeaderRate(String leaderRate) {
        this.leaderRate = leaderRate;
    }

    public String getPresidentRate() {
        return presidentRate;
    }

    public void setPresidentRate(String presidentRate) {
        this.presidentRate = presidentRate;
    }

    public String getEffectiveRange() {
        return effectiveRange;
    }

    public void setEffectiveRange(String effectiveRange) {
        this.effectiveRange = effectiveRange;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
