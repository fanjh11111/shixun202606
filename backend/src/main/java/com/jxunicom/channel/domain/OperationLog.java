package com.jxunicom.channel.domain;

public class OperationLog {
    private Long id;
    private String moduleName;
    private String operationType;
    private String operator;
    private String operationTime;
    private String content;

    public OperationLog() {
    }

    public OperationLog(Long id, String moduleName, String operationType, String operator, String operationTime, String content) {
        this.id = id;
        this.moduleName = moduleName;
        this.operationType = operationType;
        this.operator = operator;
        this.operationTime = operationTime;
        this.content = content;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public String getOperationType() {
        return operationType;
    }

    public void setOperationType(String operationType) {
        this.operationType = operationType;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getOperationTime() {
        return operationTime;
    }

    public void setOperationTime(String operationTime) {
        this.operationTime = operationTime;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
