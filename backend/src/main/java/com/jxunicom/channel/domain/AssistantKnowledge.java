package com.jxunicom.channel.domain;

public class AssistantKnowledge {
    private Long id;
    private String title;
    private String category;
    private String content;
    private String status;
    private String updateTime;

    public AssistantKnowledge() {
    }

    public AssistantKnowledge(Long id, String title, String category, String content, String status, String updateTime) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.content = content;
        this.status = status;
        this.updateTime = updateTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }
}
