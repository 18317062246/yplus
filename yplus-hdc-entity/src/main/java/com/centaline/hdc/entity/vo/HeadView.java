package com.centaline.hdc.entity.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class HeadView implements Serializable {
    /**
     * 工号
     */
    public String userNo;

    /**
     * 姓名
     */
    public String userName;


    /**
     * 用户ID
     */
    public String userKeyId;
    /**
     * 角色ID
     */
    public String roleKeyId;
    private String departmentKeyId;
    private String corporationKeyId;

    /**
     * 密码
     */
    public String passWord;
}
