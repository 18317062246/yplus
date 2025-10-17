package com.centaline.hdc.service.utils;


import com.alibaba.fastjson.JSONObject;
import com.centaline.hdc.entity.dto.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;


@Slf4j
@Component
public class RestTemplateUtils {

    @Autowired
    private RestTemplate restTemplate;

    /**
     * 发送post请求
     *
     * @param url 请求URL地址
     */
    public <T, K> T post(String url, K data, Class<T> classType) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.add("Accept", "application/json");
            headers.add("Accpet-Encoding", "gzip");
            headers.add("Content-Encoding", "UTF-8");
            headers.add("Content-Type", "application/json; charset=UTF-8");
            HttpEntity formEntity = new HttpEntity(JSONObject.toJSON(data), headers);
            ResponseEntity<T> resp = restTemplate.postForEntity(url, formEntity, classType);
            return resp.getBody();

        } catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
    }
    /**
     * 发送post请求
     *
     * @param url 请求URL地址
     */
    public <T, K> T postForm(String url, K data, Class<T> classType, HashMap<String,String> headPrams) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.add("Accpet-Encoding", "gzip");
            headers.add("Content-Encoding", "UTF-8");
            headers.add("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
            if (!CollectionUtils.isEmpty(headPrams)) {
                Iterator iter = headPrams.entrySet().iterator();

                while (iter.hasNext()) {
                    Map.Entry entry = (Map.Entry) iter.next();
                    headers.add(entry.getKey().toString(), entry.getValue().toString());
                }
            }
            HttpEntity formEntity = null;

            if (data != null) {
                formEntity = new HttpEntity(JSONObject.toJSON(data), headers);
            } else {
                formEntity = new HttpEntity(headers);
            }
            ResponseEntity<T> resp = restTemplate.postForEntity(url, formEntity, classType);
            return resp.getBody();
        } catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
    }

    public <T> T postReturnStringEntity(String url, String data, Class<T> classType) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.add("Accept", "application/json");
            headers.add("Accpet-Encoding", "gzip");
            headers.add("Content-Encoding", "UTF-8");
            headers.add("Content-Type", "application/json; charset=UTF-8");
            HttpEntity formEntity = new HttpEntity(data, headers);
            ResponseEntity<T> resp = restTemplate.postForEntity(url, formEntity, classType);
            return resp.getBody();
        } catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
    }

    public String postReturnString(String url, String data) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.add("Accept", "application/json");
            headers.add("Accpet-Encoding", "gzip");
            headers.add("Content-Encoding", "UTF-8");
            headers.add("Content-Type", "application/json; charset=UTF-8");
            HttpEntity formEntity = new HttpEntity(data, headers);
            String resp = restTemplate.postForObject(url, formEntity, String.class);
            return resp;

        } catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
    }

    /**
     * get根据url获取对象
     */
    public <T> T get(String url, Class<T> classType) {
        try {
            ResponseEntity<T> resp = restTemplate.getForEntity(url, classType);
            return resp.getBody();
        } catch (Exception ex) {
            log.error("请求url：" + url + "异常:" + ex.getMessage());
            throw new RuntimeException(ResultCode.Fail.getCode().toString());
        }
    }
}