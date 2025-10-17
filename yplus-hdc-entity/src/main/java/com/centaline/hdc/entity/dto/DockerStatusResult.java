package com.centaline.hdc.entity.dto;

import lombok.Data;

import java.io.Serializable;
/**
 * docker 状态返回
 * */

@Data
public class DockerStatusResult implements Serializable {
    public Integer code;
    public String message;
    public Boolean flag;
    public String systemException;
    public String data;
}
