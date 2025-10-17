package com.centaline.hdc.service;


import com.ctrip.framework.apollo.spring.annotation.EnableApolloConfig;
import com.centaline.hdc.service.handler.MyFilter;
import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;
import com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceAutoConfigure;

import java.io.File;

@MapperScan("com.centaline.hdc.service.mapper")
@SpringBootApplication(
		scanBasePackages = {"com.centaline.hdc.*"},
		exclude = {DruidDataSourceAutoConfigure.class})
@EnableCaching //开启缓存 用于缓存字典数据
@EnableApolloConfig
@EnableDubbo
public class ServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(ServiceApplication.class, args);
	}

	@Bean
	RestTemplate restTemplate() {
		SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
		requestFactory.setConnectTimeout(10000);
		requestFactory.setReadTimeout(10000 * 50);
		RestTemplate restTemplate = new RestTemplate(requestFactory);
		return restTemplate;
	}
	@Bean
	public FilterRegistrationBean<MyFilter> Filters() {
		FilterRegistrationBean<MyFilter> registrationBean = new FilterRegistrationBean<MyFilter>();
		registrationBean.setFilter(new MyFilter());
		registrationBean.addUrlPatterns("/*");
		registrationBean.setName("MyFilter");
		return registrationBean;
	}
}
