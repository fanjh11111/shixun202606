package com.jxunicom.channel.domain;

public class Campus {
    private Long id;
    private String campusName;
    private Long cityId;
    private String cityName;
    private Long managerUserId;
    private String managerName;
    private String address;
    private String status;

    public Campus() {
    }

    public Campus(Long id, String campusName, Long cityId, String cityName, Long managerUserId, String managerName, String address, String status) {
        this.id = id;
        this.campusName = campusName;
        this.cityId = cityId;
        this.cityName = cityName;
        this.managerUserId = managerUserId;
        this.managerName = managerName;
        this.address = address;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCampusName() {
        return campusName;
    }

    public void setCampusName(String campusName) {
        this.campusName = campusName;
    }

    public Long getCityId() {
        return cityId;
    }

    public void setCityId(Long cityId) {
        this.cityId = cityId;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public Long getManagerUserId() {
        return managerUserId;
    }

    public void setManagerUserId(Long managerUserId) {
        this.managerUserId = managerUserId;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
