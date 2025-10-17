var locationSelect2 = new LocationSelect2(true);

var newPagelist=function(obj){
    if(obj==null){
        obj={}
    }
    return new pagelist({
        "tdHtmlName": "#tdEstateFrameInfo",
        "tdTmplName": "#tdEstateFrameInfoTmpl",
        "url": "/estateframe/info/list",
        "data": function () {
            var estateID = getQueryString("estateID");
            var $ = layui.jquery;
            var districtID = $("#selectDistrict").val();
            var cityID = $("#selectCity").val();
            var zoneID, gscopeID;
            zoneID = $("#selectZone").val();
            gscopeID = $("#selectGscope").val();
            var businessDistrictID=$("#selectWebDistrict").val();

            var communityName
            var detailAddress
            var certName
            var bigEstateName
            var detailAddressForBig

            var selectSearchStr = $('#selectSearchStr').val();
            if (selectSearchStr === "estateName") {
                communityName = v.estateName;//$("#communityName").val();
            }
            if (selectSearchStr === "detailAddress") {
                detailAddress = $("#communityName").val();
            }
            if (selectSearchStr === "certName") {
                certName = $("#communityName").val();
            }
            if (selectSearchStr === "bigEstateName") {
                bigEstateName = v.bigEstateName;
            }
            if (selectSearchStr === "bigEstateAddress") {

                detailAddressForBig = $("#communityName").val();
            }
            console.log('ppppppppppppppppp',selectSearchStr)
            /*var propertyUsageID = $("#selectPropertyUsage").val();

            if(!!propertyUsageID){
                propertyUsages.push(propertyUsageID)
            }*/
            var propertyUsages=$("#selectPropertyUsage").val();

            var selectShopDistrict=$("#selectShopDistrict").val();
            var selectShopZone=$("#selectShopZone").val();
            var selectOfficeDistrict=$("#selectOfficeDistrict").val();
            var selectOfficeZone=$("#selectOfficeZone").val();
            var schoolID=$("#schoolName").val();
            var marketLevel=$("#selectMarketLevel").val();
            var request= {
                "pageSize": obj.pageSize,
                "districtID": districtID,
                "businessDistrictID": businessDistrictID,
                "zoneID": zoneID,
                "gscopeID": gscopeID,
                "estateName": communityName,
                "detailAddress": detailAddress,
                "certName": certName,
                "bigEstateName": bigEstateName,
                "detailAddressForBig": detailAddressForBig,
                "cityId": cityID,
                "marketLevel":marketLevel,
/*                "propertyUsageID": propertyUsageID,*/
                "propertyUsages": propertyUsages,
                "parentEstateID": estateID,
                "shopDistrictID": selectShopDistrict,
                "shopZoneID": selectShopZone,
                "officeDistrictID": selectOfficeDistrict,
                "officeZoneID": selectOfficeZone,
                "isBigEstate": false,
                "schoolID": schoolID == null ? null : parseInt(schoolID)
            };
            var selectLock = $("#selectLock").val();
            if(!!selectLock){
                if(selectLock==="1") {
                    request["isLock"]=true;
                }
                if(selectLock==="2") {
                    request["isLock"]=false;
                }
                if(selectLock==="3") {
                    request["isHouseTypeImgLock"]=true;
                }
                if(selectLock==="4") {
                    request["isHouseTypeImgLock"]=false;
                }
                if(selectLock==="5") {
                    request["isEstateImgLock"]=true;
                }
                if(selectLock==="6") {
                    request["isEstateImgLock"]=false;
                }


            }
            return request;
        }()
    });
}

let estateImgTypeID;
let officeImgTypeID;
let floorImgTypeID;

var pageCommunityInfoList;
$(function () {

/*    window.onresize = resetWidth;
    resetWidth();*/
    //bindEstateName($("#communityName"),false,null,null,1,true);
    bindSchoolName($("#schoolName"))
    verifypermissions.verifyPagePermission("nav.hdc.estate.frame","无楼盘框架权限");
    var estateID = getQueryString("estateID");
    //bindSelectPropertyUsage("selectPropertyUsage");
    bindPropertyUsage($("#selectPropertyUsage"));
    locationSelect2.bindCity(false,null,true,function () {
        pageCommunityInfoList=newPagelist()
        pageCommunityInfoList.queryWrap2();
    });
/*    locationSelect.listInit()
    locationSelect.bindCity(false,440300,true);*/

    //小区图
    searchEnumByEnumName('EstateImgType').then(res=>{
        estateImgTypeID = res[0].enumID;
    });
    // 大厦图
    searchEnumByEnumName('OfficeImgType').then(res=>{
        officeImgTypeID = res[0].enumID;
    });
    // 平层图
    searchEnumByEnumName('FloorImgType').then(res=>{
        floorImgTypeID = res[0].enumID;
    });


    $("#btnSearch").click(function () {
        pageCommunityInfoList=newPagelist(pageCommunityInfoList)
        pageCommunityInfoList.queryWrap2();

    })

    $("#addBtn").click(function () {
        var url = $(this).attr("url");
        if (estateID == null) {
            window.open(url);
        } else {
            window.open(url + "?bigestateID=" + estateID);
        }
    })

    $("#btnReset").click(function () {
        $("#selectLock").val("");
        $("#selectPropertyUsage").val("");
        locationSelect2.clearSelectAll();
        //locationSelect.clearSelectAll();
        v.estateName="";
        $("#communityName").val("");
/*        $("#communityName").empty();
        $("#communityName").append('<option></option>');*/
/*        pageCommunityInfoList=newPagelist()
        pageCommunityInfoList.queryWrap();*/

        $("#schoolName").empty();
        $("#schoolName").append('<option></option>');

        locationSelect2.bindCity(false,null,true,function () {
            pageCommunityInfoList=newPagelist()
            pageCommunityInfoList.queryWrap2();
        });

    })

    $("#export").click(function (e) {
        buttonConfirm('导出', function (callback) {
            var pageCommunityInfoListExport = newPagelist()
            pageCommunityInfoListExport.queryWrap2({
                "pageIndex":0,
                "pageSize":0,
                "callback": function (data) {
                    console.log(data.data)
                    data.data.unshift({estateID: '楼盘ID',estateName: '楼盘名称', districtName: '城区', businessZoneName: '地理片区', detailAddress: '楼盘地址'});
                    // 2. 如果需要调整顺序，请执行梳理函数
                    var data = LAY_EXCEL.filterExportData(data.data, [
                        'estateID',
                        'estateName',
                        'districtName',
                        'businessZoneName',
                        'detailAddress',
                    ]);

                    LAY_EXCEL.exportExcel( {
                        sheet1: data
                    }, '楼盘框架导出.xlsx', 'xlsx')
                    callback();
                }
            });

        })
    })

    layui.use('upload', function() {
        var upload = layui.upload;
        //执行实例
        var uploadInst = upload.render({
            elem: '#import' //绑定元素
            , url: '' //上传接口
            , auto: false
            , accept: 'file'
            , choose: function (obj) {// 选择文件回调
                importExcel(obj, {
                    'id111': 'A'
                    , 'username222': 'B'
                },function (request) {
                    ajaxDataResult($,"/estateframe/estate/import",{"estatePos":request},function (data) {
                        layer.msg('成功', { icon: 1 });
                    })
                });
            }
        });

    });


    layui.use('form', function(){
        var form = layui.form;
        locationSelect2.listen()
        //locationSelect.listen()

        form.on("select(selectSearchStr)", function (data) {
            var name = $(data.elem).find('option:selected').text()
            $('#communityName').attr("placeholder","请输入"+  name)
            console.log('aaa',name)

            if(name==="楼盘名称"){
                $('#communityName').css("display","none");
                $('#bigEstateNameDiv').css("display","none");
                $('#communityNameDiv').css("display","block");
            }
            else if(name==="大盘名称"){
                $('#communityName').css("display","none");
                $('#communityNameDiv').css("display","none");
                $('#bigEstateNameDiv').css("display","block");
            }
            else{
                $('#bigEstateNameDiv').css("display","none");
                $('#communityNameDiv').css("display","none");
                $('#communityName').css("display","block");
            }
        });
    });
})

/*function resetWidth() {
    var width=$(window).width()-$('.el-aside').width()-parseInt($('.main-bottom').css('margin-left').replace('px',''))-parseInt($('.main-bottom').css('margin-right').replace('px',''))-parseInt($('.estateframeTableDiv').css('margin-left').replace('px',''))*2;
    $('.estateframeTableDiv').css("width",width+"px");
    $('.estateframeTableDiv').css("overflow-x","auto");
}*/

var transferImage=function (e) {
    var index = layer.open({
        title: "转移楼盘图片库",
        type: 1,
        skin: 'layui-layer-transferImageHtml', //样式类名
        anim: 2,
        scrollbar: false,
        area: ['700px', '300px'],
        content: $(".transferImageHtml").html(),
        shade: [0.8, '#393D49'],
    });

    $("#closeBtn").click(function () {
        layer.close(index);
    })
    var districtID = $(e).attr("districtid");
    var businessDistrictID = $(e).attr("businessDistrictID");
    var estateID = $(e).attr("estateID");
    var gscopeID = $(e).attr("gscopeID");

    bindEstate2($("#estateSumo2"),false,null,null,11);




    layui.use('form', function () {
        var form = layui.form;
        form.render("checkbox");

        form.on("submit(saveBtn)", function (data) {
            if(!checkMultipleSelectRequired('#estateSumo2')){
                return false;
            }
            let enumItemIdList=[];
            let transferHouseType=false;
            if(data.field["xqImage"]=='on'){
                enumItemIdList.push(estateImgTypeID)
            }
            if(data.field["dsImage"]=='on'){
                enumItemIdList.push(officeImgTypeID)
            }
            if(data.field["pmImage"]=='on'){
                enumItemIdList.push(floorImgTypeID)
            }
            if(data.field["hxImage"]=='on'){
                transferHouseType=true;
            }

            if(enumItemIdList.length==0&&transferHouseType==false){
                layer.msg('图片库必选',{icon: 3})
                return false;
            }

            console.log(data.field)
            buttonConfirm('转移',  function (callback) {
                ajaxDataResult($,"/estateframe/image/transfer",{
                    "sourceEstateId":estateID,
                    "targetEstateId":$('#estateSumo2').val(),
                    "transferHouseType":transferHouseType,
                    "enumIdList":enumItemIdList,
                },function (data) {
                    if(data.result==false){
                        layer.msg('转移出错',{icon: 5})
                    }
                    else{
                        callback();
                        layer.close(index);
                    }
                })
            })

        })
    });
}

var transfer=function (e) {
    var index = layer.open({
        title: "转移楼盘信息",
        type: 1,
        skin: 'layui-layer-transferHtml', //样式类名
        anim: 2,
        scrollbar: false,
        area: ['600px', '245px'],
        content: $(".transferHtml").html(),
        shade: [0.8, '#393D49'],
    });

    $("#closeBtn").click(function () {
        layer.close(index);
    })
    var districtID = $(e).attr("districtid");
    var businessDistrictID = $(e).attr("businessDistrictID");
    var estateID = $(e).attr("estateID");
    var gscopeID = $(e).attr("gscopeID");

    locationSelect2.bindSingleGscope(districtID,$('#selectSingleGscope'),gscopeID)
    //locationSelect.bindSingleGscope(districtID,$('#selectSingleGscope'),gscopeID)
    //locationSelect.bindSingleBusinessZone(businessDistrictID,$('#selectSingleZone'))
    layui.use('form', function () {
        var form = layui.form;
        form.render("select");
    });
    $("#saveBtn").click(function () {
        buttonConfirm('转移',  function (callback) {
            ajaxDataResult($,"/estateframe/transfer",{
                "gscopeID": $('#selectSingleGscope').val(),
                "ids": [
                    estateID
                ],
                "zoneID": $('#selectSingleZone').val()
            },function (data) {
                callback();
                pageCommunityInfoList=newPagelist()
                pageCommunityInfoList.queryWrap();
                layer.close(index);
            })
        })
    })
}
var deleteEstateFrame=function (obj){
    var estateID = $(obj).attr("estateID");
    var ids=[];
    ids.push(estateID);
    buttonAjax(obj.target,  function (callback) {
        ajaxDataResult($,"/estateframe/delete",{ "ids": ids},function (data) {
            callback();
            pageCommunityInfoList=newPagelist(pageCommunityInfoList)
            pageCommunityInfoList.queryWrap();
        })
    })
}




