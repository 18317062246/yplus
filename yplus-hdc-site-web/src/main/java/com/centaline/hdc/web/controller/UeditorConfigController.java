package com.centaline.hdc.web.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.response.file.FileResponse;
import com.centaline.hdc.web.service.ImageService;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/6/13 13:33
 */
@Controller
@RequestMapping("config")
public class UeditorConfigController {

   /* @DubboReference(interfaceClass = IImageDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IImageDubboService imageDubboService;*/

    private static String REPLACE_REGEX = "/\\*(.|[\\r\\n])*?\\*/";
    @Resource
    private ImageService imageService;

    @RequestMapping("/ueconfig")
    @ResponseBody
    public void getUEConfig(HttpServletRequest request, HttpServletResponse response, MultipartFile file, String action) throws IOException {
        if ("uploadimage".equals(action)) {
            DataResult<FileResponse> resultData = imageService.uploadImg(file);
            FileResponse result = resultData.getResult();
            Map<String, Object> map = new HashMap<String, Object>();
            map.put("state", "SUCCESS");
            map.put("original", "");
            map.put("size", file.getSize());
            map.put("title", file.getOriginalFilename());
            map.put("type", "");
            map.put("url", result.getFileUrl());
            PrintWriter out = response.getWriter();
            out.print(JSON.toJSONString(map));
            out.flush();
            out.close();
        } else {
            ClassPathResource classPathResource = new ClassPathResource("attachment/config.json");
            InputStream is = classPathResource.getInputStream();
            request.setCharacterEncoding("UTF-8");
            response.setHeader("Content-Type", "text/html");
            try {
                StringBuffer sb = new StringBuffer();
                byte[] b = new byte[1024];
                int length = 0;
                while (-1 != (length = is.read(b))) {
                    sb.append(new String(b, 0, length, "utf-8"));
                }
                String result = sb.toString().replaceAll(REPLACE_REGEX, "");
                JSONObject json = JSON.parseObject(result);

                PrintWriter out = response.getWriter();
                out.print(json.toString());
                out.flush();
                out.close();
            } catch (IOException e) {
//                log.error("ueditor加载配置失败", e);
            } finally {
                try {
                    is.close();
                } catch (IOException e) {
//                    log.error("ueditor加载配置失败", e);
                }
            }
        }
    }
}
