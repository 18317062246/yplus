package com.centaline.hdc.apidubbo.dto;

import com.esotericsoftware.kryo.DefaultSerializer;
import com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;

import java.io.Serializable;

@DefaultSerializer(CompatibleFieldSerializer.class)
public enum HdcResultCode  implements Serializable {

    /**
     * 全局异常
     **/
    GlobalException(-2, "全局异常"),
    /**
     * 通用错误状态码
     **/
    Fail(-1, "服务异常"),

    /**
     * 通用成功状态码
     **/
    Success(0, null),


    /**
     * 未授权
     **/
    Unauthorized(100, "token身份验证失败"),
    APlusUnauthorized(104, "未配置权限"),
    /**
     * 未授权
     **/
    TokenIsNull(101, "token不能为空"),
    /**
     * 未授权
     **/
    CityIsNull(102, "cityid不能为空"),
    //服务异常
    SERVICE_ERROR(110, "服务异常"),
    //数据库处理异常
    SERVICE_DB_ERROR(111, "数据库异常"),

    /**
     * 用户不存在
     **/
    ParameterVerificationFailed(103, "参数校验失败");


    private Integer code;
    private String message;

    private HdcResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 根据code获取去value
     *
     * @param code
     * @return
     */
    public static HdcResultCode getMsgByCode(Integer code) {
        for (HdcResultCode resultCode : HdcResultCode.values()) {
            if (resultCode.getCode().equals(code)) {
                return resultCode;
            }
        }
        return null;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
