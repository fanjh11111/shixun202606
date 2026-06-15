package com.jxunicom.channel.domain;

public class ChannelMember {
    private Long id;
    private String name;
    private String role;
    private String campusName;
    private String parentName;
    private String phone;
    private String status;

    public ChannelMember() {
    }

    public ChannelMember(Long id, String name, String role, String campusName, String parentName, String phone, String status) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.campusName = campusName;
        this.parentName = parentName;
        this.phone = phone;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getCampusName() {
        return campusName;
    }

    public void setCampusName(String campusName) {
        this.campusName = campusName;
    }

    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
