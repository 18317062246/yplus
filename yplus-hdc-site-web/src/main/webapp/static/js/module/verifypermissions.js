var verifypermissions={
     verifyAPermission:function (code, msg) {
        var result=false;
        ajaxDataResult($, "/authorizeduser/verifypermissions", {"codes": [code]}, function (data) {
            if(!!data.result[code]){
                result= data.result[code];
            }
        },false)
        console.log("result",result)

        if(result===false){
            var cstr="."+code.replace(/\./g,'');
            console.log("cstr",cstr)
            $(cstr).attr('onclick', 'return verifyLayerMsg("'+msg+'")');
            $(cstr).attr('href', '/');
        }
        return result;
    },
     verifyPagePermission:function (code, msg) {
        var result=false;
        ajaxDataResult($, "/authorizeduser/verifypermissions", {"codes": [code]}, function (data) {
            if(!!data.result[code]){
                result= data.result[code];
            }
            else {
                var loading = layer.msg(msg, { icon: 2, shade: 1, time: 5000 }, function(){
                    winClose();
                });
            }
        },false)
        console.log("result",result)

    },

     verifySubmitPermission:function (code, msg) {
        var result=false;
        ajaxDataResult($, "/authorizeduser/verifypermissions", {"codes": [code]}, function (data) {
            if(!!data.result[code]){
                result= data.result[code];
            }
            else{
                layer.msg(msg, { icon: 2 });
            }
        },false)
        console.log("result",result)
        return result;
    },

    verifyButtonPermission:function (code) {
        var result=false;
        ajaxDataResult($, "/authorizeduser/verifypermissions", {"codes": [code]}, function (data) {
            if(!!data.result[code]){
                result= data.result[code];
            }
        },false)
        console.log("result",result)

        if(result==false){
            var cstr="."+code.replace(/\./g,'');
            console.log("cstr",cstr)
            $(cstr).css("display","none")
        }
        return result;
    }

}