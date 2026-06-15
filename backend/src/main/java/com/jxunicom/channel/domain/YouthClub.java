package com.jxunicom.channel.domain;

public class YouthClub {
    private Long id;
    private String clubName;
    private Long campusId;
    private String campusName;
    private String presidentName;
    private Integer memberCount;
    private String status;

    public YouthClub() {
    }

    public YouthClub(Long id, String clubName, Long campusId, String campusName, String presidentName, Integer memberCount, String status) {
        this.id = id;
        this.clubName = clubName;
        this.campusId = campusId;
        this.campusName = campusName;
        this.presidentName = presidentName;
        this.memberCount = memberCount;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public Long getCampusId() {
        return campusId;
    }

    public void setCampusId(Long campusId) {
        this.campusId = campusId;
    }

    public String getCampusName() {
        return campusName;
    }

    public void setCampusName(String campusName) {
        this.campusName = campusName;
    }

    public String getPresidentName() {
        return presidentName;
    }

    public void setPresidentName(String presidentName) {
        this.presidentName = presidentName;
    }

    public Integer getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(Integer memberCount) {
        this.memberCount = memberCount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
