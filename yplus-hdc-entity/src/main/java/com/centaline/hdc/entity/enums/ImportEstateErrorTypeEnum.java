package com.centaline.hdc.entity.enums;

import java.io.Serializable;

/**
 * 导入楼盘数据错误类型枚举值
 * */
public class ImportEstateErrorTypeEnum implements Serializable {

    /**
     * 楼盘编号为空
     */
    public static final String EstateNoNull = "楼盘编号为空";

    /**
     * 楼盘名称为空
     */
    public static final String EstateNameNull = "楼盘名称为空";

    /**
     * 栋座名称为空
     */
    public static final String BuildingNameNull = "栋座名称为空";

    /**
     * 房号为空
     */
    public static final String HouseNoNull = "房号为空";

    /**
     * 楼层为空
     */
    public static final String FloorNull = "楼层为空";

    /**
     * 楼层不是数字
     */
    public static final String FloorNotANumber = "楼层不是数字";

    /**
     * 楼层不在-99~999范围内
     */
    public static final String FloorNotInRange = "楼层不在-99~999范围内";

    /**
     * 楼盘不存在
     */
    public static final String EstateNotExist = "楼盘不存在";

    /**
     * 总楼层为空
     */
    public static final String FloorAllNull = "总楼层为空";
    /**
     * 楼层不是数字
     */
    public static final String FloorAllNotANumber = "总楼层不是数字";

    /**
     * 总楼层不在1~999范围内
     */
    public static final String FloorAllNotInRange = "总楼层不在1~999范围内";

    /**
     * 楼盘编号与楼盘名称不匹配
     */
    public static final String EstateNameNotMatch = "楼盘编号与楼盘名称不匹配";

    /**
     * 房间Id为空
     */
    public static final String HouseKeyIdNull = "房间Id为空";

    /**
     * 房间已经存在回收站当中无法新增
     */
    public static final String HouseNoNotMatch = "房间已经存在回收站当中无法新增";

    /**
     * 楼盘已锁定无法新增住宅类型栋座
     */
    public static final String EstateIsLock = "楼盘已锁定无法新增住宅类型栋座";

    /**
     * 面积不能为空
     */
    public static final String SquareNull = "面积不能为空";

    /**
     * 室内面积不能为空
     */
    public static final String InsideSquareNull = "套内面积不能为空";

    /**
     * 面积不是数字
     */
    public static final String SquareNotANumber = "面积不是数字";

    /**
     * 室内面积不是数字
     */
    public static final String InsideSquareNotANumber = "套内面积不是数字";

    /**
     * 相同栋座单元下存在相同房间号
     */
    public static final String BuildingHaveSameRoom = "相同栋座单元下存在相同房间号";

    /**
     * 一手楼盘禁止导入楼盘数据
     */
    public static final String NewPropDisableImport = "一手楼盘禁止导入楼盘数据";
}
