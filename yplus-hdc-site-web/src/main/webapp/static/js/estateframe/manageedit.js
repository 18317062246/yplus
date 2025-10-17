var locationSelect2 = new LocationSelect2(false,false);
let gEstateDetailAddress=null;
let gBigEstateDetailAddress=null;
let estateID=null;
$(function () {



    var isFirstChange=true;
    verifypermissions.verifyPagePermission("nav.hdc.estate.frame","无楼盘框架权限");
    bindPropertyUsage($(".propertyUsage"));
    bindFloorHeightType("floorHeightType");
    bindDate("#completeYear");
    //locationSelect.infoInit()
    estateID = getQueryString("estateID");
    var bigestateID = getQueryString("bigestateID");
    bindRoomNoRule("roomNoRule");
    //    bindDistrictType("districtType")

    if (estateID != null) {
        queryEstateFrameDetail(estateID, function (dataEstateFrameDetail) {
            if(!!dataEstateFrameDetail.result.parentEstateID){
                queryCommunityDetail(dataEstateFrameDetail.result.parentEstateID, function (dataCommunityDetail) {
                    render(dataEstateFrameDetail,dataCommunityDetail);
                })
            }
            else{
                render(dataEstateFrameDetail);
            }

        });
    }
    else {
        bindPortConfiguration('#portConfigurationTmpl','#portConfigurationHtml');

        locationSelect2.bindCity(false,null,true);
        //locationSelect.bindCity(false);
        //bindCommunity(bigestateID);
        if(bigestateID!=null){
            queryCommunityDetail(bigestateID, function (data) {
                bindEstate2($("#estateSumo2"),true,[data.result],null,11);
                bindAddress($("#addressSumo"),null,bigestateID);
                console.log('呼呼',data.result)
                gBigEstateDetailAddress=data.result.detailAddress;
                //bindBigEstateAddress($("#detailAddress"),data.result.detailAddress);
                renderCommunityDetail(data);
            });
        }
        else{
            isFirstChange=false;
            bindEstate2($("#estateSumo2"),true,null,null,11);
            bindAddress($("#addressSumo"));
            //bindBigEstateAddress($("#detailAddress"));
        }
    }

    layui.use('form', function () {
        var form = layui.form;
        var $ = layui.jquery;
/*        form.on("submit(btnAddDetailAddress)", function (data) {
            console.log(data.field["inputAddDetailAddress"])
            buttonConfirm('提交', function (callback) {
                ajaxDataResult($, "/estateframe/detail/edit", data.field, function (data) {
                    callback(data);
                    layer.close(index);
                })
            },true)
            return false;
        })*/

        form.on("submit(manageEdit)", function (data) {
/*            var values = $('#detailAddress').val();
            if(!values){
                layer.msg('详细地址不能为空',{icon: 5})
                return false;
            }*/

            //data.field["propertyUsages"] = getSumoSelectValues($(".propertyUsage"));
            data.field["propertyUsages"] = $(".propertyUsage").val();
            data.field["estateID"]=estateID;
            data.field["isBigEstate"]=false;

            var values = $('#estateSumo2').val();
            if(!!values){
                data.field["parentEstateID"]=parseInt(values);
            }



            if(!checkMultipleSelectRequired($(".propertyUsage"))){
                return false;
            }

            if(!checkMultipleSelectRequired($(".addressSumo"))){
                return false;
            }

            console.log(parseInt(values),"11111");

            var estateAlias=""
            $(".estateAlias").each(function (index,item) {
                estateAlias+=$(item).val()+','
            })
            if(estateAlias!==""){
                estateAlias=estateAlias.substring(0,estateAlias.length-1)
            }
            data.field["estateAlias"]=estateAlias;


            let marketLevel1=  $("#marketLevel1").prop("checked");
            let marketLevel2=  $("#marketLevel2").prop("checked");
            let marketLevel=null;
            if(marketLevel1===true){
                marketLevel=2;
            }
            else if(marketLevel2===true){
                marketLevel=3;
            }
            else {
                layer.msg('楼盘类型不能为空',{icon: 5})
                return ;
            }
            data.field['marketLevel']=marketLevel;

            checkDataFiledNumber(data,["parentEstateID","avgPrice","floorHeightType","districtType"])
            checkDataFiledBool(data,["isLock","isHouseTypeImgLock","isEstateImgLock","isOnlyRent","showInWeb","isLuxurious"])
            checkDataFiledDate(data,["completeYear"])

            console.log(data.field);
            var list= getPortConfiguration(data)
            data.field['portConfigurationlist']=list;
            data.field["operationSource"]='EstateFrame';
            console.log(list)
/*            let addressList=JSON.parse(JSON.stringify(v.items));
            addressList.push(JSON.parse(JSON.stringify(v.item)))
            data.field['detailAddressList']=addressList;*/
            //data.field['detailAddressList']=[{"addressID":1}]

            var addressListObj= $('#addressSumo').select2('data')
            console.log('别开玩笑',addressListObj)
            var addressList=[]
            $(addressListObj).each(function (index,item) {
                addressList.push({"addressID":item.id,"address":item.text})
            })
            data.field['detailAddressList']=addressList
            console.log('版本',data.field)

            buttonConfirm('修改', function (callback) {
                ajaxDataResult($, "/estateframe/detail/edit", data.field, function (data) {
                    callback(data);
                })
            },true)
            return false;
        })
        locationSelect2.listen()
        //locationSelect.listen()


        form.on('checkbox(marketLevel2)', function (data) {
            if(data.elem.checked===true){
                $("#marketLevel1").prop("checked",false)
            }
            console.log(data.elem.checked)
            form.render('checkbox');
        });

        form.on('checkbox(marketLevel1)', function (data) {
            if(data.elem.checked===true){
                $("#marketLevel2").prop("checked",false)
            }
            console.log(data.elem.checked)
            form.render('checkbox');
        });
    });

    $("#estateSumo2").on("change", function(e) {
        if(isFirstChange===true){
            isFirstChange=false;
        }
        else {
            var values = $('#estateSumo2').val();
            console.log('陪陪',$('.addressSumo').val())
            if(!values){
                bindAddress($("#addressSumo"));
                //bindBigEstateAddress($("#detailAddress"),$("#detailAddress").val(),$("#detailAddress").val());
                //gBigEstateDetailAddress=null;

            }
            else{
                bindAddress($("#addressSumo"),null,values);
                /*queryEstateFrameDetail(values, function (data){
                    gBigEstateDetailAddress=data.result.detailAddress;
                    //bindBigEstateAddress($("#detailAddress"),data.result.detailAddress,$("#detailAddress").val());
                })*/
            }

        }
    });



})

let latitudes;
let longitudes;

var longitudesOnkeyup=function (e) {
    change()
    console.log($(e).val())
}


var latitudesOnkeyup=function (e) {
    change()
    console.log($(e).val())
}

var change=function () {
    latitudes = $('#latitudes').val().trim();
    longitudes = $('#longitudes').val().trim();
    if (latitudes.length > 0 && longitudes.length > 0) {

        var latreg = /^(\-|\+)?([0-8]?\d{1}\.\d{0,6}|90\.0{0,6}|[0-8]?\d{1}|90)$/;
        if(!latreg.test(latitudes)){
            console.log("纬度整数部分为0-90,小数部分为0到6位!");
            return
        }

        var longrg = /^(\-|\+)?(((\d|[1-9]\d|1[0-7]\d|0{1,3})\.\d{0,6})|(\d|[1-9]\d|1[0-7]\d|0{1,3})|180\.0{0,6}|180)$/;
        if(!longrg.test(longitudes)){
            console.log("经度整数部分为0-180,小数部分为0到6位!");
            return
        }


        queryBusinessZoneByLatLong(longitudes, latitudes, function (data1) {
            queryGscopeByLatLong(longitudes, latitudes, function (data2) {
                let result
                let cityID = $('#cityID').attr('value');
                if (data2.result != null) {
                    data2.result.cityID = cityID;
                    result = data2.result
                }
                if (data1.result != null) {
                    result.businessDistrictID = data1.result.businessDistrictID
                    result.zoneID = data1.result.zoneID
                }
                if (result != null) {
                    if (locationSelect2.tempCityID !== cityID) {
                        locationSelect2.bindCity(false, null, true, function () {
                            locationSelect2.renderSkip(result)
                        });
                    } else {
                        locationSelect2.renderSkip(result)
                    }

                }

            })
        })
    }
}


var plusEstateAlias=function () {
    $(".estateAliasHtml").after($("#estateAliasTmpl").tmpl());
}

/*var plusDetailAddress=function () {
    v.items.push({ID: 0, estateID: estateID, addressID: 0, address: ""})
}*/


var addDetailAddress=function () {
    var index = layer.open({
        title: "添加地址",
        type: 1,
        skin: 'layui-layer-addDetailAddress', //样式类名
        anim: 2,
        scrollbar: false,
        area: ['600px', '220px'],
        content: $(".addDetailAddressHtml").html(),
        shade: [0.8, '#393D49']
    });

    layui.use('form', function () {
        var form = layui.form;
        var $ = layui.jquery;
        form.on("submit(btnAddDetailAddress)", function (data) {
            let address=data.field["inputAddDetailAddress"];
            ajaxDataResult($, "/estateframe/address/exist", {"address":address}, function (data) {
                console.log(data.result)
                if(data.result===true){
                    layer.msg('地址不能重复',{icon: 5})
                }
                else{
                    let flag=true;
                    var addressListObj= $('#addressSumo').select2('data')
                    $(addressListObj).each(function (index,item) {
                        if(item.text==address){
                            flag=false;
                        }
                    })

                    if(flag){
                        addAddress($("#addressSumo"),[{"addressID":0,"address":address}]);
                        layer.close(index);
                    }
                    else{
                        layer.msg('地址不能重复',{icon: 5})
                    }
                }

            })
            return false;
        })
    })
}


var reduceEstateAlias=function (e) {
    console.log(e)
    $(e).parent().remove();
}

var renderCommunityDetail = function (data) {
    $("#estateName").val(data.result.estateName);

    var estateAliaslist= data.result.estateAlias.split(',');
    $(estateAliaslist).each(function (index,item) {
        if (index > 0) {
            plusEstateAlias();
        }
    })
    $(".estateAlias").each(function (index,item) {
        $(item).val(estateAliaslist[index])
    })

    //$("#estateAlias").val(data.result.estateAlias);
    //$("#detailAddress").val(data.result.detailAddress);
    $("#landNumber").val(data.result.landNumber);
    locationSelect2.render(data.result)
    //locationSelect.render(data.result)

    bindPropertyUsageValue($(".propertyUsage"),data);
}

var render=function (dataEstateFrameDetail,dataCommunityDetail){
    $(document).attr("title",dataEstateFrameDetail.result.estateName+$(document).attr("title"));

    bindPortConfiguration('#portConfigurationTmpl','#portConfigurationHtml',dataEstateFrameDetail.result.portConfigurationlist);
    if(dataEstateFrameDetail.result.lockFlag==null){
        $('#isLock').attr("disabled","true")
    }

    if(!!dataEstateFrameDetail.result.estateAlias){
        var estateAliaslist= dataEstateFrameDetail.result.estateAlias.split(',');
        $(estateAliaslist).each(function (index,item) {
            if (index > 0) {
                plusEstateAlias();
            }
        })
        $(".estateAlias").each(function (index,item) {
            $(item).val(estateAliaslist[index])
        })
    }

    //$("#estateAlias").val(dataEstateFrameDetail.result.estateAlias);
    $("#webEstateName").val(dataEstateFrameDetail.result.webEstateName);
    $("#estateName").val(dataEstateFrameDetail.result.estateName);
    //$("#propertyUsage").val(dataEstateFrameDetail.result.propertyUsage);
    $("#certName").val(dataEstateFrameDetail.result.certName);
    $("#communityName").val(dataEstateFrameDetail.result.communityName);

    $("#landNumber").val(dataEstateFrameDetail.result.landNumber);
    $("#avgPrice").val(dataEstateFrameDetail.result.avgPrice);
    $("#roomNoRule").val(dataEstateFrameDetail.result.roomNoRule);
    $("#estateExpert").val(dataEstateFrameDetail.result.estateExpert);
    $("#sinaName").val(dataEstateFrameDetail.result.sinaName);
    $("#sofangName").val(dataEstateFrameDetail.result.sofangName);
    $("#anjukeName").val(dataEstateFrameDetail.result.anjukeName);

    $("#latitudes").val(dataEstateFrameDetail.result.latitudes);
    $("#longitudes").val(dataEstateFrameDetail.result.longitudes);

    $("#completeYear").val(dataEstateFrameDetail.result.completeYear);

    let marketLevel= dataEstateFrameDetail.result.marketLevel;
    if(marketLevel===3){
        $("#marketLevel2").prop("checked",true)
    }
    if(marketLevel===2){
        $("#marketLevel1").prop("checked",true)
    }

    locationSelect2.render(dataEstateFrameDetail.result)
    //locationSelect.render(dataEstateFrameDetail.result)


    //新增如果用getQueryString("bigestateID")，会产生误解以为有大盘
    /*var bigestateID = getQueryString("bigestateID");
    if(dataEstateFrameDetail.result.parentEstateID!=null){
        bigestateID=dataEstateFrameDetail.result.parentEstateID;
    }*/

    if(!!dataCommunityDetail){
        bindEstate2($("#estateSumo2"),true,[dataCommunityDetail.result],null,11);
    }

    bindAddress($("#addressSumo"),dataEstateFrameDetail.result.detailAddressList,dataEstateFrameDetail.result.parentEstateID);
    //bindCommunity(bigestateID);

    //gEstateDetailAddress=dataEstateFrameDetail.result.detailAddress
    //v.detailAddress=dataEstateFrameDetail.result.detailAddress
/*    $(dataEstateFrameDetail.result.detailAddressList).each(function (i, e) {
        if(i===0){
            v.item={ID: e.ID, estateID: e.estateID, addressID: e.addressID, address: e.address}
        }
        else{
            v.items.push({ID: e.ID, estateID: e.estateID, addressID: e.addressID, address: e.address})
        }
    })*/

    if(dataCommunityDetail==null){

        //bindBigEstateAddress($("#detailAddress"),null,dataEstateFrameDetail.result.detailAddress);
    }
    else {
        gBigEstateDetailAddress=dataCommunityDetail.result.detailAddress;
        //bindBigEstateAddress($("#detailAddress"),dataCommunityDetail.result.detailAddress,dataEstateFrameDetail.result.detailAddress);
    }

    //$("#detailAddress").val(dataEstateFrameDetail.result.detailAddress);

    $('#isLock').prop("checked", dataEstateFrameDetail.result.isLock);
    $('#isHouseTypeImgLock').prop("checked", dataEstateFrameDetail.result.isHouseTypeImgLock);
    $('#isEstateImgLock').prop("checked", dataEstateFrameDetail.result.isEstateImgLock);
    $('#isOnlyRent').prop("checked", dataEstateFrameDetail.result.isOnlyRent);
    $('#showInWeb').prop("checked", dataEstateFrameDetail.result.showInWeb);
    $('#isLuxurious').prop("checked", dataEstateFrameDetail.result.isLuxurious);

    //$('#cbx6').prop("checked", dataEstateFrameDetail.result.cbx6);

    bindFloorHeightType("floorHeightType",dataEstateFrameDetail.result.floorHeightType);
    bindPropertyUsageValue($(".propertyUsage"),dataEstateFrameDetail);
    layui.use('form', function () {
        var form = layui.form;
        form.render("checkbox");
    });
}






