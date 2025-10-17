package com.centaline.hdc.entity.dto.response.aplus;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author xingyk@centaline.com.cn
 * @description: 用户登录后返回的菜单结果类
 * @date 2021/12/30 16:29
 */
@Data
public class NavigationResponse implements Serializable {

    public NavigationResponse() {
        menus = new ArrayList<>();
    }

    @JsonIgnore
    private Integer permissionCategory;

    @JsonIgnore
    private String permissionCode;

    @ApiModelProperty("域名")
    private String domainName;

    @ApiModelProperty(value = "导航名称")
    private String navigationName;

    @ApiModelProperty(value = "导航url")
    private String navigationUrl;

    @ApiModelProperty(value = "菜单默认图标url")
    private String iconDefaultUrl;

    @ApiModelProperty(value = "菜单点击后图标url")
    private String iconClickUrl;

    @ApiModelProperty(value = "二级子菜单")
    private List<MenuResponse> menus;
}
