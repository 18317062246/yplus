var locationSelect2 = new LocationSelect2(false);
let gEstateDetailAddress=null;
let gBigEstateDetailAddress=null;
$(function () {



    var isFirstChange=true;
    if(!verifypermissions.verifyPagePermission("nav.hdc.estate.frame","无楼盘框架权限")){
        return
    }
    bindPropertyUsage($(".propertyUsage"));
    bindFloorHeightType("floorHeightType");
    bindDate("#completeYear");
    //locationSelect.infoInit()
    var estateID = getQueryString("estateID");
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
                bindEstate2($("#estateSumo2"),true,[{"estateID":bigestateID,"estateName":data.result.estateName}],null,1);
                gBigEstateDetailAddress=data.result.detailAddress;
                //bindBigEstateAddress($("#detailAddress"),data.result.detailAddress);
                renderCommunityDetail(data);
            });
        }
        else{
            isFirstChange=false;
            bindEstate2($("#estateSumo2"),true,null,null,1);
            //bindBigEstateAddress($("#detailAddress"));
        }
    }

    layui.use('form', function () {
        var form = layui.form;
        var $ = layui.jquery;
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

            console.log(parseInt(values),"11111");

            var estateAlias=""
            $(".estateAlias").each(function (index,item) {
                estateAlias+=$(item).val()+','
            })
            if(estateAlias!==""){
                estateAlias=estateAlias.substring(0,estateAlias.length-1)
            }
            data.field["estateAlias"]=estateAlias;

            checkDataFiledNumber(data,["parentEstateID","avgPrice","floorHeightType","districtType"])
            checkDataFiledBool(data,["isLock","isHouseTypeImgLock","isEstateImgLock","isOnlyRent","showInWeb","isMainEstate"])
            checkDataFiledDate(data,["completeYear"])

            console.log(data.field);
            var list= getPortConfiguration(data)
            data.field['portConfigurationlist']=list;
            data.field["operationSource"]='EstateFrame';
            console.log(list)
            buttonConfirm('修改', function (callback) {
                ajaxDataResult($, "/estateframe/detail/edit", data.field, function (data) {
                    callback(data);
                })
            },true)
            return false;
        })
        locationSelect2.listen()
        //locationSelect.listen()
    });

    $("#estateSumo2").on("change", function(e) {
        if(isFirstChange===true){
            isFirstChange=false;
        }
        else {

            var values = $('#estateSumo2').val();
            if(!values){
                //bindBigEstateAddress($("#detailAddress"),$("#detailAddress").val(),$("#detailAddress").val());
                gBigEstateDetailAddress=null;

            }
            else{
                queryEstateFrameDetail(values, function (data){
                    gBigEstateDetailAddress=data.result.detailAddress;
                    //bindBigEstateAddress($("#detailAddress"),data.result.detailAddress,$("#detailAddress").val());
                })
            }

        }
    });



})




var plusEstateAlias=function () {
    $(".estateAliasHtml").after($("#estateAliasTmpl").tmpl());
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

    var estateAliaslist= dataEstateFrameDetail.result.estateAlias.split(',');
    $(estateAliaslist).each(function (index,item) {
        if (index > 0) {
            plusEstateAlias();
        }
    })
    $(".estateAlias").each(function (index,item) {
        $(item).val(estateAliaslist[index])
    })
    //$("#estateAlias").val(dataEstateFrameDetail.result.estateAlias);
    $("#webEstateName").val(dataEstateFrameDetail.result.webEstateName);
    $("#estateName").val(dataEstateFrameDetail.result.estateName);
    $("#propertyUsage").val(dataEstateFrameDetail.result.propertyUsage);
    $("#certName").val(dataEstateFrameDetail.result.certName);
    $("#communityName").val(dataEstateFrameDetail.result.communityName);

    $("#landNumber").val(dataEstateFrameDetail.result.landNumber);
    $("#avgPrice").val(dataEstateFrameDetail.result.avgPrice);
    $("#roomNoRule").val(dataEstateFrameDetail.result.roomNoRule);
    $("#isCertificate").val(dataEstateFrameDetail.result.isCertificate);
    $("#estateExpert").val(dataEstateFrameDetail.result.estateExpert);
    $("#sinaName").val(dataEstateFrameDetail.result.sinaName);
    $("#sofangName").val(dataEstateFrameDetail.result.sofangName);
    $("#anjukeName").val(dataEstateFrameDetail.result.anjukeName);

    $("#completeYear").val(dataEstateFrameDetail.result.completeYear);
    locationSelect2.render(dataEstateFrameDetail.result)
    //locationSelect.render(dataEstateFrameDetail.result)


    var bigestateID = getQueryString("bigestateID");
    if(dataEstateFrameDetail.result.parentEstateID!=null){
        bigestateID=dataEstateFrameDetail.result.parentEstateID;
    }
    bindEstate2($("#estateSumo2"),true,[{"estateID":bigestateID,"estateName":dataEstateFrameDetail.result.communityName}],null,1);
    //bindCommunity(bigestateID);

    //gEstateDetailAddress=dataEstateFrameDetail.result.detailAddress
    v.detailAddress=dataEstateFrameDetail.result.detailAddress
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
    $('#isMainEstate').prop("checked", dataEstateFrameDetail.result.isMainEstate);
    //$('#cbx6').prop("checked", dataEstateFrameDetail.result.cbx6);

    bindFloorHeightType("floorHeightType",dataEstateFrameDetail.result.floorHeightType);
    bindPropertyUsageValue($(".propertyUsage"),dataEstateFrameDetail);
    layui.use('form', function () {
        var form = layui.form;
        form.render("checkbox");
    });
}






