package com.jxunicom.channel.domain;

public class RelationAdjustRequest {
    private Long memberUserId;
    private Long beforeParentUserId;
    private Long afterParentUserId;
    private String reason;

    public Long getMemberUserId() {
        return memberUserId;
    }

    public void setMemberUserId(Long memberUserId) {
        this.memberUserId = memberUserId;
    }

    public Long getBeforeParentUserId() {
        return beforeParentUserId;
    }

    public void setBeforeParentUserId(Long beforeParentUserId) {
        this.beforeParentUserId = beforeParentUserId;
    }

    public Long getAfterParentUserId() {
        return afterParentUserId;
    }

    public void setAfterParentUserId(Long afterParentUserId) {
        this.afterParentUserId = afterParentUserId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
