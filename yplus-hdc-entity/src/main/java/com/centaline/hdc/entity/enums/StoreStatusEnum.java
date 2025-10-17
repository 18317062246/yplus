package com.centaline.hdc.entity.enums;

import java.io.Serializable;

/**
 * 门店状态
 * */
public enum StoreStatusEnum implements Serializable {
    /**
     * 营运
     * */
    Service,
    /**
     * 休眠
     * */
    Freeze,
    /**
     * 撤铺
     * */
    Cancel
}
