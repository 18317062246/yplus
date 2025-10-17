package com.centaline.hdc.web.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
@Configuration
public class WebPageConfig {

    @Value("${hdc.keyBoxState}")
    public Boolean keyBoxState;

    @Value("${hdc.max.property.details}")
    public String MAX_PROPERTY_DETAILS_URL;
}
