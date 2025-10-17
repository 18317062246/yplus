package com.centaline.hdc.service.controller.common;

import com.centaline.hdc.entity.dto.DockerStatusResult;
import com.centaline.hdc.entity.dto.request.clean.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.response.clean.ImportEstateResult;
import com.centaline.hdc.entity.po.clean.CleanDataDifferentResultPo;
import com.centaline.hdc.entity.po.clean.CleanPo;
import com.centaline.hdc.entity.po.clean.CleanDataDifferentPo;
import com.centaline.hdc.service.service.clean.CleanService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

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