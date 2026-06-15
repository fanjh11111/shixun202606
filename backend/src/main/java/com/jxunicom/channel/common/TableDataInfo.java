package com.jxunicom.channel.common;

import java.util.List;

public class TableDataInfo {
    private int code;
    private String msg;
    private long total;
    private List<?> rows;

    public TableDataInfo() {
    }

    public TableDataInfo(List<?> rows, long total) {
        this.code = AjaxResult.SUCCESS;
        this.msg = "查询成功";
        this.rows = rows;
        this.total = total;
    }

    public static TableDataInfo of(List<?> rows) {
        return new TableDataInfo(rows, rows == null ? 0 : rows.size());
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public List<?> getRows() {
        return rows;
    }

    public void setRows(List<?> rows) {
        this.rows = rows;
    }
}
