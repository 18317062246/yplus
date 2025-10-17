package com.centaline.hdc.test.controller;

import com.centaline.hdc.apidubbo.entity.Constants;
import com.centaline.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.centaline.hdc.dubbo.impl.estate.IBuildingFloorDubboService;
import com.centaline.hdc.dubbo.impl.estate.IHouseDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.buildingFloor.GetBuildingFloorByBuildingIdRequest;
import com.centaline.hdc.entity.dto.request.house.BatchUpdateHouseRoomNoRequest;
import com.centaline.hdc.entity.dto.request.house.GetAllSimpleHouseByBuildingIdRequest;
import com.centaline.hdc.entity.dto.response.house.GetSimpleHouseResponse;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.entity.po.building.BuildingMappingFloor;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * 需要  传递token 所以改成Controller 参数在 DubboArgsFilter
 * */
@Controller
@RequestMapping("/Building")
public class BuildingController {
    @DubboReference(interfaceClass = IBuildingDubboService.class, registry = Constants.DUBBO_HDC)
    private IBuildingDubboService iBuildingDubboService;

    @DubboReference(interfaceClass = IHouseDubboService.class, registry = Constants.DUBBO_HDC)
    private IHouseDubboService iHouseDubboService;
    @DubboReference(interfaceClass = IBuildingFloorDubboService.class, registry = Constants.DUBBO_HDC)
    private IBuildingFloorDubboService iBuildingFloorDubboService;



    @RequestMapping("/getFloor")
    public void getFloor() {
        GetBuildingFloorByBuildingIdRequest request=new GetBuildingFloorByBuildingIdRequest();
        request.setBuildingId(284054l);
        DataResult<List<BuildingFloorPo>> result= iBuildingFloorDubboService.getBuildingFloorByBuildingId(request);
        if(result.getResult()!=null) {
        }
    }

    @RequestMapping("/updateBuildingCompleteYear")
    public void addEstate() {
        GetAllSimpleHouseByBuildingIdRequest request=new GetAllSimpleHouseByBuildingIdRequest();
        request.setBuildingID(42469l);
        DataResult<GetSimpleHouseResponse> result= iHouseDubboService.getAllSimpleHouseByBuildingId(request);
        if(result.getResult()!=null)
        {
            GetSimpleHouseResponse response=   result.getResult();
            response.getRoomNoPos().get(0).setRoomNo("ffff1");
            response.getRoomNoPos().get(1).setHouseRightName("eee1");
            response.getRoomNoPos().get(2).setFloor(5);
            BatchUpdateHouseRoomNoRequest batchUpdateHouseRoomNoRequest=new BatchUpdateHouseRoomNoRequest();
            batchUpdateHouseRoomNoRequest.setBuildingID(request.getBuildingID());
            batchUpdateHouseRoomNoRequest.setRoomNoPos(response.getRoomNoPos());
            DataResult<Boolean> rsd=   iHouseDubboService.batchUpdateHouseRoomNo(batchUpdateHouseRoomNoRequest);
            System.out.println(rsd.getResult());

        }
//        UpdateBuildingCompleteYearRequest request=new UpdateBuildingCompleteYearRequest();
//        request.setBuildingIds(new ArrayList<>());
//        request.getBuildingIds().add(283919l);
//        request.getBuildingIds().add(283920l);
//        request.setCompleteYear(2022);
//        DataResult<Boolean>  result=iBuildingDubboService.updateBuildingCompleteYear(request);
//        GetBuildingByIdRequest request1=new GetBuildingByIdRequest();
//        request1.setBuildingId(283919l);
//        DataResult<BuildingPo> buildingPoDataResult=iBuildingDubboService.getBuildingById(request1);
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(buildingPoDataResult.getResult().getCompleteYear());
//        int year = calendar.get(Calendar.YEAR);
//
//        System.out.println("返回结果："+ buildingPoDataResult.getResult().getBuildingID()+" " + year);
//        request1.setBuildingId(283920l);
//
//        buildingPoDataResult=iBuildingDubboService.getBuildingById(request1);
//
//
//        calendar.setTime(buildingPoDataResult.getResult().getCompleteYear());
//         year = calendar.get(Calendar.YEAR);
       // System.out.println("返回结果："+ buildingPoDataResult.getResult().getBuildingID()+" " + year);


    }
}