package com.centaline.hdc.entity.po.aplus;

import lombok.Data;

import java.io.Serializable;

/**
 * A+头部导航栏
 * */
@Data
public class NavigationBarsPo implements Serializable {

    /**
     * 主导编码
     */
    public String functionCategoryCode;
    /**
     * 主导名称
     */
    public String functionCategoryName;
    /**
     * 跳转url
     */
    public String url;
}
