package com.centaline.hdc.entity.po.enumItem;

import lombok.Data;

import java.io.Serializable;
import java.util.UUID;

/**
 *参数项对应id
 **/
@Data
public class ORMEnumItemIDPo implements Serializable {
    public Integer itemID;

    public String aPlusItemID;
}
