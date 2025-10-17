package com.centaline.hdc.service.controller.common;

import com.centaline.hdc.entity.dto.DockerStatusResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 清洗工具服务
 * */
@Slf4j
@Controller
@RequestMapping("common")
@Api(tags="公共方法")
public class CommonController {

    /**
     * docker check
     */
    @ApiOperation(value = "docker check")
    @GetMapping("docker-service-status-check")
    @ResponseBody
    public DockerStatusResult dockerStatusCheck() {
        DockerStatusResult result = new DockerStatusResult();
        result.setCode(200);
        result.setData("hello A+ Max Hdc");
        result.setFlag(true);
        result.setSystemException(null);
        result.setMessage("成功");
        Date today = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss ");
        log.info(formatter.format(today) + "docker-service-status-check");
        return result;
    }

}