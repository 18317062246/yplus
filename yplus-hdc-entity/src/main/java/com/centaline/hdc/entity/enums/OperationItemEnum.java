package com.centaline.hdc.entity.enums;

import java.io.Serializable;

public enum OperationItemEnum  implements Serializable {
    /**
     * 楼盘
     * */
    Estate("Estate","楼盘", 10),
    /**
     * 栋座单元
     * */
    BuildUnit("Build","栋座", 20),
    /**
     * 房间
     * */
    Room("Room","房间", 30),
    /**
     * 楼层
     * */
    BuildingFloor("BuildingFloor","楼层", 40),
    /**
     * 行政区
     * */
    District("District","行政区", 50),
    /**
     * 地理片区
     * */
    Zone("Zone","住宅片区", 60),
    /**
     * 板块
     * */
    Gscope("Gscope","板块", 70),
    /**
     * 板块
     * */
    BusinessDistrict("BusinessDistrict","官网行政区", 80),
    /**
     * 临近主干道
     * */
    NearMainRoad("NearMainRoad","临近主干道", 90),
    /**
     * 学校
     * */
    School("School","学校", 100),
    /**
     * 地铁线路
     * */
    Line("Line","地铁线路", 110),
    /**
     * 地铁站点
     * */
    Station("Station","地铁站点", 120),
    /**
     * 地标
     * */
    Landmark("Landmark","地标", 130),
    /**
     * 环路
     * */
    Loop("Loop","环路", 140),
    /**
     * 大楼盘
     * */
    BigEstate("BigEstate","大楼盘", 150),
    /**
     * 学校信息
     * */
    SchoolInfo("SchoolInfo","学校信息", 160),
    /**
     * 楼盘图片
     * */
    EstateImage("EstateImage","楼盘图片", 170),
    /**
     * 楼盘基本信息
     * */
    EstateBasicInfo("EstateBasicInfo","楼盘基本信息", 180),
    /**
     * 楼盘导入数据
     * */
    EstateImportInfo("EstateImportInfo","楼盘导入数据", 190),
    /**
     * 楼盘基础设施
     * */
    EstateBaseInfo("EstateBasicInfo","楼盘基础设施", 200),
    /**
     * 导入清洗数据
     * */
    ImportCleanData("ImportCleanData","导入清洗数据", 200),
    /**
     * 导出清洗数据
     * */
    ExportCleanData("ExportCleanData","导出清洗数据", 210),
    /**
     * 恢复房源
     * */
    RecoveryEstate("RecoveryEstate","恢复房源", 220),
    /**
     * 删除房源
     * */
    DeleteEstate("DeleteEstate","删除房源", 240),
    /**
     * 街道
     * */
    Street("Street","街道", 250),
    /**
     * 门店
     * */
    Store("Store","门店", 2000),
    /**
     * 楼书
     * */
    EstateFile("EstateFile","楼书", 260),
    EstateAdvantage("EstateFile","楼盘优势", 270),

    /**
     * 写字楼战区
     * */
    OfficeDistrict("OfficeDistrict","写字楼战区", 280),
    /**
     * 写字楼片区
     * */
    OfficeZone("OfficeZone","写字楼片区", 290),
    /**
     * 工商铺战区
     * */
    ShopDistrict("ShopDistrict","商铺战区", 300),
    /**
     * 工商铺片区
     * */
    ShopZone("ShopZone","商铺片区", 310),
    ;

    private Integer value;
    private String message;

    private String key;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    private OperationItemEnum(String key,String message, Integer value) {
        this.value = value;
        this.message = message;
        this.key = key;
    }

    /**
     * 根据code获取去value
     *
     * @return
     */
    public static OperationItemEnum getMessageByValue(Integer value) {
        for (OperationItemEnum resultCode : OperationItemEnum.values()) {
            if (resultCode.getValue().equals(value)) {
                return resultCode;
            }
        }
        return null;
    }
}