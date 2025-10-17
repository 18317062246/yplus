var locationSelect2 = new LocationSelect2(false);
$(function () {
    if(!verifypermissions.verifyPagePermission("nav.hdc.estate-big.manager","无大盘权限")){
        return
    }
    bindPropertyUsage($(".propertyUsage"));
    bindDate("#completeYear");
    //locationSelect.infoInit()
    var estateID = getQueryString("estateID");
    if (estateID != null) {
        queryCommunityDetail(estateID, function (data) {
            renderCommunityDetail(data);
        });
    } else {

        locationSelect2.bindCity(false,null,true);
        //locationSelect.bindCity(false);
        //bindEstate($(".estateSumo"),false,null,100);
        bindEstate2($(".estateSumo2"),false,null,100,1);
    }

    if(!estateID){
        verifypermissions.verifyButtonPermission("hdc.estate-big.manager.add");
    }
    else {
        verifypermissions.verifyButtonPermission("hdc.estate-big.manager.edit");
    }


    layui.use('form', function () {
        var form = layui.form;
        var $ = layui.jquery;
        form.on("submit(manageEdit)", function (data) {
            if(!estateID){
                if(!verifypermissions.verifySubmitPermission("hdc.estate-big.manager.add","无添加权限")){
                    return false;
                }
            }
            else {
                if(!verifypermissions.verifySubmitPermission("hdc.estate-big.manager.edit","无编辑权限")){
                    return false;
                }
            }


            //data.field["propertyUsages"] = getSumoSelectValues($(".propertyUsage"));
            data.field["propertyUsages"] = $(".propertyUsage").val();
            data.field["estateID"] = estateID;
            data.field["isBigEstate"]=true;
            console.log(data.field);

            if(!checkMultipleSelectRequired($(".propertyUsage"))){
                return false;
            }

/*            if($('.estateSumo').val()!=null){
                data.field["subEstateIds"]= $('.estateSumo').val()
            }*/
            if($('.estateSumo2').val()!=null){
                data.field["subEstateIds"]= $('.estateSumo2').val()
            }


            var estateAlias=""
            $(".estateAlias").each(function (index,item) {
                estateAlias+=$(item).val()+','
            })
            if(estateAlias!==""){
                estateAlias=estateAlias.substring(0,estateAlias.length-1)
            }

            var detailAddress=""
            $(".detailAddress").each(function (index,item) {
                console.log(123,$(item).val())
                detailAddress+=$(item).val()+','
            })
            if(detailAddress!==""){
                detailAddress=detailAddress.substring(0,detailAddress.length-1)
            }

            data.field["detailAddress"]=detailAddress;
            data.field["estateAlias"]=estateAlias;
            data.field["operationSource"]='BigEstateManager';

            checkDataFiledListNumber(data,["subEstateIds"])
            console.log("bbb",data.field)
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
})
var plusEstateAlias=function () {
    $(".estateAliasHtml").after($("#estateAliasTmpl").tmpl());
}

var plusEstateAddress=function () {
    $(".estateAddressHtml").after($("#estateAddressTmpl").tmpl());
}


var reduceEstateAlias=function (e) {
    console.log(e)
    $(e).parent().remove();
}

var reduceEstateAddress=function (e) {
    console.log(e)
    $(e).parent().remove();
}

var renderCommunityDetail = function (data) {
    $(document).attr("title",data.result.estateName+$(document).attr("title"));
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


    var estateAddresslist= data.result.detailAddress.split(',');
    $(estateAddresslist).each(function (index,item) {
        if (index > 0) {
            plusEstateAddress();
        }
    })
    $(".detailAddress").each(function (index,item) {
        console.log(5555555,item)
        $(item).val(estateAddresslist[index])
    })
    //$("#detailAddress").val(data.result.detailAddress);

    $("#completeYear").val(data.result.completeYear);

    $("#landNumber").val(data.result.landNumber);
    locationSelect2.render(data.result)
    //locationSelect.render(data.result)

    bindPropertyUsageValue($(".propertyUsage"),data);
    //bindEstate($(".estateSumo"),false, data.result.subEstateIds,100);
    bindEstate2($(".estateSumo2"),false,data.result.subEstateInfo,100,1);

}





