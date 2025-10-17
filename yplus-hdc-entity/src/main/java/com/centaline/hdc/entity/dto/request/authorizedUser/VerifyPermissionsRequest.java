package com.centaline.hdc.entity.dto.request.authorizedUser;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 验证是否拥有权限
 * 权限代码参见 https://docs.qq.com/sheet/DV1dBSm15Wm1Ubk1H?tab=pp1nhw
 * */
@Data
public class VerifyPermissionsRequest  implements Serializable {
    /*
    * 一个界面会存在多个操作
    * */
    public List<String> codes;
}
