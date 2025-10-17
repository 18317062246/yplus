package com.centaline.hdc.web.utils;

import com.alibaba.fastjson.JSONObject;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.web.config.AppConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;

@Slf4j
@Component
public class RestTemplateUtils {

    @Resource
    private AppConfig appConfig;
    @Autowired
    private RestTemplate restTemplate;

//    /**
//     * 发送post请求
//     *
//     * @param url 请求URL地址
//     */
//    public <T, K> T post(String url, K data, Class<T> classType) {
//        try {
//            //url = appConfig.getServerUrl() + url;
//            HttpHeaders headers = new HttpHeaders();
//            HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
//            Cookie[] cookies = request.getCookies();
//            String token = null;
//            String atoken = request.getHeader(ConstantUtils.A_TOKEN);
//            if (cookies != null) {
//                for (Cookie cookie : cookies) {
//                    if (cookie.getName().equals(ConstantUtils.WEB_TOKEN)) {
//                        token = cookie.getValue();
//                    }
//                    if(StringUtils.isEmpty(atoken)) {
//                        if (cookie.getName().equals(ConstantUtils.A_TOKEN)) {
//                            atoken = cookie.getValue();
//                        }
//                    }
//                }
//            }
//            headers.add("Accept", "application/json");
//            headers.add("Accpet-Encoding", "gzip");
//            headers.add("Content-Encoding", "UTF-8");
//            headers.add("Content-Type", "application/json; charset=UTF-8");
//            if(!StringUtils.isEmpty(atoken)) {
//                headers.add(ConstantUtils.A_TOKEN, atoken);
//            }
//            if(!StringUtils.isEmpty(token)) {
//                headers.add(ConstantUtils.WEB_TOKEN, token);
//            }
//            headers.add(ConstantUtils.CITYID, String.valueOf(appConfig.getCityInfoId()));
//            HttpEntity formEntity = new HttpEntity(JSONObject.toJSON(data), headers);
//            log.info(url);
//            if(data!=null){
//                log.info(JSONObject.toJSON(data).toString());
//            }
//            ResponseEntity<T> resp = restTemplate.postForEntity(url, formEntity, classType);
//            if(resp.getBody() != null){
//                log.info(JSONObject.toJSON(resp.getBody()).toString());
//            }
//            return resp.getBody();
//
//        } catch (Exception ex) {
//            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
//            throw new RuntimeException(ResultCode.Fail.getCode().toString());
//        }
//    }
//

    public <T, K> T post58(String url, K data, Class<T> classType) {
        try {
            url=appConfig.getAnjkServerUrl()+url;
            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Type", "application/x-www-form-urlencoded");
            HttpEntity formEntity = new HttpEntity(JSONObject.toJSON(data), headers);
            log.info(url);
            if(data!=null){
                log.info(JSONObject.toJSON(data).toString());
            }
            ResponseEntity<T> resp = restTemplate.postForEntity(url, formEntity, classType);
            if(resp.getBody() != null){
                log.info(JSONObject.toJSON(resp.getBody()).toString());
            }
            return resp.getBody();

        }
        catch (HttpClientErrorException ex){
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            throw new RuntimeException(ex.getMessage());
        }
        catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            throw new RuntimeException(ResultCode.Fail.getCode().toString());
        }
    }
//
//    public <T> T postFormData(String url, MultipartFile mulFile, Class<T> classType) {
//        try {
//            HttpHeaders headers = new HttpHeaders();
//            HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
//            Cookie[] cookies = request.getCookies();
//            String token = null;
//            String atoken = request.getHeader(ConstantUtils.A_TOKEN);
//            if (cookies != null) {
//                for (Cookie cookie : cookies) {
//                    if (cookie.getName().equals(ConstantUtils.WEB_TOKEN)) {
//                        token = cookie.getValue();
//                    }
//                    if(StringUtils.isEmpty(atoken)) {
//                        if (cookie.getName().equals(ConstantUtils.A_TOKEN)) {
//                            atoken = cookie.getValue();
//                        }
//                    }
//                }
//            }
//            File file = new File(mulFile.getOriginalFilename());
//            FileUtils.copyInputStreamToFile(mulFile.getInputStream(), file);
//            FileSystemResource resource = new FileSystemResource(file.getPath());
//            headers.setContentType(MediaType.MULTIPART_FORM_DATA);
//            if(!StringUtils.isEmpty(atoken)) {
//                headers.add(ConstantUtils.A_TOKEN, atoken);
//            }
//            if(!StringUtils.isEmpty(token)) {
//                headers.add(ConstantUtils.WEB_TOKEN, token);
//            }
//            headers.add(ConstantUtils.CITYID, String.valueOf(appConfig.getCityInfoId()));
//            MultiValueMap<String, Object> form = new LinkedMultiValueMap<>();
//            form.add("file", resource);
//            HttpEntity<MultiValueMap<String, Object>> param = new HttpEntity<>(form, headers);
//            ResponseEntity<T> resp = restTemplate.postForEntity(url, param, classType);
//            DataResult body = (DataResult) resp.getBody();
//            LinkedHashMap result = (LinkedHashMap) body.getResult();
//            FileResponse fileResp = new FileResponse();
//            fileResp.setFileUrl(result.get("fileUrl").toString());
//            body.setResult(fileResp);
//            return resp.getBody();
//        } catch (Exception ex) {
//            throw new RuntimeException(ResultCode.Fail.getCode().toString());
//        }
//    }

//    /**
//     * get根据url获取对象
//     */
//    public <T> T get(String url, Class<T> classType) {
//        try {
//           // url = appConfig.getServerUrl() + url;
//            ResponseEntity<T> resp = restTemplate.getForEntity(url, classType);
//            return resp.getBody();
//        } catch (Exception ex) {
//            log.error("请求url：" + url + "异常:" + ex.getMessage());
//            throw new RuntimeException(ResultCode.Fail.getCode().toString());
//        }
//    }

    public String uploadFile(String url, MultipartFile mulFile) throws IOException {
        File file = new File(mulFile.getOriginalFilename());
        FileUtils.copyInputStreamToFile(mulFile.getInputStream(), file);
        FileSystemResource resource = new FileSystemResource(file.getPath());
        MultiValueMap<String, Object> form = new LinkedMultiValueMap<>();
        form.add("file", resource); //这里file是取决于 接收端取文件的字段定义是什么。

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        HttpEntity<MultiValueMap<String, Object>> files = new HttpEntity<>(form, headers);

        String filePath = null;
        try {
            filePath = restTemplate.postForObject(url, files, String.class); //这里根据实际返回的结果来设置返回类型。
        } catch (Exception e) {
            throw e;
        }
        if (file.exists()) {
            boolean deleteFlag = file.delete();
            if(!deleteFlag){
                log.info("文件删除失败！！！{}",file.getName());
            }
        }
        return filePath;
    }
}
