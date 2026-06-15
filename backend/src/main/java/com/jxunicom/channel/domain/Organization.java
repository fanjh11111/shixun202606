package com.jxunicom.channel.domain;

public class Organization {
    private Long id;
    private String name;
    private String level;
    private Long parentId;
    private String manager;
    private String phone;
    private String status;

    public Organization() {
    }

    public Organization(Long id, String name, String level, Long parentId, String manager, String phone, String status) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.parentId = parentId;
        this.manager = manager;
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

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public String getManager() {
        return manager;
    }

    public void setManager(String manager) {
        this.manager = manager;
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
