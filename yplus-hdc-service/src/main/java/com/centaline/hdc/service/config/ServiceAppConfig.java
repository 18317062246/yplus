package com.centaline.hdc.service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceAppConfig {
    @Value("${hdc.server.city.id}")
    public Integer cityId;
    @Value("${hdc.server.city.shortename}")
    public String cityShortEname;
    @Value("${hdc.server.verifypermission}")
    public Boolean verifyPermission;


//    /**
//     * A+接口
//     */
//    @Value("${hdc.server.api.aPlusApi}")
//    public String URL_APlusApi;

    /**
     * A+ 地址
     */
    @Value("${aplus.domain}")
    public String aplusDomain;
    @Value("${hdc.server.enumitem.propertyusage}")
    public Integer propertyUsageEnumId;
    @Value("${hdc.server.enumitem.businesstype}")
    public Integer businessTypeEnumId;
}