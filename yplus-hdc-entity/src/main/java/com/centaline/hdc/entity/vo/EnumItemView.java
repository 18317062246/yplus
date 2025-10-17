package com.centaline.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class EnumItemView implements Serializable {


    private Integer enumItemID;

    private String enumItemName;
}
