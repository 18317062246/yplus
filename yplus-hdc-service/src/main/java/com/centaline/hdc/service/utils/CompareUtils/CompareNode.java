package com.centaline.hdc.service.utils.CompareUtils;

/*
 * @Author huzq
 * @Description
 * @Date 10:34 2022/8/23
 * @Param 
 * @return 
 **/
public class CompareNode {

    /**
     * 字段
     */
    private String fieldKey;

    /**
     * 字段值
     */
    private Object fieldValue;

    /**
     * 字段名称
     */
    private String fieldName;
    /**
     * 字典编码
     */
    private String fileEnumName;

    /**
     * 字段类型
     */
    private String filedType;
    private String pattern;

    public String getFieldKey() {
        return fieldKey;
    }

    public void setFieldKey(String fieldKey) {
        this.fieldKey = fieldKey;
    }

    public Object getFieldValue() {
        return fieldValue;
    }

    public void setFieldValue(Object fieldValue) {
        this.fieldValue = fieldValue;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFileEnumName() {
        return fileEnumName;
    }

    public void setFileEnumName(String fileEnumName) {
        this.fileEnumName = fileEnumName;
    }

    public String getFiledType() {
        return filedType;
    }

    public void setFiledType(String filedType) {
        this.filedType = filedType;
    }

    public String getPattern() {
        return pattern;
    }

    public void setPattern(String pattern) {
        this.pattern = pattern;
    }
}