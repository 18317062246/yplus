var locationSelect2 = new LocationSelect2(false);
let estateID=null;

$(function () {
    var isFirstChange=true;
    verifypermissions.verifyPagePermission("nav.hdc.estate-big.manager","无大盘权限");
    bindPropertyUsage($(".propertyUsage"));
    bindDate("#completeYear");
    //locationSelect.infoInit()
    estateID = getQueryString("estateID");
    if (estateID != null) {
        queryCommunityDetail(estateID, function (data) {
            renderCommunityDetail(data);
        });
    } else {
        isFirstChange=false;
        locationSelect2.bindCity(false,null,true);
        //locationSelect.bindCity(false);
        //bindEstate($(".estateSumo"),false,null,100);
        bindEstate2($(".estateSumo2"),false,null,100,11);
        bindAddress($("#addressSumo"));
    }


    $("#estateSumo2").on("change", function(e) {
        if(isFirstChange===true){
            isFirstChange=false;
        }
        else {

            var values = $('#estateSumo2').val();
            console.log('陪陪',$('.addressSumo').val())
            if(!values){
                bindAddress($("#addressSumo"));

            }
            else{
                bindAddress($("#addressSumo"),null,null,values);
            }

        }
    });

    if(!estateID){
        verifypermissions.verifyButtonPermission("hdc.estate-big.manager.add");
    }
    else {
        verifypermissions.verifyButtonPermission("hdc.estate-big.manager.edit");
    }

    $("#addressSumo").on("select2:unselecting", function(e) {
        var data = e.params.args.data;
        console.log(data)
        let flag=false
        if(data.disabled==false){
            if(estateID!=null){
                checkSubEstateUseAddress(estateID,data.id,function (data) {
                    flag=true;
                    console.log('aa2',flag)
                })
            }
            else {
                flag=true;
            }
        }
        else{
            flag=true;
        }

        console.log('aa1',flag)
        return flag

    })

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

/*            var detailAddress=""
            $(".detailAddress").each(function (index,item) {
                console.log(123,$(item).val())
                detailAddress+=$(item).val()+','
            })
            if(detailAddress!==""){
                detailAddress=detailAddress.substring(0,detailAddress.length-1)
            }

            data.field["detailAddress"]=detailAddress;*/

            var addressListObj= $('#addressSumo').select2('data')
            console.log('别开玩笑',addressListObj)
            var addressList=[]
            $(addressListObj).each(function (index,item) {
                addressList.push({"addressID":item.id,"address":item.text})
            })
            data.field['detailAddressList']=addressList

            if(!checkMultipleSelectRequired($("#addressSumo"))){
                return false;
            }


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

var renderCommunityDetail = function (data) {
    $(document).attr("title",data.result.estateName+$(document).attr("title"));
    $("#estateName").val(data.result.estateName);

    if(!!data.result.estateAlias){
        var estateAliaslist= data.result.estateAlias.split(',');
        $(estateAliaslist).each(function (index,item) {
            if (index > 0) {
                plusEstateAlias();
            }
        })
        $(".estateAlias").each(function (index,item) {
            $(item).val(estateAliaslist[index])
        })
    }

    //$("#estateAlias").val(data.result.estateAlias);


/*    var estateAddresslist= data.result.detailAddress.split(',');
    $(estateAddresslist).each(function (index,item) {
        if (index > 0) {
            plusEstateAddress();
        }
    })
    $(".detailAddress").each(function (index,item) {
        console.log(5555555,item)
        $(item).val(estateAddresslist[index])
    })*/
    //$("#detailAddress").val(data.result.detailAddress);


    bindAddress($("#addressSumo"),data.result.detailAddressList,null, data.result.subEstateIds);
/*    $("#addressSumo").select2('open');
    $("#addressSumo").select2('close');*/


    $("#completeYear").val(data.result.completeYear);

    $("#landNumber").val(data.result.landNumber);
    locationSelect2.render(data.result)
    //locationSelect.render(data.result)

    bindPropertyUsageValue($(".propertyUsage"),data);
    //bindEstate($(".estateSumo"),false, data.result.subEstateIds,100);
    bindEstate2($(".estateSumo2"),false,data.result.subEstateInfo,100,11);

}





