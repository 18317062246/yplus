package com.centaline.hdc.sqlserver.enums;

/**
 * 数据库日志强制类型。
 *
 * @author xupp 2021-07-14
 */
public enum PrintSqlForceType {

    /**
     * 默认，加注解时打印，不加注解时不打印。
     */
    DEFAULT("default"),

    /**
     * 强制开启。
     */
    ON("on"),

    /**
     * 强制关闭。
     */
    OFF("off");

    private String text;

    PrintSqlForceType(final String text) {
        this.text = text;
    }

    public static PrintSqlForceType fromString(String text) {
        for (PrintSqlForceType at : PrintSqlForceType.values()) {
            if (at.text.equalsIgnoreCase(text)) {
                return at;
            }
        }
        return null;
    }

}
