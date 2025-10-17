package com.centaline.hdc.entity.enums;


import java.io.Serializable;

public  enum FunctionModuleEnum implements Serializable {
    /**
     * 楼盘管理
     */
    EstateManager("EstateManager", "楼盘管理", 10),
    /**
     * 字典参数
     */
    DictionaryParam("DictionaryParam", "字典参数", 20),
    /**
     * 楼盘框架
     */
    EstateFrame("EstateFrame", "楼盘框架", 30),
    /**
     * 回收站
     */
    RecycleBin("RecycleBin", "回收站", 40),
    /**
     * 学校管理
     */
    SchoolManager("SchoolManager", "学校管理", 50),

    BigEstateManager("BigEstateManager", "学校管理", 60),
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

    private FunctionModuleEnum(String key, String message, Integer value) {
        this.value = value;
        this.message = message;
        this.key = key;
    }

    /**
     * 根据code获取去value
     *
     * @return
     */
    public static FunctionModuleEnum getMessageByValue(Integer value) {
        for (FunctionModuleEnum resultCode : FunctionModuleEnum.values()) {
            if (resultCode.getValue().equals(value)) {
                return resultCode;
            }
        }
        return null;
    }
}