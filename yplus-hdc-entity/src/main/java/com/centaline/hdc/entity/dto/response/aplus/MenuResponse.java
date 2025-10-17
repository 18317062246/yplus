package com.centaline.hdc.entity.dto.response.aplus;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author xingyk@centaline.com.cn
 * @description: TODO
 * @date 2022/1/4 17:46
 */
@Data
public class MenuResponse implements Serializable {
    @ApiModelProperty(value = "菜单名称", name = "menuName")
    private String menuName;

    @ApiModelProperty(value = "菜单url", name = "menuUrl")
    private String menuUrl;
}
