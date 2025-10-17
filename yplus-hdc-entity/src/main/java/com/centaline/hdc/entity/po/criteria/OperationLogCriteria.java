package com.centaline.hdc.entity.po.criteria;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Data
public class OperationLogCriteria extends BaseCriteria implements Serializable {
    /**
     * 城市id
     */
    public Integer cityId;
    /**
     * 操作模块id
     */
    public Integer moduleType;

    /**
     * 操作项id
     */
    public Integer operationItem;

    /**
     * 操作类型
     */
    public Integer operationType;
    /**
     * 开始时间
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date startTime;
    /**
     * 结束时间
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date endTime;
    /**
     * 关键字
     */
    public String keyWordMatch;
    /**
     * 关键字
     */
    public String orderBySQL = orderBySQL();


    @Override
    public String orderBySQL() {
        return "OperationID DESC";
    }
}
