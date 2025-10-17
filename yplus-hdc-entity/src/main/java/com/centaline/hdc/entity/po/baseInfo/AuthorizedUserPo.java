package com.centaline.hdc.entity.po.baseInfo;

import lombok.Data;

import java.io.Serializable;

/**
 * 登录员工信息
 * */
@Data
public class AuthorizedUserPo implements Serializable {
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
    private String employeeNo;
    private String employeeName;
    private String roleName;
    private String departmentName;
    private String departmentNo;
    private Integer businessType;


    /**
     * 密码
     */
    public String passWord;

    public AuthorizedUserPo(String userName, String userNo) {
        this.userNo = userNo;
        this.userName = userName;
    }

    public AuthorizedUserPo() {
    }
}
