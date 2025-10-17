package com.centaline.hdc.entity.dto.response;

import lombok.Data;

import java.io.Serializable;

/*
 * 登录员工信息
 *  */
@Data
public class AuthorizedUserResponse implements Serializable {
    /*
     * 工号
     *  */
    public String userNo;

    /*
     * 姓名
     *  */
    public String userName;
}
