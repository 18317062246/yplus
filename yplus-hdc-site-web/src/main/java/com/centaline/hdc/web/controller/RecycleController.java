package com.centaline.hdc.web.controller;

import com.alibaba.fastjson.JSON;
import com.centaline.hdc.entity.vo.RecycleBinView;
import com.centaline.hdc.web.config.WebPageConfig;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.IRecycleBinDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.centaline.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.centaline.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.centaline.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.centaline.hdc.entity.po.baseInfo.RecycleBinPo;
import com.centaline.hdc.utils.ConstantUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

@Controller
@RequestMapping("recyclebin")
public class RecycleController {

    @DubboReference(interfaceClass = IAuthorizedUserDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAuthorizedUserDubboService authorizedUserDubboService;

    @DubboReference(interfaceClass = IRecycleBinDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IRecycleBinDubboService recycleBinDubboService;
    @Resource
    private WebPageConfig webPageConfig;
    
    @GetMapping("index")
    public String recycleBin(HttpServletRequest request, Model model){
        VerifyPermissionsRequest verifyPermissionsRequest = new VerifyPermissionsRequest();
        String codes = "hdc.recycle-bin.house.recovery,hdc.recycle-bin.house.delete";
        verifyPermissionsRequest.setCodes(Arrays.asList(codes.split(",")));
        DataResult<HashMap<String, Boolean>> dataResult = authorizedUserDubboService.verifyPermissions(verifyPermissionsRequest);
        if (dataResult.getResultNo() == 0) {
            model.addAttribute("verifyPermissions", JSON.toJSON(dataResult.getResult()));
        }
        String inCentaSpace = request.getParameter("inCentaSpace");
        model.addAttribute("inCentaSpace", inCentaSpace);
        model.addAttribute("urlRouteName","RecycleBin");
        model.addAttribute("Title","回收站");
        return "recycleManage/Recycle";

    }

    @PostMapping("searchRecycleBins")
    @ResponseBody
    public DataResult<PageInfo<RecycleBinView>> searchByCriteria(@RequestBody SearchRecycleBinRequest request){
        DataResult<PageInfo<RecycleBinPo>>  result= recycleBinDubboService.searchRecycleBin(request);
        DataResult<PageInfo<RecycleBinView>> response=new DataResult<>();
        BeanUtils.copyProperties(result,response);
        if(result.getResult()!=null && result.getResult().getList()!=null)
        {
            List<RecycleBinView> tempArr=new ArrayList<>();
            for (RecycleBinPo v:result.getResult().getList() ) {
                RecycleBinView temp=new RecycleBinView();
                BeanUtils.copyProperties(v,temp);
                temp.setPropertyDetailUrl(webPageConfig.MAX_PROPERTY_DETAILS_URL+v.getAplusId());
                tempArr.add(temp);
            }
            response.getResult().setList(tempArr);
        }
        return  response;
    }

    @PostMapping("batchDeleteHouse")
    @ResponseBody
    public DataResult<Integer> batchDeleteHouse (@RequestBody BatchDeleteHouseRequest request){
        return recycleBinDubboService.batchDeleteHouse(request);
    }

    @PostMapping("batchRestoreHouse")
    @ResponseBody
    public DataResult<Integer> batchRestoreHouse (@RequestBody BatchRestoreHouseRequest request){
        return recycleBinDubboService.batchRestoreHouse(request);
    }


}
