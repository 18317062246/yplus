package com.centaline.hdc.entity.enums;

import java.io.Serializable;

public enum OpertionTypeEnum implements Serializable {
    /**
     * 新增
     */
    Add("Add", "新增", 10),

    /**
     * 变更
     */
    Change("Change", "变更", 20),
    /**
     * 删除
     */
    Delete("Delete", "删除", 30),
    /**
     * 转移
     */
    Transfer("Transfer", "转移", 40),

    /**
     * 合并
     */
    Merge("Merge", "合并", 50),

    /**
     * 锁定
     */
    Lock("Lock", "锁定", 60),

    /**
     * 解锁
     */
    Unlock("Unlock", "解锁", 70),

    /**
     * 设置
     */
    Set("Set", "设置", 80),

    /**
     * 导入
     */
    Import("Import", "导入", 90),
    /**
     * 导出
     */
    Export("Export", "导出", 100),
    /**
     * 恢复
     */
    Recovery("Recovery", "恢复", 110),
    /**
     * 编辑
     */
    Edit("Edit", "编辑", 140),
    View("View", "查看", 150),
    ;

    private Integer value;
    private String message;

    private String key;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    private OpertionTypeEnum(String key, String message, Integer value) {
        this.value = value;
        this.message = message;
        this.key = key;
    }

    /**
     * 根据code获取去value
     *
     * @return
     */
    public static OpertionTypeEnum getMessageByValue(Integer value) {
        for (OpertionTypeEnum resultCode : OpertionTypeEnum.values()) {
            if (resultCode.getValue().equals(value)) {
                return resultCode;
            }
        }
        return null;
    }
}