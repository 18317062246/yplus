package com.centaline.hdc.entity.po.criteria;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;
import java.util.List;

/**
*学校搜素
**/
@Data
public class SchoolCriteria extends BaseCriteria implements Serializable {

    /**
     * 学校名字匹配
     **/
    public String schoolNameMatch;

    /**
     * 行政区名
     **/
    public String districtNameMatch;

    /**
     * 行政区Id
     **/
    public Integer districtId;

    /**
     * 板块Id
     **/
    public Integer gscopeId;

    /**
     * 学校等级
     **/
    public Integer schoolGrade;

    /**
     * 学校类型
     **/
    public List<Integer> schoolType;

    /**
     * 学校特色
     **/
    public String schoolFeature;
    public String orderByStr;

    /**
     * 学校排序方式
     **/
    public String orderBySQL = orderBySQL();

    @Override
    public String orderBySQL() {
        if(StringUtils.isEmpty(orderByStr)){
            return "UpdateTime Desc ";
        }
        switch (orderByStr) {
            case "UpdateTimeDesc":
                return "UpdateTime Desc ";
            case "UpdateTimeAsc":
                return "UpdateTime Asc ";
            case "SchoolGradeDesc":
                return "SchoolGrade Desc ";
            case "SchoolGradeAsc":
                return "SchoolGrade Asc  ";
        }
        return "UpdateTime Desc ";
    }
}