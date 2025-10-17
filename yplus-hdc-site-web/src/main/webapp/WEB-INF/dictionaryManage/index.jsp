<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>字典参数</title>
    <jsp:include page="../include/headNew.jsp"/>
</head>
<body>
<div id="dictionaryManage">
    <el-container>
        <c:if test="${ inCentaSpace != '1' }">
            <jsp:include page="../include/header.jsp"/>
        </c:if>
        <el-container class="el-container">
            <c:if test="${ inCentaSpace != '1' }">
                <jsp:include page="../include/aside.jsp"/>
            </c:if>
            <el-container>
                <el-main class="app-main">
                    <div>
                        <div class="app-main-top"><span class="header-search-left">字典参数</span></div>
                        <div>
                            <el-tabs v-model="activeName" type="card" @tab-click="handleClick">
                                <jsp:include page="${cityShortEname}/index/part1.jsp"/>

                                <el-tab-pane label="写字楼战区" name="officeDistrict">
                                    <jsp:include page="../dictionaryManage/officeDistrict.jsp"/>
                                </el-tab-pane>
                                <el-tab-pane label="写字楼片区" name="officeZone">
                                    <jsp:include page="../dictionaryManage/officeZone.jsp"/>
                                </el-tab-pane>
                                <el-tab-pane label="商铺战区" name="shopDistrict">
                                    <jsp:include page="../dictionaryManage/shopDistrict.jsp"/>
                                </el-tab-pane>
                                <el-tab-pane label="商铺片区" name="shopZone">
                                    <jsp:include page="../dictionaryManage/shopZone.jsp"/>
                                </el-tab-pane>
                                <el-tab-pane label="行政区" name="district">
                                    <jsp:include page="../dictionaryManage/district.jsp"/>
                                </el-tab-pane>
                                <el-tab-pane label="板块" name="block">
                                    <jsp:include page="../dictionaryManage/block.jsp"/>
                                </el-tab-pane>
<%--                                <el-tab-pane label="街道" name="street">
                                    <jsp:include page="../dictionaryManage/street.jsp"/>
                                </el-tab-pane>--%>
                                <el-tab-pane label="地铁线路" name="line">
                                    <jsp:include page="../dictionaryManage/line.jsp"/>
                                </el-tab-pane>
                                <el-tab-pane label="地铁站点" name="station">
                                    <jsp:include page="../dictionaryManage/station.jsp"/>
                                </el-tab-pane>
<%--                                <el-tab-pane label="门店" name="store">--%>
<%--                                    <jsp:include page="../dictionaryManage/store.jsp"/>--%>
<%--                                </el-tab-pane>--%>
<%--                                <el-tab-pane label="楼盘基本信息" name="baseinfo">--%>
<%--                                    <jsp:include page="../dictionaryManage/baseInfo.jsp"/>--%>
<%--                                </el-tab-pane>--%>
                            </el-tabs>
                        </div>
                    </div>
                </el-main>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>
<script>
    new Vue({
        el: '#dictionaryManage',
        data() {
            return {
                verifyPermissions: ${verifyPermissions},
                loading: false,
                pickedIndex: 3,
                menus: [],
                districtTypes: [],
                activeName: 'businessDistrict',
                currentPage: 1,  // 住宅战区当前页码
                toCurrentPage: 1,  // 去往哪一页
                pageSize: 20,  // 住宅战区每页显示的行数
                districtCurrentPage: 1,  // 行政区区当前页码
                districtToCurrentPage: 1,  // 去往哪一页
                districtPageSize: 20,  // 行政区区每页显示的行数
                districtTotal: 0,
                officeDistrictCurrentPage: 1,  // 写字楼战区战区当前页码
                officeDistrictToCurrentPage: 1,  // 去往哪一页
                officeDistrictPageSize: 20,  // 写字楼战区战区每页显示的行数
                officeDistrictTotal: 0,
                shopDistrictCurrentPage: 1,  // 工商铺战区战区当前页码
                shopDistrictToCurrentPage: 1,  // 去往哪一页
                shopDistrictPageSize: 20,  // 工商铺战区战区每页显示的行数
                shopDistrictTotal: 0,
                businessDistrictTotal: 0,
                blockCurrentPage: 1,  // 板块当前页码
                blockToCurrentPage: 1,  // 去往哪一页
                blockPageSize: 20,  // 板块每页显示的行数
                blockTotal: 0,
                stationCurrentPage: 1,  // 地铁站点当前页码
                stationToCurrentPage: 1,  // 去往哪一页
                stationPageSize: 20,  // 地铁站点每页显示的行数
                stationTotal: 0,
                storeTotal: 0,
                storeSelectQ: 'md',
                blockSelectQ: 'bk',
                radioStationValue: '0',
                tableData: [],
                tableRegionsData: [],
                tableStreetData: [],
                tableLineData: [],
                tableBusinessDistrictData: [],
                enumList: [],
                enumItemList: [],
                tableBlockData: [],
                blockDetailData: [],
                tableStationData: [],
                tableStoreData: [],
                baseInfoData: [],
                tableOfficeDistrictData: [],
                tableShopDistrictData: [],
                tableOfficeZoneData: [],
                tableShopZoneData: [],
                itemIdList: [] , //需要删除的枚举项id列表
                // 住宅片区
                regionsCurrentPage: 1,  // 当前页码
                regionsToCurrentPage: 1,  // 去往哪一页
                regionsPageSize: 20,  // 每页显示的行数
                regionsTotal: 0, // 总数量
                regionsSelectQ: 'dlPq',
                inputRegionsContent: '',
                zoneNameMatch: '', // 住宅片区
                districtNameMatch: '', // 行政区
                gScopeNameMatch: '', // 板块
                storeNameMatch: '', // 门店
                //街道
                streetCurrentPage: 1,  // 当前页码
                streetToCurrentPage: 1,  // 去往哪一页
                streetPageSize: 20,  // 每页显示的行数
                streetTotal: 0, // 总数量
                streetSelectQ:'jd',
                inputStreetContent:'',
                streetNameMatch: '',

                // 写字楼
                officeZoneSelectQ: 'xzlPq',
                inputOfficeZoneContent: '',
                officeZoneNameMatch: '',
                officeDistrictNameMatch: '',
                // 写字楼片区
                officeZoneCurrentPage: 1,  // 当前页码
                officeZoneToCurrentPage: 1,  // 去往哪一页
                officeZonePageSize: 20,  // 每页显示的行数
                officeZoneTotal: 0, // 总数量
                // 工商铺
                shopZoneSelectQ: 'gspPq',
                inputShopZoneContent: '',
                shopZoneNameMatch: '',
                shopDistrictNameMatch: '',
                // 工商铺片区
                shopZoneCurrentPage: 1,  // 当前页码
                shopZoneToCurrentPage: 1,  // 去往哪一页
                shopZonePageSize: 20,  // 每页显示的行数
                shopZoneTotal: 0, // 总数量
                lineCurrentPage: 1,  // 地铁线路当前页码
                lineToCurrentPage: 1,  // 去往哪一页
                linePageSize: 20,  // 地铁线路每页显示的行数
                lineTotal: 0, // 地铁线路总数量
                // 板块
                inputBlockContent: '',
                // 门店
                inputStoreContent: '',
                officeDistrictForm: {
                    officeDistrictID: '',
                    cityID: '',
                    officeDistrictName: '',
                    sequence: []
                },
                officeZoneForm: {
                    officeZoneID: '',
                    officeZoneName: '',
                    cityID: '',
                    officeDistrictID: '',
                    officeDistrictName: '',
                    sequence: []
                },
                shopZoneForm: {
                    shopZoneID: '',
                    shopZoneName: '',
                    cityID: '',
                    shopDistrictID: '',
                    shopDistrictName: '',
                    sequence: []
                },
                shopDistrictForm: {
                    shopDistrictID: '',
                    cityID: '',
                    shopDistrictName: '',
                    sequence: []
                },
                districtForm: {
                    districtID: '',
                    cityID: '',
                    districtName: '',
                    longitudes: '',
                    latitudes: '',
                    showInWeb: false,
                    sequence: []
                },
                businessDistrictForm: {
                    businessDistrictID: '',
                    cityID: '',
                    businessDistrictName: '',
                    sequence: [],
                    districtTypes: []
                },
                regionsForm: {
                    zoneID: '',
                    zoneName: '',
                    mapPoints:'',
                    cityID: '',
                    businessDistrictID: '',
                    businessDistrictName: '',
                    sequence: []
                },
                streetForm: {
                    streetID: '',
                    streetName: '',
                    mapPoints:'',
                    businessDistrictID: '',
                    businessDistrictName: '',
                    sequence: []
                },
                blockForm: {
                    gscopeID: '',
                    gscopeName: '',
                    districtID: '',
                    districtName: '',
                    longitudes: '',
                    latitudes: '',
                    showInWeb: false,
                    showInWebString: '',
                    sequence: [],
                    mapPoints: ''
                },
                baseInfoForms: [
                    {
                        enumID: '',
                        enumName: '',
                        isShow: '',
                        itemID: '',
                        itemName: '',
                        itemValue: '',
                        sequence: '',
                        enumDescription: ''
                    }
                ],
                lineForm: {
                    lineID: '',
                    cityID: '',
                    lineName: '',
                    sequence: []
                },
                stationForm: {
                    stationID: '',
                    stationName: '',
                    lineID: '',
                    lineName: '',
                    districtID: '',
                    districtName: '',
                    gscopeID: '',
                    gscopeName: '',
                    longitudes: '',
                    latitudes: '',
                    sequence: ''
                },
                storeForm: {
                    storeID: '',
                    storeName: '',
                    cityID: '',
                    centaBoxSwitch: false,
                    centaBoxSwitchString: '',
                    storeImgPath: '',
                    storeNameFullPY: '',
                    storeTEL: '',
                    longitudes: '',
                    latitudes: '',
                    storeAddress: '',
                    storeInfo: '',
                    storeHonor: '',
                    status: '',
                    districtID: '',
                    districtName: '',
                    storeHonorString: '',
                    statusString: '',
                    estateIds: [],
                },
                estateOptions: [],
                seeStoreDetailVisible: false,
                lineFormVisible: false,
                blockDetail: false,
                blockFormVisible: false,
                districtFormVisible: false,
                businessDistrictFormVisible: false,
                stationFormVisible: false,
                storeFormVisible: false,
                editBaseInfoFormVisible: false,
                addBaseInfoFormVisible: false,
                officeDistrictFormVisible: false,
                addFormOfficeZone: false,
                shopDistrictFormVisible: false,
                shopZoneFormVisible: false,
                formLabelWidth: '100px',
                sequenceOptions: [],
                districtOptions: [],
                officeZoneOptions: [],
                officeDistrictOptions: [],
                shopZoneOptions: [],
                shopDistrictOptions: [],
                districtDistrictOptions: [],
                lineOptions: [],
                gScopeOptions: [],
                storeStatus: [{label: '营运',value: 0},{label: '休眠', value: 1},{label: '撤铺', value: 2}],
                centaBoxSwitchOptions: [{label: '关闭',value: false},{label: '开启', value: true}],
                addFormRegions: false,
                addFormStreet: false,
                districtCheck: {
                    districtName: [
                        { required: true, message: '请输入行政区名称', trigger: 'blur' }
                    ],
                    latitudes: [
                        { required: true, message: '请输入板块纬度', trigger: 'blur' },
                        {
                            pattern:  new RegExp(/^[+]?((0|[1-8]?[0-9]?)(([.][0-9]{1,6})?)|90(([.][0]{1,6})?))$/,'g'),
                            message: "请输入正确的纬度",
                            trigger: "blur"
                        }
                    ],
                    longitudes: [
                        { required: true, message: '请输入板块经度', trigger: 'blur' },
                        {
                            pattern: new RegExp(/^[+]?(((\d|[1-9]\d|1[0-7]\d|0{1,3})\.\d{0,6})|(\d|[1-9]\d|1[0-7]\d|0{1,3})|180\.0{0,6}|180)$/,'g'),
                            message: "请输入正确的经度",
                            trigger: "blur"
                        }
                    ],
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ]
                },
                regionsCheck: {
                    zoneName: [
                        { required: true, message: '请输入住宅片区名称', trigger: 'blur' }
                    ],

                    businessDistrictID: [
                        { required: true, message: '请输入行政区名称', trigger: 'change' }
                    ],
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ]
                },
                streetCheck: {
                    streetName: [
                        { required: true, message: '请输入街道名称', trigger: 'blur' }
                    ],

                    businessDistrictID: [
                        { required: true, message: '请输入行政区名称', trigger: 'change' }
                    ],
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ]
                },
                officeDistrictFormCheck: {
                    officeDistrictName: [
                        { required: true, message: '请输入写字楼战区', trigger: 'blur' }
                    ],
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ]
                },
                shopDistrictCheck: {
                    shopDistrictName: [
                        { required: true, message: '请输入商铺战区', trigger: 'blur' }
                    ],
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ]
                },
                officeZoneCheck: {
                    officeZoneName: [
                        { required: true, message: '请输入写字楼片区名称', trigger: 'blur' }
                    ],
                    officeDistrictID: [
                        { required: true, message: '请输入写字楼战区名称', trigger: 'change' }
                    ],
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ]
                },
                shopZoneCheck: {
                    shopZoneName: [
                        { required: true, message: '请输入商铺片区名称', trigger: 'blur' }
                    ],
                    shopDistrictID: [
                        { required: true, message: '请输入商铺战区名称', trigger: 'change' }
                    ],
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ]
                },
                businessDistrictCheck: {
                    businessDistrictName: [
                        { required: true, message: '请输入住宅战区名称', trigger: 'blur' }
                    ],
                    districtTypes: [
                        { required: true, message: '请输入房源类型名称', trigger: 'change' }
                    ],
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ]
                },
                blockCheck: {
                    districtID: [
                        { required: true, message: '请输入行政区名称', trigger: 'change' }
                    ],
                    latitudes: [
                        { required: true, message: '请输入板块纬度', trigger: 'blur' },
                        {
                            pattern:  new RegExp(/^[+]?((0|[1-8]?[0-9]?)(([.][0-9]{1,6})?)|90(([.][0]{1,6})?))$/,'g'),
                            message: "请输入正确的纬度",
                            trigger: "blur"
                        }
                    ],
                    longitudes: [
                        { required: true, message: '请输入板块经度', trigger: 'blur' },
                        {
                            pattern: new RegExp(/^[+]?(((\d|[1-9]\d|1[0-7]\d|0{1,3})\.\d{0,6})|(\d|[1-9]\d|1[0-7]\d|0{1,3})|180\.0{0,6}|180)$/,'g'),
                            message: "请输入正确的经度",
                            trigger: "blur"
                        }
                    ],
                    gscopeName: [
                        { required: true, message: '请输入板块名称', trigger: 'blur' }
                    ],
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ]
                },
                lineCheck: {
                    lineName: [
                        { required: true, message: '请输入地铁线路名称', trigger: 'blur' }
                    ],
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ]
                },
                stationCheck: {
                    stationName: [
                        { required: true, message: '请输入站点名称', trigger: 'blur' }
                    ],
                    lineID: [
                        { required: true, message: '请输入地铁线路名称', trigger: 'change' }
                    ],
                    districtID: [
                        { required: true, message: '请输入行政区名称', trigger: 'change' }
                    ],
                    gscopeID: [
                        { required: true, message: '请输入板块名称', trigger: 'change' }
                    ],
                    latitudes: [
                        { required: true, message: '请输入纬度', trigger: 'blur' },
                        {
                            pattern:  new RegExp(/^[+]?((0|[1-8]?[0-9]?)(([.][0-9]{1,6})?)|90(([.][0]{1,6})?))$/,'g'),
                            message: "请输入正确的纬度",
                            trigger: "blur"
                        }
                    ],
                    longitudes: [
                        { required: true, message: '请输入经度', trigger: 'blur' },
                        {
                            pattern: new RegExp(/^[+]?(((\d|[1-9]\d|1[0-7]\d|0{1,3})\.\d{0,6})|(\d|[1-9]\d|1[0-7]\d|0{1,3})|180\.0{0,6}|180)$/,'g'),
                            message: "请输入正确的经度",
                            trigger: "blur"
                        }
                    ],
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ]
                },
                storeCheck: {
                    storeName: [
                        { required: true, message: '请输入门店名称', trigger: 'blur' }
                    ],
                    districtID: [
                        { required: true, message: '请输入行政区名称', trigger: 'change' }
                    ],
                    gscopeID: [
                        { required: true, message: '请输入板块名称', trigger: 'change' }
                    ],
                    latitudes: [
                        { required: true, message: '请输入纬度', trigger: 'blur' },
                        {
                            pattern:  new RegExp(/^[+]?((0|[1-8]?[0-9]?)(([.][0-9]{1,6})?)|90(([.][0]{1,6})?))$/,'g'),
                            message: "请输入正确的纬度",
                            trigger: "blur"
                        }
                    ],
                    longitudes: [
                        { required: true, message: '请输入经度', trigger: 'blur' },
                        {
                            pattern: new RegExp(/^[+]?(((\d|[1-9]\d|1[0-7]\d|0{1,3})\.\d{0,6})|(\d|[1-9]\d|1[0-7]\d|0{1,3})|180\.0{0,6}|180)$/,'g'),
                            message: "请输入正确的经度",
                            trigger: "blur"
                        }
                    ],
                    storeAddress: [
                        { required: true, message: '请输入门店地址', trigger: 'blur' }
                    ]
                },
                baseInfoCheck: {
                    sequence: [
                        { required: true, message: '请输入显示排序', trigger: 'blur' }
                    ],
                    itemName: [
                        { required: true, message: '请输入新增字段名', trigger: 'blur' }
                    ]
                }
            }
        },
        mounted() {
            this.searchBusinessDistrictApi();
            this.metroSort();
            getNavigationForAPlus().then(res=>{
                this.menus =res
            });
            // DistrictType 房源类型（行政区类型）
            searchEnumItemByEnumName('DistrictType').then(res=>{
                this.districtTypes =res
            });
        },
        methods: {
            storeSearch() {
                if (this.storeSelectQ == 'md') {
                    // 门店
                    this.storeNameMatch = this.inputStoreContent;
                    this.gScopeNameMatch = '';
                    this.districtNameMatch = '';
                    this.searchStoreApi();
                } else if (this.storeSelectQ == 'bk') {
                    // 板块
                    this.storeNameMatch = '';
                    this.gScopeNameMatch = this.inputStoreContent;
                    this.districtNameMatch = '';
                    this.searchStoreApi();
                } else {
                    // 行政区
                    this.storeNameMatch = '';
                    this.gScopeNameMatch = '';
                    this.districtNameMatch = this.inputStoreContent;
                    this.searchStoreApi();
                }
            },
            //小区楼盘信息下拉使用，只显示20条
            remoteEstateMethod(query) {
                if (query !== '') {
                    let datas = {
                        estateName: query.trim(),
                        pageIndex: 1,
                        pageSize: 20
                    }
                    // 发ajax请求，用以获取数据
                    const url = '/estatemanage/searchEstate';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0){
                                this.estateOptions = data.result.list;
                            } else {
                                this.$message.error(data.message);
                            }
                        }
                    ).catch(
                        response => {
                            alert('请求失败');
                        },
                    );
                } else {
                    this.estateOptions = [];
                }
            },
            searchEnumApi() {
                let datas = {
                    isShow: true
                }
                const url = 'enum/searchEnum';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.enumList = result;
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            searchEnumItemApi() {
                let datas = {
                    isShow: true
                }
                const url = 'enum/searchEnumItem';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        this.enumItemList = result;
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            searchStoreApi() {
                let datas = {
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,
                    districtNameMatch: this.districtNameMatch.trim(),
                    gscopeNameMatch: this.gScopeNameMatch.trim(),
                    storeNameMatch: this.storeNameMatch.trim()
                }
                const url = 'store/searchStore';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableStoreData = data.result.list;
                            this.storeTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            searchStationApi() {
                let datas = {
                    pageIndex: this.stationCurrentPage,
                    pageSize: this.stationPageSize,
                    lineId: this.radioStationValue
                }
                const url = 'station/searchStation';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableStationData = data.result.list;
                            this.stationTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            searchDistrictApi() {
                let datas = {
                    pageIndex: this.districtCurrentPage,
                    pageSize: this.districtPageSize,
                    districtNameMatch: ""
                }
                // 发ajax请求，用以获取数据
                const url = 'district/searchDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableData = data.result.list;
                            this.districtTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            searchBusinessDistrictApi() {
                let datas = {
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,
                    businessDistrictName: ""

                }
                const url = 'businessDistrict/searchBusinessDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableBusinessDistrictData = data.result.list;
                            this.businessDistrictTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            searchLineApi() {
                let datas = {
                    pageIndex: this.lineCurrentPage,
                    pageSize: this.linePageSize,
                }
                // 发ajax请求，用以获取数据
                const url = 'line/searchLinePage';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableLineData = data.result.list;
                            this.lineTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            searchRegionsApi() {
                this.getAllBusinessDistrict();
                let datas = {
                    pageIndex: this.regionsCurrentPage,
                    pageSize: this.regionsPageSize,
                    zoneNameMatch: this.zoneNameMatch.trim(),
                    districtNameMatch: this.districtNameMatch.trim()
                }
                // 发ajax请求，用以获取数据
                const url = 'regions/searchBusinessZone';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableRegionsData = data.result.list;
                            this.regionsTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            searchStreetApi() {
                this.getAllBusinessDistrict();
                let datas = {
                    pageIndex: this.streetCurrentPage,
                    pageSize: this.streetPageSize,
                    streetNameMatch: this.streetNameMatch.trim(),
                    districtNameMatch: this.districtNameMatch.trim()//住宅战区，上海叫城区
                }
                // 发ajax请求，用以获取数据
                const url = 'street/list';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableStreetData = data.result.list;
                            this.streetTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            blockSearch() {
                if (this.blockSelectQ == 'bk') {
                    this.gScopeNameMatch = this.inputBlockContent;
                    this.districtNameMatch = '';
                    this.blockCurrentPage = 1;
                    this.searchBlockApi();
                } else {
                    this.gScopeNameMatch = '';
                    this.districtNameMatch = this.inputBlockContent;
                    this.blockCurrentPage = 1;
                    this.searchBlockApi();
                }
            },
            searchBlockApi() {
                let datas = {
                    districtNameMatch: this.districtNameMatch.trim(),
                    gscopeNameMatch: this.gScopeNameMatch.trim(),
                    pageIndex: this.blockCurrentPage,
                    pageSize: this.blockPageSize
                }
                const url = 'block/searchGScope';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableBlockData = data.result.list;
                            this.blockTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            searchOfficeDistrictApi() {
                let datas = {
                    pageIndex: this.officeDistrictCurrentPage,
                    pageSize: this.officeDistrictPageSize,
                    officeDistrictNameMatch: ""
                }
                // 发ajax请求，用以获取数据
                const url = 'officeDistrict/searchOfficeDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableOfficeDistrictData = data.result.list;
                            this.officeDistrictTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },

            searchShopDistrictApi() {
                let datas = {
                    pageIndex: this.shopDistrictCurrentPage,
                    pageSize: this.shopDistrictPageSize,
                    shopDistrictNameMatch: ""
                }
                // 发ajax请求，用以获取数据
                const url = 'shopDistrict/searchShopDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableShopDistrictData = data.result.list;
                            this.shopDistrictTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },

            searchOfficeZoneApi() {
                let datas = {
                    pageIndex: this.officeZoneCurrentPage,
                    pageSize: this.officeZonePageSize,
                    officeZoneNameMatch: this.officeZoneNameMatch.trim(),
                    officeDistrictNameMatch: this.officeDistrictNameMatch.trim()
                }
                // 发ajax请求，用以获取数据
                const url = 'officeZone/searchOfficeZonePage';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableOfficeZoneData = data.result.list;
                            this.officeZoneTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            searchShopZoneApi() {
                let datas = {
                    pageIndex: this.shopZoneCurrentPage,
                    pageSize: this.shopZonePageSize,
                    shopZoneNameMatch: this.shopZoneNameMatch.trim(),
                    shopDistrictNameMatch: this.shopDistrictNameMatch.trim()
                }
                // 发ajax请求，用以获取数据
                const url = 'shopZone/searchShopZonePage';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0 ) {
                            this.tableShopZoneData = data.result.list;
                            this.shopZoneTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },

            // size-change	pageSize 改变时会触发	每页条数size
            handleSizeChange: function (size) {
                this.districtPageSize = size
                this.searchDistrictApi();
            },
            // current-change	currentPage 改变时会触发	当前页currentPage
            handleCurrentChange: function (currentPage) {
                this.districtCurrentPage = currentPage;
                this.districtToCurrentPage = currentPage;
                this.searchDistrictApi();
            },
            businessDistrictSizeChange: function (size) {
                this.pageSize = size
                this.searchBusinessDistrictApi();
            },
            businessDistrictCurrentChange: function (currentPage) {
                this.currentPage = currentPage;
                this.toCurrentPage= currentPage;
                this.searchBusinessDistrictApi();
            },
            /**
             * 住宅片区每页显示行数切换
             * @param size
             */
            redionsSizeChange: function (size) {
                this.regionsPageSize = size
                this.searchRegionsApi();
            },
            streetSizeChange: function (size) {
                this.streetPageSize = size
                this.searchStreetApi();
            },
            /**
             * 住宅片区分页切换
             * @param currentPage
             */
            redionsCurrentChange: function (currentPage) {
                this.regionsCurrentPage = currentPage;
                this.regionsToCurrentPage = currentPage;
                this.searchRegionsApi();
            },
            streetCurrentChange: function (currentPage) {
                this.streetCurrentPage = currentPage;
                this.streetToCurrentPage = currentPage;
                this.searchStreetApi();
            },

            officeDistrictSizeChange: function (size) {
                this.officeDistrictPageSize = size
                this.searchOfficeDistrictApi();
            },
            officeDistrictCurrentChange: function (currentPage) {
                this.officeDistrictCurrentPage = currentPage;
                this.officeDistrictToCurrentPage = currentPage;
                this.searchOfficeDistrictApi();
            },
            /**
             * 写字楼片区每页显示行数切换
             * @param currentPage
             */

            officeZoneCurrentChange: function (currentPage) {
                this.officeZoneCurrentPage = currentPage
                this.searchOfficeZoneApi();
            },
            /**
             * 写字楼片区分页切换
             * @param currentPage
             */
            officeZoneSizeChange: function (size) {
                this.officeZonePageSize = size
                this.searchOfficeZoneApi();
            },

            shopDistrictSizeChange: function (size) {
                this.shopDistrictPageSize = size
                this.searchShopDistrictApi();
            },
            shopDistrictCurrentChange: function (currentPage) {
                this.shopDistrictCurrentPage = currentPage
                this.searchShopDistrictApi();
            },
            /**
             * 工商铺片区分页切换
             * @param size
             */
            shopZoneSizeChange: function (size) {
                this.shopZonePageSize = size
                this.searchShopZoneApi();
            },
            shopZoneCurrentChange: function (currentPage) {
                this.shopZoneCurrentPage = currentPage;
                this.shopZoneToCurrentPage = currentPage;
                this.searchShopZoneApi();
            },
            blockSizeChange: function (size) {
                this.blockPageSize = size
                this.searchBlockApi();
            },
            blockCurrentChange: function (currentPage) {
                this.blockCurrentPage = currentPage;
                this.blockToCurrentPage = currentPage;
                this.searchBlockApi();
            },
            lineSizeChange: function (size) {
                this.linePageSize = size
                this.searchLineApi();
            },
            lineCurrentChange: function (currentPage) {
                this.lineCurrentPage = currentPage;
                this.lineToCurrentPage = currentPage;
                this.searchLineApi();
            },
            stationSizeChange: function (size) {
                this.stationPageSize = size
                this.searchStationApi();
            },
            stationCurrentChange: function (currentPage) {
                this.stationCurrentPage = currentPage;
                this.stationToCurrentPage = currentPage;
                this.searchStationApi();
            },
            storeSizeChange: function (size) {
                this.pageSize = size
                this.searchStoreApi();
            },
            storeCurrentChange: function (currentPage) {
                this.currentPage = currentPage;
                this.toCurrentPage = currentPage;
                this.searchStoreApi();
            },
            // 官网显示格式化显示
            showInWebFormat(row) {
                return row.showInWeb == true ? "是" : "否";
            },
            reload() {
                window.location.reload();
            },
            // 显示排序
            metroSort() {
                let sequences = [];
                for (let i = 1; i <= 50; i++) {
                    sequences.push({'value': i, 'label': i})
                }
                this.sequenceOptions = sequences;
            },
            getAllOfficeDistrict() {
                let datas = {
                    officeDistrictNameMatch: ''
                }
                const url = 'officeDistrict/getAllOfficeDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.officeDistrictOptions = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            getAllLines() {
                let datas = {

                }
                const url = 'line/searchLine';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.lineOptions = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            getAllShopDistrict() {
                let datas = {
                    shopDistrictNameMatch: ''
                }
                const url = 'shopDistrict/getAllShopDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.shopDistrictOptions = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            getAllDistrict() {
                let datas = {
                    districtNameMatch: ''
                }
                const url = 'district/getAllDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.districtOptions = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            getAllBusinessDistrict() {
                let datas = {
                    businessDistrictName: ''
                }
                const url = 'district/getAllBusinessDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.districtDistrictOptions = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            getGScopeByDistrictId:function(districtId) {
                if (districtId == '') {
                    return this.gScopeOptions = []
                }
                let datas = {
                    districtID: districtId
                }
                const url = 'block/getGScopeByDistrictId';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.stationForm.gscopeID = '';
                            this.gScopeOptions = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },

            addOfficeDistrictFormVisible:function () {
                this.officeDistrictForm = {
                    officeDistrictID: '',
                    sequence: '1'
                };
                this.officeDistrictFormVisible = true;
            },
            addOfficeZoneFormVisible:function () {
                this.officeZoneForm = {
                    officeZoneID: '',
                    sequence: '1'
                };
                this.addFormOfficeZone = true;
            },
            addShopZoneFormVisible:function () {
                this.shopZoneForm = {
                    shopZoneID: '',
                    sequence: '1'
                };
                this.shopZoneFormVisible = true;
            },
            addShopDistrictFormVisible:function () {
                this.shopDistrictForm = {
                    shopDistrictID: '',
                    sequence: '1'
                };
                this.shopDistrictFormVisible = true;
            },
            addDistrictFormVisible:function () {
                this.districtForm = {
                    districtID: '',
                    showInWeb: false,
                    sequence: '1'
                };
                this.districtFormVisible = true;
            },
            addBusinessDistrictFormVisible:function () {
                this.businessDistrictForm = {
                    businessDistrictID: '',
                    districtTypes: [],
                    sequence: '1'
                };
                this.businessDistrictFormVisible = true;
            },
            addLineFormVisible:function () {
                this.lineForm = {
                    lineID: '',
                    sequence: 1
                };
                this.lineFormVisible = true;
            },
            addStationFormVisible:function () {
                this.stationForm = {
                    stationID: '',
                    lineID: '',
                    districtID: '',
                    gscopeID: '',
                    sequence: 1
                };
                this.stationFormVisible= true;
            },
            addStoreFormVisible:function () {
                this.storeForm = {
                    storeID: '',
                    storeName: '',
                    storeTEL: '',
                    longitudes: '',
                    latitudes: '',
                    storeAddress: '',
                    storeInfo: '',
                    storeHonor: '',
                    status: '',
                    districtID: '',
                    districtName: '',
                    storeHonorString: '',
                    estateIds: []
                };
                this.storeFormVisible= true;
            },
            addBaseInfoInfoVisible: function (item) {
                this.baseInfoForms = [{
                    enumID: item.enumID,
                    enumName: item.enumName,
                    isShow: item.isShow,
                    itemID: '',
                    itemName: '',
                    itemValue: '',
                    sequence: '',
                    enumDescription: item.enumDescription
                }],
                this.addBaseInfoFormVisible= true;
            },
            addBaseInfoClose: function () {
                this.$refs['addBaseInfoRef'].forEach((baseInfo,index)=>{
                    baseInfo.resetFields()
                })
            },
            editBaseInfoClose: function () {
                this.$refs['editBaseInfoRef'].forEach((baseInfo,index)=>{
                    baseInfo.resetFields()
                })
            },
            addRegionsFormVisible:function () {
                this.regionsForm = {
                    businessDistrictID: '',
                    zoneID: '',
                    sequence: '1',
                    mapPoints:''
                };
                this.addFormRegions = true;
            },
            addStreetFormVisible:function () {
                this.streetForm = {
                    businessDistrictID:'',
                    streetID:'',
                    sequence:'',
                    mapPoints:''
                };
                this.addFormStreet = true;
            },
            addBlockFormVisible:function () {
                this.blockForm = {
                    gscopeID: '',
                    districtID: '',
                    showInWeb: false,
                    sequence: 1
                };
                this.blockFormVisible = true;
            },
            seeStoreDetail(storeId) {
                this.seeStoreDetailVisible = true;
                let datas = {
                    storeId: storeId
                }
                const url = 'store/getStoreById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            let esName = '';
                            let houseList = data.result.houseList;
                            if(houseList.length > 0) {
                                for (let i = 0; i < houseList.length; i++) {
                                    esName += houseList[i].estateName + "　";
                                }
                            }
                            this.storeForm = data.result
                            this.storeForm.statusString = data.result.status == "0" ? "营运" : data.result.status == "1" ? "休眠" : data.result.status == "2" ? "撤铺" : "";
                            this.storeForm.centaBoxSwitchString = data.result.centaBoxSwitch ? "是" : "否";
                            this.storeForm.houseListString = esName;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            // 删除方法
            deleteStation:function () {
                let currentSelect = this.$refs.stationTable.selection;
                let stations = [];
                if (currentSelect.length == 0) {
                    return this.$message({type: 'warning',message: '请选择需要删除的数据！'});
                }
                for(let i in currentSelect){
                    stations.push(currentSelect[i].stationID);
                }
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        stationIdList: stations
                    }
                    const url = 'station/batchDeleteStation';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.result > 0) {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchStationApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            deleteLine:function (lineID) {
                // let currentSelect = this.$refs.lineTable.selection;
                let lines = [];
                /*if (currentSelect.length == 0) {
                    return this.$message({type: 'warning',message: '请选择需要删除的数据！'});
                }
                for(let i in currentSelect){
                    lines.push(lineID);
                }*/
                lines.push(lineID);
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        lineIdList: lines
                    }
                    // 发ajax请求，用以获取数据
                    const url = 'line/batchDeleteLine';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0) {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchLineApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            deleteBlock(gScopeId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        gscopeId: gScopeId
                    }
                    // 发ajax请求，用以获取数据
                    const url = 'block/deleteGScopeById';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0) {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchBlockApi()
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            deleteStore: function (storeId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        storeId: storeId
                    }
                    const url = 'store/deleteStore';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result > 0) {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchStoreApi()
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            deleteDistrict: function (districtId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        districtId: districtId
                    }
                    // 发ajax请求，用以获取数据
                    const url = 'district/deleteDistrictById';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == "1") {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchDistrictApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            deleteRegionsApi(zoneId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        zoneId: zoneId
                    }
                    const url = 'regions/deleteBusinessZone';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == "1") {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchRegionsApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            deleteStreetApi(streetId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        streetId: streetId
                    }
                    const url = '/street/delete"';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == "1") {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchStreetApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            deleteBusinessDistrict(businessDistrictId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        businessDistrictId: businessDistrictId
                    }
                    // 发ajax请求，用以获取数据
                    const url = 'businessDistrict/deleteBusinessDistrict';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == "1") {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchBusinessDistrictApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            deleteOfficeDistrict(officeDistrictId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        officeDistrictId: officeDistrictId
                    }
                    // 发ajax请求，用以获取数据
                    const url = 'officeDistrict/deleteOfficeDistrict';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == "1") {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchOfficeDistrictApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            deleteShopDistrict(shopDistrictId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        shopDistrictId: shopDistrictId
                    }
                    // 发ajax请求，用以获取数据
                    const url = 'shopDistrict/deleteShopDistrict';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == "1") {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchShopDistrictApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );
                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            deleteOfficeZone(officeZoneId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        officeZoneID: officeZoneId
                    }
                    const url = 'officeZone/deleteOfficeZone';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == "1") {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchOfficeZoneApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            deleteShopZone(shopZoneId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        shopZoneId: shopZoneId
                    }
                    const url = 'shopZone/deleteShopZone';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == "1") {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchShopZoneApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );
                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            // 编辑查询方法
            editOfficeDistrict: function (officeDistrictId) {
                if (officeDistrictId == '') {
                    return this.$message({type: 'warning',message: '编号ID为空，请检查数据！'});
                }
                this.officeDistrictFormVisible = true;
                let datas = {
                    officeDistrictId: officeDistrictId
                }
                const url = 'officeDistrict/getOfficeDistrictById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.officeDistrictForm = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            editShopDistrict: function (shopDistrictId) {
                if (shopDistrictId == '') {
                    return this.$message({type: 'warning',message: '编号ID为空，请检查数据！'});
                }
                this.shopDistrictFormVisible = true;
                let datas = {
                    shopDistrictId: shopDistrictId
                }
                const url = 'shopDistrict/getShopDistrictById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.shopDistrictForm = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },

            editOfficeZone: function (officeZoneId) {
                if (officeZoneId == '') {
                    return this.$message({type: 'warning',message: '编号ID为空，请检查数据！'});
                }
                this.addFormOfficeZone = true;
                let datas = {
                    officeZoneId: officeZoneId
                }
                const url = 'officeZone/getOfficeZoneById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.officeZoneForm = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            editShopZone: function (shopZoneId) {
                if (shopZoneId == '') {
                    return this.$message({type: 'warning',message: '编号ID为空，请检查数据！'});
                }
                this.shopZoneFormVisible = true;
                let datas = {
                    shopZoneId: shopZoneId
                }
                const url = 'shopZone/getShopZoneById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.shopZoneForm = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            editRegions: function (zoneId) {
                if (zoneId == '') {
                    return this.$message({type: 'warning',message: '编号ID为空，请检查数据！'});
                }
                this.addFormRegions = true;
                let datas = {
                    zoneId: zoneId
                }
                const url = 'regions/getBusinessZoneById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.regionsForm = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            editStreet: function (zoneId) {
                if (streetId == '') {
                    return this.$message({type: 'warning',message: '编号ID为空，请检查数据！'});
                }
                this.addFormStreet = true;
                let datas = {
                    streetId: streetId
                }
                const url = 'street/detail';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.streetForm = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            editBusinessDistrict: function (businessDistrictId) {
                if (businessDistrictId == '') {
                    return this.$message({type: 'warning',message: '编号ID为空，请检查数据！'});
                }
                this.businessDistrictFormVisible = true;
                let datas = {
                    businessDistrictId: businessDistrictId
                }
                const url = 'businessDistrict/getBusinessDistrictById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.businessDistrictForm = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            editBaseInfoInfo: function (enumId) {
                if (enumId == '') {
                    return this.$message({type: 'warning',message: '编号ID为空，请检查数据！'});
                }
                let datas = {
                    enumId: enumId,
                    isShow: true
                }
                const url = 'enum/searchEnumItem';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            if (data.result.length == 0) {
                                return this.$message({type: 'warning',message: '请检查数据，为空不能编辑！'});
                            }
                            this.editBaseInfoFormVisible = true;
                            this.baseInfoForms = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            editStore(storeId) {
                this.storeFormVisible = true;
                let datas = {
                    storeId: storeId
                }
                const url = 'store/getStoreById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.storeForm = data.result;
                            this.estateOptions = data.result.houseList;
                            this.getGScopeByDistrictId(this.storeForm.districtID);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            editLine: function (lineId) {
                /*let currentSelect = this.$refs.lineTable.selection;
                if (currentSelect.length == 0) {
                    return this.$message({type: 'warning',message: '请勾选一条数据！'});
                }
                if (currentSelect.length > 1) {
                    return this.$message({type: 'warning',message: '每次只能编辑一条数据！'});
                }
                let lineId = currentSelect[0].lineID;*/
                this.lineFormVisible = true;
                let datas = {
                    lineId: lineId
                }
                // 发ajax请求，用以获取数据
                const url = 'line/getLineById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.lineForm = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            editStation: function () {
                let currentSelect = this.$refs.stationTable.selection;
                if (currentSelect.length == 0) {
                    return this.$message({type: 'warning',message: '请勾选一条数据！'});
                }
                if (currentSelect.length > 1) {
                    return this.$message({type: 'warning',message: '每次只能编辑一条数据！'});
                }
                let stationId = currentSelect[0].stationID;
                this.stationFormVisible = true;
                let datas = {
                    stationId: stationId
                }
                const url = 'station/getStationById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.stationForm = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            editDistrict: function (districtId) {
                if (districtId == '') {
                    return this.$message({type: 'warning',message: '编号ID为空，请检查数据！'});
                }
                this.districtFormVisible = true;
                let datas = {
                    districtId: districtId
                }
                // 发ajax请求，用以获取数据
                const url = 'district/getDisInfoById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.districtForm = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            editBlock: function (gScopeId, type) {
                if (gScopeId == '') {
                    return this.$message({type: 'warning',message: '编号ID为空，请检查数据！'});
                }
                if (type == 1) {
                    // 查看详情页
                    this.blockDetail = true;
                } else {
                    // 编辑页
                    this.blockFormVisible = true;
                }
                let datas = {
                    gscopeId: gScopeId
                }
                // 发ajax请求，用以获取数据
                const url = 'block/getGScopeById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.blockForm = data.result;
                            this.blockForm.showInWebString = data.result.showInWeb ? '是' : '否';
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            // 新增修改方法
            saveOrUpdateStationApi(formName) {
                this.$refs.stationForm.validate((valid) => {
                    if (valid) {
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                stationID: formName.stationID,
                                stationName: formName.stationName,
                                districtID: formName.districtID,
                                gscopeID: formName.gscopeID,
                                latitudes: formName.latitudes,
                                lineID: formName.lineID,
                                longitudes: formName.longitudes,
                                sequence: formName.sequence,
                                updateTime: updateTime
                            }
                        }
                        let stationID = datas.model.stationID;
                        this.$confirm(stationID != ''?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.stationFormVisible = false;
                            const url = stationID != '' ? 'station/updateStation' : 'station/addStation';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (stationID != '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchStationApi();
                                            }
                                        });

                                    } else if (stationID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchStationApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }

                });
            },
            saveOrUpdateLineApi(formName) {
                this.$refs.lineForm.validate((valid) => {
                    if (valid) {
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                lineID: formName.lineID,
                                cityID: formName.cityID,
                                lineName: formName.lineName,
                                sequence: formName.sequence,
                                updateTime: updateTime
                            }
                        }
                        this.$confirm(datas.model.lineID != ''?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.lineFormVisible = false;
                            const url = datas.model.lineID != '' ? 'line/updateLine' : 'line/addLine';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (datas.model.lineID != '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchLineApi();
                                            }
                                        });
                                    } else if (datas.model.lineID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchLineApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }

                });
            },
            saveOrUpdateBlockApi(formName) {
                this.$refs.blockForm.validate((valid) => {
                    if (valid) {
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                districtID: formName.districtID,
                                districtName: formName.districtName,
                                gscopeID: formName.gscopeID,
                                gscopeName: formName.gscopeName,
                                latitudes: formName.latitudes,
                                longitudes: formName.longitudes,
                                sequence: formName.sequence,
                                showInWeb: formName.showInWeb,
                                updateTime: updateTime
                            }
                        }
                        this.$confirm(datas.model.gscopeID != ''?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.blockFormVisible = false;
                            const url = datas.model.gscopeID != '' ? 'block/updateGScope' : 'block/addGScope';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (datas.model.gscopeID != '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchBlockApi();
                                            }
                                        });
                                    } else if (datas.model.gscopeID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchBlockApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }

                });
            },
            saveOrUpdateBusinessDistrictApi(formName) {
                this.$refs.businessDistrictForm.validate((valid) => {
                    if (valid) {
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                businessDistrictID: formName.businessDistrictID,
                                cityID: formName.cityID,
                                businessDistrictName: formName.businessDistrictName,
                                districtTypes: formName.districtTypes,
                                sequence: formName.sequence,
                                updateTime: updateTime
                            }
                        }
                        this.$confirm(datas.model.businessDistrictID != ''?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.businessDistrictFormVisible = false;
                            const url = datas.model.businessDistrictID != '' ? 'businessDistrict/updateBusinessDistrict' : 'businessDistrict/addBusinessDistrict';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (datas.model.businessDistrictID != '' && data.result == 1) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchBusinessDistrictApi();
                                            }
                                        });
                                    } else if (datas.model.businessDistrictID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchBusinessDistrictApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }

                });
            },
            saveOrUpdateDistrictApi(formName) {
                this.$refs.districtForm.validate((valid) => {
                    if (valid) {
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                districtID: formName.districtID,
                                districtName: formName.districtName,
                                latitudes: formName.latitudes,
                                longitudes: formName.longitudes,
                                sequence: formName.sequence,
                                cityID: formName.cityID,
                                showInWeb: formName.showInWeb,
                                updateTime: updateTime
                            }
                        }
                        this.$confirm(datas.model.districtID != ''?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.districtFormVisible = false;
                            const url = datas.model.districtID != '' ? 'district/updateDistrict' : 'district/addDistrict';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (datas.model.districtID != '' && data.result == 1) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchDistrictApi();
                                            }
                                        });
                                    } else if (datas.model.districtID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchDistrictApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }

                });
            },
            saveOrUpdateStoreApi(formName) {
                this.$refs.storeForm.validate((valid) => {
                    if (valid) {
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                storeID: formName.storeID,
                                storeInfo: formName.storeInfo,
                                storeName: formName.storeName,
                                cityID: formName.cityID,
                                centaBoxSwitch: formName.centaBoxSwitch,
                                storeImgPath: formName.storeImgPath,
                                storeNameFullPY: formName.storeNameFullPY,
                                storeTEL: formName.storeTEL,
                                status: formName.status,
                                storeAddress: formName.storeAddress,
                                storeHonor: formName.storeHonor,
                                stationID: formName.stationID,
                                stationName: formName.stationName,
                                districtID: formName.districtID,
                                gscopeID: formName.gscopeID,
                                latitudes: formName.latitudes,
                                longitudes: formName.longitudes,
                                estateIds: formName.estateIds,
                                updateTime: updateTime
                            }
                        }
                        this.$confirm(datas.model.storeID != ''?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.storeFormVisible = false;
                            const url = datas.model.storeID != '' ? 'store/updateStore' : 'store/addStore';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (datas.model.storeID != '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchStoreApi();
                                            }
                                        });
                                    } else if (datas.model.storeID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchStoreApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }

                });
            },
            saveOrUpdateBaseInfoApi(formNames, isAdd) {
                let datas, isValidate = false;
                formNames.forEach((formName,index)=>{
                    if (formName.itemName == '' || formName.sequence == '') {
                        isValidate = true;
                    }
                })
                if (isValidate) {
                    this.$message.error('新增字段名和显示排序不允许为空！');
                    return false;
                }
                if (isAdd) {
                    datas = {
                        list: formNames
                    }
                } else {
                    let updateTime = getNowFormatTime();
                    formNames.forEach((enumItem,index,formName)=>{
                        formName[index].updateTime = updateTime;
                    });
                    datas = {
                        enumID: formNames[0].enumID,
                        itemIdList: this.itemIdList , //需要删除的枚举项id列表
                        enumItemList: formNames
                    }
                }
                this.$confirm(isAdd == false ?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    if (isAdd) {
                        this.addBaseInfoFormVisible = false
                    } else {
                        this.editBaseInfoFormVisible = false
                    }
                    const url = isAdd == false ? 'enum/batchDeleteAndUpdateEnumItem' : 'enum/batchAddEnumItem';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (isAdd == false && data.resultNo == 0) {
                                this.$message({
                                    type: 'success',
                                    message: '修改成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchEnumApi();
                                        this.searchEnumItemApi();
                                    }
                                });
                            } else if (isAdd && data.resultNo == 0) {
                                this.$message({
                                    type: 'success',
                                    message: '保存成功!',
                                    duration: 800,
                                    onClose:()=>{
                                        this.searchEnumApi();
                                        this.searchEnumItemApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            alert('请求失败');
                        },
                    )
                })
            },
            saveOrUpdateRegionsApi(formName) {
                this.$refs.regionsForm.validate((valid) => {
                    if (valid) {
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                zoneID: formName.zoneID,
                                businessDistrictID: formName.businessDistrictID,
                                sequence: formName.sequence,
                                zoneName: formName.zoneName,
                                mapPoints:formName.mapPoints,
                                cityID: formName.cityID,
                                updateTime: updateTime
                            }
                        }
                        this.$confirm(datas.model.zoneID != '' ?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.addFormRegions = false;
                            const url = datas.model.zoneID != '' ? 'regions/updateBusinessZone' : 'regions/addBusinessZone';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (datas.model.zoneID != '' && data.result == 1) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchRegionsApi();
                                            }
                                        });
                                    } else if (datas.model.zoneID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchRegionsApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }

                });
            },
            saveOrUpdateStreetApi(formName) {
                this.$refs.streetForm.validate((valid) => {
                    if (valid) {
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                streetID: formName.streetID,
                                businessDistrictID: formName.businessDistrictID,
                                sequence: formName.sequence,
                                streetName: formName.streetName,
                                mapPoints:formName.mapPoints,
                                //cityID: formName.cityID,
                                updateTime: updateTime
                            }
                        }
                        this.$confirm(datas.model.streetID != '' ?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.addFormStreet = false;
                            const url = datas.model.streetID != '' ? 'street/update' : 'street/add';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (datas.model.streetID != '' && data.result == 1) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchStreetApi();
                                            }
                                        });
                                    } else if (datas.model.streetID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchStreetApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }

                });
            },
            saveOrUpdateOfficeZoneApi(formName) {
                this.$refs.officeZoneForm.validate((valid) => {
                    if (valid) {
                        this.addFormOfficeZone = false;
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                officeZoneID: formName.officeZoneID,
                                officeDistrictID: formName.officeDistrictID,
                                sequence: formName.sequence,
                                officeZoneName: formName.officeZoneName,
                                cityID: formName.cityID,
                                updateTime: updateTime
                            }
                        }
                        this.$confirm(datas.model.officeZoneID != '' ?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            const url = datas.model.officeZoneID != '' ? 'officeZone/updateOfficeZone' : 'officeZone/addOfficeZone';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (datas.model.officeZoneID != '' && data.result == 1) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchOfficeZoneApi();
                                            }
                                        });
                                    } else if (datas.model.officeZoneID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchOfficeZoneApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }

                });
            },
            saveOrUpdateShopZoneApi(formName) {
                this.$refs.shopZoneForm.validate((valid) => {
                    if (valid) {
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                shopZoneID: formName.shopZoneID,
                                shopDistrictID: formName.shopDistrictID,
                                sequence: formName.sequence,
                                shopZoneName: formName.shopZoneName,
                                cityID: formName.cityID,
                                updateTime: updateTime
                            }
                        }
                        this.$confirm(datas.model.shopZoneID != '' ?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.shopZoneFormVisible = false;
                            const url = datas.model.shopZoneID != '' ? 'shopZone/updateShopZone' : 'shopZone/addShopZone';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (datas.model.shopZoneID != '' && data.result == 1) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchShopZoneApi();
                                            }
                                        });
                                    } else if (datas.model.shopZoneID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchShopZoneApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }

                });
            },
            saveOrUpdateOfficeDistrictApi(formName) {
                this.$refs.officeDistrictForm.validate((valid) => {
                    if (valid) {
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                officeDistrictID: formName.officeDistrictID,
                                officeDistrictName: formName.officeDistrictName,
                                sequence: formName.sequence,
                                cityID: formName.cityID,
                                updateTime: updateTime
                            }
                        }
                        this.$confirm(datas.model.officeDistrictID != '' ?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.officeDistrictFormVisible = false;
                            const url = datas.model.officeDistrictID != '' ? 'officeDistrict/updateOfficeDistrict' : 'officeDistrict/addOfficeDistrict';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (datas.model.officeDistrictID != '' && data.result == 1) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchOfficeDistrictApi();
                                            }
                                        });
                                    } else if (datas.model.officeDistrictID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchOfficeDistrictApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }
                });
            },
            saveOrUpdateShopDistrictApi(formName) {
                this.$refs.shopDistrictForm.validate((valid) => {
                    if (valid) {
                        let updateTime = getNowFormatTime();
                        let datas = {
                            model: {
                                shopDistrictID: formName.shopDistrictID,
                                shopDistrictName: formName.shopDistrictName,
                                sequence: formName.sequence,
                                cityID: formName.cityID,
                                updateTime: updateTime
                            }
                        }
                        this.$confirm(datas.model.shopDistrictID != '' ?'确定要修改当前信息吗?':'确定要新增当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.shopDistrictFormVisible = false;
                            const url = datas.model.shopDistrictID != '' ? 'shopDistrict/updateShopDistrict' : 'shopDistrict/addShopDistrict';
                            axios.post(url, datas).then(
                                response => {
                                    const data = response.data;
                                    if (datas.model.shopDistrictID != '' && data.result == 1) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchShopDistrictApi();
                                            }
                                        });
                                    } else if (datas.model.shopDistrictID == '' && data.resultNo == 0) {
                                        this.$message({
                                            type: 'success',
                                            message: '保存成功!',
                                            duration: 800,
                                            onClose:()=>{
                                                this.searchShopDistrictApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    alert('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }
                });
            },
            handleClick(tab, event) {
                this.activeName = tab.name;
                switch (this.activeName) {
                    case 'businessDistrict':
                        // DistrictType 房源类型（行政区类型）
                        searchEnumItemByEnumName('DistrictType').then(res=>{
                            this.districtTypes =res
                        });
                        this.searchBusinessDistrictApi();
                        break;
                    case 'regions':
                        this.getAllBusinessDistrict();
                        this.searchRegionsApi();
                        break;
                    case 'street':
                        this.getAllBusinessDistrict();
                        this.searchStreetApi();
                        break;
                    case 'officeDistrict':
                        this.searchOfficeDistrictApi();
                        break;
                    case 'officeZone':
                        this.getAllOfficeDistrict();
                        this.searchOfficeZoneApi();
                        break;
                    case 'shopDistrict':
                        this.searchShopDistrictApi();
                        break;
                    case 'shopZone':
                        this.getAllShopDistrict();
                        this.searchShopZoneApi();
                        break;
                    case 'district':
                        this.searchDistrictApi();
                        break;
                    case 'block':
                        this.getAllDistrict();
                        this.searchBlockApi();
                        break;
                    case 'line':
                        this.searchLineApi();
                        break;
                    case 'station':
                        this.radioStationValue = '0';
                        this.getAllDistrict();
                        this.getAllLines();
                        this.searchStationApi();
                        break;
                    case 'store':
                        this.searchStoreApi();
                        break;
                    case 'baseinfo':
                        this.searchEnumApi();
                        this.searchEnumItemApi();
                        break;
                }
            },

            regionsSearch() {
                if (this.regionsSelectQ == 'dlPq') {
                    this.zoneNameMatch = this.inputRegionsContent;
                    this.districtNameMatch = '';
                    this.regionsCurrentPage = 1;
                    this.searchRegionsApi();
                } else {
                    this.districtNameMatch = this.inputRegionsContent;
                    this.zoneNameMatch = '';
                    this.regionsCurrentPage = 1;
                    this.searchRegionsApi();
                }
            },
            streetSearch() {
                if (this.streetSelectQ == 'jd') {
                    this.streetNameMatch = this.inputStreetContent;
                    this.districtNameMatch = '';
                    this.streetCurrentPage = 1;
                    this.searchStreetApi();
                } else {
                    this.districtNameMatch = this.inputStreetContent;
                    this.streetNameMatch = '';
                    this.streetCurrentPage = 1;
                    this.searchStreetApi();
                }
            },

            officeZoneSearch() {
                if (this.officeZoneSelectQ == 'xzlPq') {
                    this.officeZoneNameMatch = this.inputOfficeZoneContent;
                    this.officeDistrictNameMatch = '';
                    this.officeZoneCurrentPage = 1;
                    this.searchOfficeZoneApi();
                } else {
                    this.officeDistrictNameMatch = this.inputOfficeZoneContent;
                    this.officeZoneNameMatch = '';
                    this.officeZoneCurrentPage = 1;
                    this.searchOfficeZoneApi();
                }
            },

            shopZoneSearch() {
                if (this.shopZoneSelectQ == 'gspPq') {
                    this.shopZoneNameMatch = this.inputShopZoneContent;
                    this.shopDistrictNameMatch = '';
                    this.shopZoneCurrentPage = 1;
                    this.searchShopZoneApi();
                } else {
                    this.shopDistrictNameMatch = this.inputShopZoneContent;
                    this.shopZoneNameMatch = '';
                    this.shopZoneCurrentPage = 1;
                    this.searchShopZoneApi();
                }
            },

            radioStationChange(val) {
                console.log('radioStationChange:'+ val)
                this.radioStationValue = val;
                // 页码置为1，否则线路切换查询时，会以之前的页码进行查询
                this.stationCurrentPage= 1;
                this.searchStationApi();
            },

            hoverEven(data) {
                this.pickedIndex = data;
            },

            editBaseInfoCancel() {
                this.itemIdList = [];
                this.editBaseInfoFormVisible = false;
            },
            removeBaseInfoFormItem(item) {
                let index = this.baseInfoForms.indexOf(item)
                if (index !== -1) {
                    this.baseInfoForms.splice(index, 1)
                }
                this.itemIdList.push(item.itemID);
            },
            addBaseInfoFormItem(baseInfoForm) {
                this.baseInfoForms.push({
                    enumID: baseInfoForm.enumID,
                    enumName: baseInfoForm.enumName,
                    isShow: baseInfoForm.isShow,
                    itemID: '',
                    itemName: '',
                    itemValue: '',
                    sequence: '',
                    enumDescription: baseInfoForm.enumDescription
                });
            },
            userLogout() {
                userLogout();
            },
            jumpUrl(navigationName, domainName, menuUrl) {
                if(navigationName != '楼盘字典') {
                    // 跳转
                    window.location.href = domainName+menuUrl
                } else {
                    // 跳转
                    window.location.href = menuUrl
                }
            },

            // 住宅战区页码change事件
            toCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.businessDistrictTotal/this.pageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.toCurrentPage > maxPage){
                    this.toCurrentPage =  maxPage;
                }
            },
            // 住宅片区区页码change事件
            regionsToCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.regionsTotal/this.regionsPageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.regionsToCurrentPage > maxPage){
                    this.regionsToCurrentPage =  maxPage;
                }
            },
            streetToCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.streetTotal/this.streetPageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.streetToCurrentPage > maxPage){
                    this.streetToCurrentPage =  maxPage;
                }
            },

            // 写字楼战区页码change事件
            officeDistrictToCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.officeDistrictTotal/this.officeDistrictPageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.officeDistrictToCurrentPage > maxPage){
                    this.officeDistrictToCurrentPage =  maxPage;
                }
            },
            // 写字楼片区页码change事件
            officeZoneToCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.officeZoneTotal/this.officeZonePageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.officeZoneToCurrentPage > maxPage){
                    this.officeZoneToCurrentPage =  maxPage;
                }
            },
            // 工商铺战区页码change事件
            shopDistrictToCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.shopDistrictTotal/this.shopDistrictPageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.shopDistrictToCurrentPage > maxPage){
                    this.shopDistrictToCurrentPage =  maxPage;
                }
            },
            // 工商铺片区页码change事件
            shopZoneToCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.shopZoneTotal/this.shopZonePageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.shopZoneToCurrentPage > maxPage){
                    this.shopZoneToCurrentPage =  maxPage;
                }
            },
            // 行政区页码change事件
            districtToCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.districtTotal/this.districtPageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.districtToCurrentPage > maxPage){
                    this.districtToCurrentPage =  maxPage;
                }
            },
            // 板块页码change事件
            blockToCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.blockTotal/this.blockPageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.blockToCurrentPage > maxPage){
                    this.blockToCurrentPage =  maxPage;
                }
            },
            // 线路页码change事件
            lineToCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.lineTotal/this.linePageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.lineToCurrentPage > maxPage){
                    this.lineToCurrentPage =  maxPage;
                }
            },
            // 站点页码change事件
            stationToCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.stationTotal/this.stationPageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.stationToCurrentPage > maxPage){
                    this.stationToCurrentPage =  maxPage;
                }
            },
        },
    })
</script>
</html>