package com.centaline.hdc.entity.dto;

import java.io.Serializable;

/**
*Api返回状态码
**/
public enum ResultCode  implements Serializable {

    /**
     * 全局异常
     **/
    GlobalException(-2, "全局异常"),
    /**
     * 通用错误状态码
     **/
    Fail(-1, "服务异常"),

    /**
     * 通用成功状态码
     **/
    Success(0, null),


    /**
     * 未授权
     **/
    Unauthorized(100, "token身份验证失败"),
    APlusUnauthorized(104, "未配置权限"),
    /**
     * 未授权
     **/
    TokenIsNull(101, "token不能为空"),
    /**
     * 未授权
     **/
    CityIsNull(102, "cityid不能为空"),
    //服务异常
    SERVICE_ERROR(110, "服务异常"),
    //数据库处理异常
    SERVICE_DB_ERROR(111, "数据库异常"),

    /**
     * 用户不存在
     **/
    ParameterVerificationFailed(103, "参数校验失败"),

    /**
     * 用户不存在
     **/
    UserDoesNotExist(201, "用户不存在"),
    /**
     * 用户名密码错误
     **/
    WrongUserMameAndPassword(202, "用户名密码错误"),
    /**
     * 创建认证失败
     **/
    UserTokenCreateFail(203, "创建认证失败"),
    /**
     * 创建认证失败
     **/
    LoginAddressError(204, "请从A+登录"),


    /**
     * 学校未找到
     **/
    SchoolNotFound(0x00000101, "学校未找到"),
    SchoolExists(0x00000102, "学校名已存在"),
    SchoolOutofDate(0x00000103, "学校已过期"),
    SchoolIdListEmpty(0x00000104, "学校列表为空"),
    SchoolAdmissionsExists(0x00000105, "学校招生简章已存在"),
    SchoolAdmissionsNotFound(0x00000106, "学校招生简章未找到"),

    /**
     * 地铁线未找到
     **/
    LineNotFound(0x00000201, "地铁线未找到"),
    /**
     * 地铁线名已存在
     **/
    LineExists(0x00000202, "地铁线名已存在"),
    /**
     * 地铁线已过期
     **/
    LineOutofDate(0x00000203, "地铁线已过期"),
    /**
     * 地铁线列表为空
     **/
    LineIdListEmpty(0x00000204, "地铁线列表为空"),
    /**
     * 地铁线不允许删除
     **/
    LineNotDelete(0x00000205, "地铁线路不能删除，请删除对应地铁站点再执行"),
    /**
     * 地铁站未找到
     **/
    StationNotFound(0x00000301, "地铁站未找到"),

    /**
     * 地铁站名已存在
     **/
    StationExists(0x00000302, "地铁站名已存在"),

    /**
     * 地铁站已过期
     **/
    StationOutofDate(0x00000303, "地铁站已过期"),

    /**
     * 地铁站列表为空
     **/
    StationIdListEmpty(0x00000304, "地铁站列表为空"),
    /**
     * 行政区未找到
     **/
    DistrictNotFound(0x00000401, "行政区未找到"),

    /**
     * 行政区名已存在
     **/
    DistrictExists(0x00000402, "行政区名已存在"),

    /**
     * 行政区已过期
     **/
    DistrictOutofDate(0x00000403, "行政区已过期"),

    /**
     * 行政区列表为空
     **/
    DistrictIdListEmpty(0x00000404, "行政区列表为空"),
    DistrictNotDelete(0x00000405, "行政区不能删除，请删除对应板块再执行"),

    BusinessDistrictNotFound(0x00000406, "住宅战区(城区)未找到"),
    BusinessDistrictExists(0x00000407, "住宅战区(城区)已存在"),
    BusinessDistrictNotDelete(0x00000408, "住宅战区(城区)不能删除，请删除对应片区再执行"),
    BusinessDistrictOutofDate(0x00000503, "住宅战区(城区)已过期"),
    /**
     * 枚举项未找到
     **/
    EnumItemNotFound(0x00000501, "参数名称未找到"),

    /**
     * 枚举项名已存在
     **/
    EnumItemExists(0x00000502, "参数名称系统中已存在"),

    /**
     * 枚举项已过期
     **/
    EnumItemOutofDate(0x00000503, "枚举项已过期"),

    /**
     * 枚举项列表为空
     **/
    EnumItemIdListEmpty(0x00000504, "枚举项名称列表为空"),

    /**
     * 住宅片区未找到
     **/
    BusinessZoneNotFound(0x00000601, "住宅片区(片区)未找到"),

    /**
     * 住宅片区名已存在
     **/
    BusinessZoneExists(0x00000602, "住宅片区(片区)名已存在"),

    /**
     * 住宅片区已过期
     **/
    BusinessZoneOutofDate(0x00000603, "住宅片区(片区)已过期"),

    /**
     * 住宅片区列表为空
     **/
    BusinessZoneIdListEmpty(0x00000604, "住宅片区(片区)列表为空"),

    /**
     * 住宅片区不允许删除
     **/
    BusinessZoneNotDelete(0x00000605, "要删除的住宅片区(片区)中还有对应{0}，无法删除"),

    /**
     * 枚举未找到
     **/
    EnumNotFound(0x00000701, "枚举未找到"),

    /**
     * 枚举名已存在
     **/
    EnumExists(0x00000702, "枚举名已存在"),

    /**
     * 枚举已过期
     **/
    EnumOutofDate(0x00000703, "枚举已过期"),

    /**
     * 枚举列表为空
     **/
    EnumIdListEmpty(0x00000704, "枚举列表为空"),

    /**
     * 板块未找到
     **/
    GscopeNotFound(0x00000801, "板块未找到"),

    ImpGScopeNotFound(0x00122801, "导入失败，行政区对应板块未找到！"),
    /**
     * 板块名已存在
     **/
    GscopeExists(0x00000802, "板块名已存在"),

    /**
     * 板块已过期
     **/
    GscopeOutofDate(0x00000803, "板块已过期"),

    /**
     * 板块列表为空
     **/
    GscopeIdListEmpty(0x00000804, "板块列表为空"),

    /**
     * 板块下有{},无法删除
     **/
    GscopeNotDelete(0x00000805, "要删除的板块下还有{0}，请转移后再执行此操作"),

    /**
     * 门店未找到
     **/
    StoreNotFound(0x00000901, "门店未找到"),

    /**
     * 门店名已存在
     **/
    StoreExists(0x00000902, "门店名已存在"),

    /**
     * 门店已过期
     **/
    StoreOutofDate(0x00000903, "门店已过期"),

    /**
     * 门店列表为空
     **/
    StoreIdListEmpty(0x00000904, "门店列表为空"),

    /**
     * 门店下有{},无法删除
     **/
    StoreNotDelete(0x00000905, "要删除的门店下还有%s，请转移后再执行此操作"),
    RecycleBinIdListEmpty(0x00001004, "房源列表为空"),

    /**
     * 楼盘请求参数错误
     **/
    EstateParameterError(0x00002001, "楼盘请求参数错误!"),
    /**
     * 楼盘未找到
     **/
    EstateNotFound(0x00002002, "获取楼盘对象失败!"),

    /**
     * 楼盘名已存在
     **/
    EstateExists(0x00002003, "楼盘名已存在!"),
    /**
     * 导入楼盘数据,模板格式不正确
     **/
    EstateImportFormatError(0x00002004, "导入楼盘数据,模板格式不正确!"),

    /**
     * 导入楼盘数据,没有任何导入数据
     **/
    EstateImportNoData(0x00002005, "导入楼盘数据,没有任何导入数据!"),

    /**
     * 导入楼盘数据,导入数据不能超过5000行
     **/
    EstateImportMaxData(0x00002006, "导入楼盘数据,导入数据不能超过5000行!"),

    /**
     * 要删除的楼盘下还有栋座，无法删除
     **/
    EstateHasBuilding(0x00002007, "要删除的楼盘下还有栋座，无法删除!"),


    EstateORMNotFound(0x00002008, "找不到A+中对应的楼盘！"),

    EstateSetPublicFail(0x00002009, "变更楼盘公共盘状态失败"),

    EstateHouseTypeImgsInUse(0x00002010, "户型图正在使用,无法删除!"),

    EstateExistsHouseTypeImgs(0x00002011, "存在相同的户型名，操作失败!"),
    EstateRoomNoRuleNotExists(0x00002012, "楼盘房间规则不存在!"),
    BuildingRoomNoRuleNotExists(0x00002013, "栋座或房间规则不存在!"),
    BuildingFloorTotalFloorsLimit(0x00002014, "楼层数量不能大于总层数!"),
    BuildingFloorNotExists(0x00002015, "栋座下不存在楼层!"),
    /**
     * 楼盘名已存在
     **/
    EstateExistsBusinessDistrict(0x00002016, "楼盘名已存在（住宅战区）!"),
    /**
     * 楼盘名已存在
     **/
    EstateExistsShopDistrict(0x00002017, "楼盘名已存在（商铺战区）!"),
    /**
     * 楼盘名已存在
     **/
    EstateExistsOfficeDistrict(0x00002018, "楼盘名已存在（写字楼战区）!"),

    /**
     * 栋座请求参数错误
     **/
    BuildingParameterError(0x00003001, "栋座请求参数错误!"),

    /**
     * 楼盘未找到
     **/
    BuildingNotFound(0x00003002, "栋座未找到!"),

    /**
     * 栋座名已存在
     **/
    BuildingExists(0x00003003, "栋座名已存在!"),

    /**
     * 楼盘锁定，存在住宅类型栋座无法新增栋座！
     **/
    BuildingNotAdd(0x00003004, "楼盘锁定，存在住宅类型栋座无法新增栋座！"),

    /**
     * 所属栋座所在楼盘已锁定，无法编辑栋座名称！
     **/
    BuildingEstateLock(0x00003005, "所属栋座所在楼盘已锁定，无法编辑栋座名称！"),

    /**
     * 所属住宅类型栋座所在楼盘已锁定，无法变更类型！
     **/
    BuildingEstateLockNoUpdateType(0x00003006, "所属住宅类型栋座所在楼盘已锁定，无法变更类型！"),

    /**
     * 要删除的栋座下还有房间，无法删除！
     **/
    BuildingHasHouse(0x00003007, "要删除的栋座下还有房间，无法删除！"),

    /**
     * 栋座所属楼盘已锁定，无法删除住宅类型栋座！
     **/
    BuildingEstateLockNoDeleteType(0x00003008, "栋座所属楼盘已锁定，无法删除住宅类型栋座！"),


    /**
     * 该栋座已被禁止修改
     **/
    BuildingNotUpdate(0x00003009, "该栋座已被禁止修改！"),


    /**
     * 原栋座类型与目标栋座类型不相同，无法转移
     **/
    BuildingAndTargetNotType(0x00003010, "原栋座类型与目标栋座类型不相同，无法转移！"),

    /**
     * 原栋座禁止删除，无法转移
     **/
    BuildingNotDelete(0x00003011, "原栋座禁止删除，无法转移！"),

    /**
     * 目标栋座禁止新增，无法转移
     **/
    BuildingDenyAdd(0x00003012, "目标栋座禁止新增，无法转移！"),

    /**
     * 原栋座禁止删除，无法转移
     **/
    BuildingDenyDelete(0x00003013, "原栋座禁止删除，无法合并！"),

    /**
     * 存在原住宅类型栋座所属楼盘已锁定，无法转移
     **/
    BuildingInEstateLock(0x00003014, "存在原住宅类型栋座所属楼盘已锁定，无法转移！"),

    /**
     * 合并的栋座类型必须一致
     **/
    BuildingMergeEqualType(0x00003015, "合并的栋座类型必须一致！"),

    /**
     * 存在原栋座禁止删除，无法合并
     **/
    BuildingMergeNoDelete(0x00003016, "存在原栋座禁止删除，无法合并！"),

    /**
     * 存在目标栋座禁止新增，无法合并
     **/
    BuildingMergeNoAdd(0x00003017, "存在目标栋座禁止新增，无法合并！"),

    /**
     * 存在原住宅类型栋座所属楼盘已锁定，无法合并
     **/
    BuildingMergeOriginBuildingLock(0x00003018, "存在原住宅类型栋座所属楼盘已锁定，无法合并！"),

    /**
     * 存在目标住宅类型栋座所属楼盘已锁定，无法合并
     **/
    BuildingMergeTargetEstateLock(0x00003019, "存在目标住宅类型栋座所属楼盘已锁定，无法合并！"),


    BuildingORMNotFound(0x00003020, "找不到A+中对应的栋座！"),

    BuildingInTargetEstateLock(0x00003021, "目标楼盘已锁定，存在住宅栋座，无法转移！"),

    BulingNotLockUnLock(0x00003022, "楼盘锁定，栋座存在住宅类型，不能解锁锁定！"),

    BulingIsContractProperty(0x00003023, "该栋座下房间CCES已为非不可售，不能编辑！栋座Code:%s"),

    /**
     * 房间请求参数错误
     **/
    HouseParameterError(0x00004001, "房间请求参数错误!"),

    /**
     * 当前房间已存在回收站当中，无法新增!
     **/
    HouseInRecycle(0x00004002, "当前房间已存在回收站当中，无法新增!"),

    /**
     * 房号不正确
     **/
    HouseNoError(0x00004003, "房号不正确!"),

    /**
     * 房号在栋座范围内不唯一
     **/
    HouseUniqueHouseNo(0x00004004, "房号在栋座范围内不唯一!"),

    /**
     * 房间产证名在栋座范围内不唯一
     **/
    HouseUniqueHouseRightName(0x000005016, "房间产证名在栋座范围内不唯一!"),

    HouseNotFound(0x00005005, "获取房间对象失败!"),

    /**
     * 存在被锁定房间，无法删除
     **/
    HouseLockNoDelete(0x00005006, "存在被锁定房间，无法删除!"),

    /**
     * 该楼盘的房号规则不支持批量新增
     **/
    HouseRuleNoAdd(0x00005007, "该栋座的房号规则不支持批量新增!"),

    /**
     * 批量新增后栋座【%s】下的房间超过最大房间数量【%s】，不能批量新增！
     **/
    HouseMaxHouseCount(0x00005008, "批量新增后栋座【%s】下的房间超过最大房间数量【%s】，不能批量新增！"),

    /**
     * 房号规则必须为数字
     **/
    HouseRuleMustInt(0x00005009, "房号规则必须为数字！"),

    /**
     * 房间号不是标准的26位字母，请重新输入房间号
     **/
    HouseRoomNoNotLetter(0x00005011, "房间号不是标准的26位字母，请重新输入房间号！"),

    /**
     * 房间号字母顺序不正确，请重新输入
     **/
    HouseRoomNoNotOrder(0x00005012, "房间号字母顺序不正确，请重新输入！"),

    /**
     * 房间关联户型图不存在
     **/
    HouseTypeImgNotFound(0x00005013, "房间关联户型图不存在！"),

    /**
     * 找不到A+中对应的房间！
     **/
    HouseORMNotFound(0x00005014, "找不到A+中对应的房源！"),

    HouseDirectionNotFound(0x00005015, "找不到A+中对应的朝向！"),

    HouseIsContractProperty(0x00005016, "该房间CCES已为非不可售，不能删除！房间Code:%s"),
    HouseRuleError(0x00005017, "未找到该房号规则!"),
    HouseFloorNotFound(0x00005018, "当前楼层未维护!"),
    HouseFloorDenyAdd(0x00005019, "栋座锁定，禁止新增!"),
    HouseFloorDenyDelete(0x00005020, "栋座锁定，禁止删除!"),
    HouseMerageError(0x00005021, "A+房间合并失败，%s!"),
    HouseAplusIdError(0x00005022, "房源KeyID错误，%s!"),

    /**
     * 用户名未找到
     **/
    AuthorizedUserNotFound(0x00006001, "用户未找到!"),


    /**
     * 导入楼盘数据,模板格式不正确
     **/
    CleanImportFormatError(0x00007001, "导入楼盘数据,模板格式不正确!"),

    /**
     * 导入楼盘数据,没有任何导入数据
     **/
    CleanImportNoData(0x00007002, "导入楼盘数据,没有任何导入数据!"),

    /**
     * 导入楼盘数据,导入数据不能超过5000行
     **/
    CleanImportMaxData(0x00007003, "导入楼盘数据,导入数据不能超过5000行!"),
    /**
     * 对比结果请求参数错误
     **/
    CleanParameterError(0x00007004, "对比结果请求参数错误!"),
    /**
     * 未找到对应楼盘
     **/
    CleanNotFoundError(0x00007005, "未找到对应楼盘!"),
    /**
     * 导出楼盘清洗结果,模板文件不存在
     **/
    CleanTemplateNotFoundError(0x00007006, "导出楼盘清洗结果,模板文件不存在!"),

    /**
     * 请求参数错误!
     **/
    APlusServiceParameterError(0x00008001, "请求参数错误!"),

    /**
     * 无权限
     **/
    APlusAuthorizedUserFail(0x00008002, "无权限!"),


    /**
     * 请求异常!
     **/
    APlusServiceError(0x00008003, "请求异常!"),

    /**
     * 街道未找到
     **/
    StreetNotFound(0x00009001, "街道未找到"),

    StreetIdEmpty(0x00009002, "街道ID为空"),

    StreetOutofDate(0x00009003, "街道已过期"),
    StreetExist(0x00009004, "街道已存在"),

    /**
     * 街道未找到
     **/
    EstateStreetNotFound(0x00010001, "小区街道关联未找到"),

    EstateIdEmpty(0x00010002, "小区ID为空"),

    EstateStreetEmpty(0x00020002, "小区街道关联为空"),

    /**
     * 街道未找到
     **/
    BuildingStreetNotFound(0x00030001, "栋座街道关联未找到"),

    BuildingIdEmpty(0x00030002, "栋座ID为空"),

    BuildingStreetEmpty(0x00030002, "栋座街道关联为空"),

    /**
     * 写字楼战区相关
     **/
    OfficeDistrictNotFound(0x00001406, "写字楼战区未找到"),
    OfficeDistrictExists(0x00001407, "写字楼战区已存在"),
    OfficeDistrictNotDelete(0x00001408, "写字楼战区不能删除，有对应的片区绑定"),
    OfficeDistrictOutOfDate(0x00001503, "写字楼战区已过期"),

    /**
     * 工商铺战区相关
     **/
    ShopDistrictNotFound(0x00002406, "商铺战区未找到"),
    ShopDistrictExists(0x00002407, "商铺战区已存在"),
    ShopDistrictNotDelete(0x00002408, "商铺战区不能删除，有对应的片区绑定"),
    ShopDistrictOutOfDate(0x00002503, "商铺战区已过期"),

    /**
     * 写字楼片区相关
     **/
    OfficeZoneNotFound(0x00003601, "写字楼片区未找到"),
    OfficeZoneExists(0x00003602, "写字楼片区名已存在"),
    OfficeZoneOutOfDate(0x00003603, "写字楼片区已过期"),
    OfficeZoneIdListEmpty(0x00003604, "写字楼片区列表为空"),
    OfficeZoneNotDelete(0x00003605, "要删除的写字楼片区中还有对应{0}，请转移后再执行此操作"),

    /**
     * 工商铺片区相关
     **/
    ShopZoneNotFound(0x00000601, "商铺片区未找到"),
    ShopZoneExists(0x00000602, "商铺片区名已存在"),
    ShopZoneOutOfDate(0x00000603, "商铺片区已过期"),
    ShopZoneIdListEmpty(0x00000604, "商铺片区列表为空"),
    ShopZoneNotDelete(0x00000605, "要删除的商铺片区中还有对应{0}，无法删除"),
    CityNotFound(0x00000606, "城市找到"),

    /**
     * 楼盘地址相关
     **/
    AddressIsEmpty(0x00000701, "地址不能为空!"),
    AddressRepeat(0x00000701, "地址不能重复!"),
    ;


    private Integer code;
    private String message;

    private ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 根据code获取去value
     *
     * @param code
     * @return
     */
    public static ResultCode getMsgByCode(Integer code) {
        for (ResultCode resultCode : ResultCode.values()) {
            if (resultCode.getCode().equals(code)) {
                return resultCode;
            }
        }
        return null;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
