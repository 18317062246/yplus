function LocationSelect2(isListPage) {

    this.cityIDStr = ""
    this.districtIDStr = ""
    this.webDistrictIDStr = ""
    this.zoneIDStr = ""
    this.gscopeIDStr = ""
    this.shopDistrictIDStr = ""
    this.shopZoneIDStr = ""
    this.officeDistrictIDStr = ""
    this.officeZoneIDStr = ""
    this.districtTypeStr = ""

    this.tempCityID = ""
    this.tempDistrictID = ""
    this.tempWebDistrictID = ""
    this.tempShopDistrictID = ""
    this.tempOfficeDistrictID = ""

    this.isList = true



    this.bindSingleGscope = function (districtID, gscopeObj, value) {
        var request = {"pageIndex": 1, "pageSize": 200, "districtID": districtID};
        ajaxPagingResult($, "/dictionarymanage/gscope/list", request, function (data) {
            $(gscopeObj).html("<option value=''>板块</opton>");
            console.log($(gscopeObj));
            $(data.data).each(function (i, e) {
                $(gscopeObj).append("<option value='" + e.gscopeID + "'>" + e.gscopeName + "</option>");
            });
            console.log("aaa", value)
            if (value != null) {
                $(gscopeObj).val(value);
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
        }.bind(this))
    }

    this.bindSingleBusinessZone = function (webDistrictID, zoneObj) {
        var request = {"pageIndex": 1, "pageSize": 200, "businessDistrictID": webDistrictID};
        ajaxPagingResult($, "/dictionarymanage/businessZone/list", request, function (data) {
            $(zoneObj).html("<option value=''>地理片区</opton>");
            $(data.data).each(function (i, e) {
                $(zoneObj).append("<option value='" + e.zoneID + "'>" + e.zoneName + "</option>");
            });
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
        }.bind(this))
    }

    this.init = function (obj) {
        this.cityIDStr = obj.cityIDStr
        this.districtIDStr = obj.districtIDStr
        this.webDistrictIDStr = obj.webDistrictIDStr
        this.zoneIDStr = obj.zoneIDStr
        this.gscopeIDStr = obj.gscopeIDStr
        this.shopDistrictIDStr = obj.shopDistrictIDStr
        this.shopZoneIDStr = obj.shopZoneIDStr
        this.officeDistrictIDStr = obj.officeDistrictIDStr
        this.officeZoneIDStr = obj.officeZoneIDStr
        this.districtTypeStr = obj.districtTypeStr
        this.isList = obj.isList
    }

    this.listInit = function () {
        this.init({
            cityIDStr: "selectCity",
            districtIDStr: "selectDistrict",
            webDistrictIDStr: "selectWebDistrict",
            zoneIDStr: "selectZone",
            gscopeIDStr: "selectGscope",
            shopDistrictIDStr: "selectShopDistrict",
            shopZoneIDStr: "selectShopZone",
            officeDistrictIDStr: "selectOfficeDistrict",
            officeZoneIDStr: "selectOfficeZone",
            districtTypeStr: "districtType",
            isList: true
        })
    }
    this.infoInit = function () {
        this.init({
            cityIDStr: "cityID",
            districtIDStr: "districtID",
            webDistrictIDStr: "webDistrictID",
            zoneIDStr: "zoneID",
            gscopeIDStr: "gscopeID",
            shopDistrictIDStr: "shopDistrictID",
            shopZoneIDStr: "shopZoneID",
            officeDistrictIDStr: "officeDistrictID",
            officeZoneIDStr: "officeZoneID",
            districtTypeStr: "districtType",
            isList: false
        })
    }

    this.bindCity= function (isCheck, value, isChange,callback) {
        console.log("aaa",this)
        var e=this
        var cityObj=$("select[name='"+e.cityIDStr+"']")[0]
        ajaxPagingResult($, "/dictionarymanage/city/list", null, function (data) {
            $(cityObj).html("<option value=''>城市</opton>");
            $(data.data).each(function (i, e) {
                $(cityObj).append("<option value='" + e.cityID + "'>" + e.cityName + "</option>");
            });
            if (value != null) {
                if (isChange == null) {
                    $(cityObj).val(value);
                    e.tempCityID = value;
                }
                //$(cityObj).val(value).change();
            }
            else{
                var svalue=$(cityObj).attr("value");
                if(svalue!=null){
                    value=svalue;
                }
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
                /*            $('select[name="modules"]').next().find('.layui-select-title input').click();
                            $('select[name="modules"]').next().find('.layui-anim').children('dd[lay-value="20"]').click();*/
                if (isChange != null) {
                    console.log(111222333,value)
                    var select = 'dd[lay-value="' + value + '"]';
                    $(cityObj).siblings("div.layui-form-select").find(select).click();//触发
                }
            });
            if(callback!=null){
                callback();
            }

        }.bind(this))
        return isCheck;
    }

    this.bindGscope=function (isCheck, districtID, value, gscopeObj) {
        var returnIsCheck = isCheck;
        if (isCheck) {
            console.log("aaaaa",districtID)
            if (this.tempDistrictID === districtID) {
                returnIsCheck = true;
                return returnIsCheck;
            } else {
                returnIsCheck = false;
                this.tempDistrictID = districtID;
            }
            if (districtID === "") {
                this.clearSelect(this.districtIDStr);
                returnIsCheck = true;
                return returnIsCheck;
            }
        }

        if (districtID == null || districtID === "") {
            return;
        }
        var request = {"pageIndex": 1, "pageSize": 200, "districtID": districtID};
        ajaxPagingResult($, "/dictionarymanage/gscope/list", request, function (data) {
            $(gscopeObj).html("<option value=''>板块</opton>");
            $(data.data).each(function (i, e) {
                $(gscopeObj).append("<option value='" + e.gscopeID + "'>" + e.gscopeName + "</option>");
            });
            if (value != null) {
                $(gscopeObj).val(value);
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
        }.bind(this))
    }

    this.bindBusinessZone= function (isCheck, webDistrictID, value, zoneObj) {
        var returnIsCheck = isCheck;
        if (isCheck) {
            if (this.tempWebDistrictID === webDistrictID) {
                returnIsCheck = true;
                return returnIsCheck;
            } else {
                returnIsCheck = false;
                this.tempWebDistrictID = webDistrictID;
            }
            if (webDistrictID === "") {
                this.clearSelect(this.webDistrictIDStr);
                returnIsCheck = true;
                return returnIsCheck;
            }
        }
        if (webDistrictID == null || webDistrictID === "") {
            return returnIsCheck;
        }
        var request = {"pageIndex": 1, "pageSize": 200, "businessDistrictID": webDistrictID};
        ajaxPagingResult($, "/dictionarymanage/businessZone/list", request, function (data) {
            $(zoneObj).html("<option value=''>住宅片区</opton>");
            $(data.data).each(function (i, e) {
                $(zoneObj).append("<option value='" + e.zoneID + "'>" + e.zoneName + "</option>");
            });
            if (value != null) {
                $(zoneObj).val(value);
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
        }.bind(this))
        return returnIsCheck;
    }

    this.bindDistrict= function (isCheck, cityID, value, districtObj) {
        var e=this
        var returnIsCheck = isCheck;
        if (isCheck) {
            console.log("ddd1",e.tempCityID)
            console.log("ddd2",cityID)
            if (this.tempCityID === cityID) {
                returnIsCheck = true;
                return returnIsCheck;
            } else {
                returnIsCheck = false;
                this.tempCityID = cityID;
            }
            console.log("eee",cityID)
            if (cityID === "") {
                console.log("fff")
                this.clearSelect(this.cityIDStr);
                returnIsCheck = true;
                return returnIsCheck;
            }
        }
        if (cityID == null || cityID === "") {
            return returnIsCheck;
        }
        var request = {"pageIndex": 1, "pageSize": 200, "cityID": cityID};
        ajaxPagingResult($, "/dictionarymanage/district/list", request, function (data) {
            $(districtObj).html("<option value=''>行政区</opton>");
            $(data.data).each(function (i, e) {
                $(districtObj).append("<option value='" + e.districtID + "'>" + e.districtName + "</option>");
            });
            if (value != null) {
                $(districtObj).val(value);
                e.tempDistrictID = value;
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
        }.bind(this))
        return returnIsCheck;
    }

    this.bindShopDistrict= function (isCheck, cityID, value, shopDistrictObj) {
        var e=this;
        var returnIsCheck = isCheck;
        if (isCheck) {
            if (this.tempCityID === cityID) {
                returnIsCheck = true;
                return returnIsCheck;
            } else {
                returnIsCheck = false;
                this.tempCityID = cityID;
            }
            if (cityID === "") {
                this.clearSelect(this.cityIDStr);
                returnIsCheck = true;
                return returnIsCheck;
            }
        }
        if (cityID == null || cityID === "") {
            return returnIsCheck;
        }
        var request = {"pageIndex": 1, "pageSize": 200, "cityID": parseInt(cityID)};
        ajaxPagingResult($, "/dictionarymanage/shopDistrict/searchShopDistrict", request, function (data) {
            $(shopDistrictObj).html("<option value=''>商铺战区</opton>");
            $(data.result.list).each(function (i, e) {
                $(shopDistrictObj).append("<option value='" + e.shopDistrictID + "'>" + e.shopDistrictName + "</option>");
            });
            if (value != null) {
                $(shopDistrictObj).val(value);
                e.tempShopDistrictID = value;
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
        }.bind(this))
        return returnIsCheck;
    }

    this.bindOfficeDistrict= function (isCheck, cityID, value, officeDistrictObj) {
        var e=this
        var returnIsCheck = isCheck;
        if (isCheck) {
            if (this.tempCityID === cityID) {
                returnIsCheck = true;
                return returnIsCheck;
            } else {
                returnIsCheck = false;
                this.tempCityID = cityID;
            }
            if (cityID === "") {
                this.clearSelect(this.cityIDStr);
                returnIsCheck = true;
                return returnIsCheck;
            }
        }
        if (cityID == null || cityID === "") {
            return returnIsCheck;
        }
        var request = {"cityID": parseInt(cityID)};
        ajaxPagingResult($, "/dictionarymanage/officeDistrict/getAllOfficeDistrict", request, function (data) {
            $(officeDistrictObj).html("<option value=''>写字楼战区</opton>");
            $(data.result).each(function (i, e) {
                $(officeDistrictObj).append("<option value='" + e.officeDistrictID + "'>" + e.officeDistrictName + "</option>");
            });
            if (value != null) {
                $(officeDistrictObj).val(value);
                e.tempOfficeDistrictID = value;
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
        }.bind(this))
        return returnIsCheck;
    }

    this.bindShopZone= function (isCheck, shopDistrictID, value, shopZoneObj) {
        var returnIsCheck = isCheck;
        if (isCheck) {
            console.log("556",shopDistrictID,this.tempShopDistrictID)
            if (this.tempShopDistrictID === shopDistrictID) {
                returnIsCheck = true;
                return returnIsCheck;
            } else {
                returnIsCheck = false;
                this.tempShopDistrictID = shopDistrictID;
            }
            if (shopDistrictID === "") {
                this.clearSelect(this.shopDistrictIDStr);
                returnIsCheck = true;
                return returnIsCheck;
            }
        }
        if (shopDistrictID == null || shopDistrictID === "") {
            return returnIsCheck;
        }
        var request = {"shopDistrictID": parseInt(shopDistrictID)};
        ajaxPagingResult($, "/dictionarymanage/shopZone/searchShopZone", request, function (data) {
            $(shopZoneObj).html("<option value=''>商铺片区</opton>");
            $(data.result).each(function (i, e) {
                $(shopZoneObj).append("<option value='" + e.shopZoneID + "'>" + e.shopZoneName + "</option>");
            });
            if (value != null) {
                $(shopZoneObj).val(value);
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
        }.bind(this))
        return returnIsCheck;
    }

    this.bindOfficeZone= function (isCheck, officeDistrictID, value, officeZoneObj) {
        var returnIsCheck = isCheck;
        console.log("777")
        if (isCheck) {
            console.log("666")
            if (this.tempOfficeDistrictID === officeDistrictID) {
                console.log("555",officeDistrictID,this.tempOfficeDistrictID)
                returnIsCheck = true;
                return returnIsCheck;
            } else {
                console.log("444")
                returnIsCheck = false;
                this.tempOfficeDistrictID = officeDistrictID;
            }
            console.log("999")
            if (officeDistrictID === "") {
                console.log("888")
                this.clearSelect(this.officeDistrictIDStr);
                returnIsCheck = true;
                return returnIsCheck;
            }
        }
        if (officeDistrictID == null || officeDistrictID === "") {
            return returnIsCheck;
        }
        var request = {"officeDistrictID": parseInt(officeDistrictID)};
        ajaxPagingResult($, "/dictionarymanage/officeZone/searchOfficeZone", request, function (data) {
            $(officeZoneObj).html("<option value=''>写字楼片区</opton>");
            $(data.result).each(function (i, e) {
                $(officeZoneObj).append("<option value='" + e.officeZoneID + "'>" + e.officeZoneName + "</option>");
            });
            if (value != null) {
                $(officeZoneObj).val(value);
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
        }.bind(this))
        return returnIsCheck;
    }

    this.bindWebDistrict= function (isCheck, cityID, value, webDistrictObj) {
        var e=this
        var returnIsCheck = isCheck;
        if (isCheck) {
            if (this.tempCityID === cityID) {
                returnIsCheck = true;
                return returnIsCheck;
            } else {
                returnIsCheck = false;
                this.tempCityID = cityID;
            }
            if (cityID === "") {
                this.clearSelect(this.cityIDStr);
                returnIsCheck = true;
                return returnIsCheck;
            }
        }

        if (cityID == null || cityID === "") {
            return returnIsCheck;
        }
        ajaxPagingResult($, "/dictionarymanage/webDistrict/list", {
            "pageIndex": 1,
            "pageSize": 200,
            "cityID": cityID
        }, function (data) {
            $(webDistrictObj).html("<option value=''>住宅战区</opton>");
            $(data.data).each(function (i, e) {
                $(webDistrictObj).append("<option value='" + e.districtID + "'>" + e.districtName + "</option>");
            });
            if (value != null) {
                $(webDistrictObj).val(value);
                e.tempWebDistrictID = value;
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
        }.bind(this))
        return returnIsCheck;
    }

    this.bindDistrictType=function (isCheck, webDistrictID, value, districtTypeObj) {
        console.log(1111)
        var returnIsCheck = isCheck;
        if (isCheck) {
            console.log(2222)
            if (this.tempWebDistrictID === webDistrictID) {
                returnIsCheck = true;
                console.log(3333)
                return returnIsCheck;
            } else {
                returnIsCheck = false;
                this.tempWebDistrictID = webDistrictID;
            }
            console.log(4444)
            if (webDistrictID === "") {
                this.clearSelect(this.webDistrictIDStr);
                returnIsCheck = true;
                return returnIsCheck;
            }
        }
        console.log(5555)
        if (webDistrictID == null || webDistrictID === "") {
            return returnIsCheck;
        }
        console.log(6666,webDistrictID)

        var e=this




        var request = {"businessDistrictId": webDistrictID};
        ajaxPagingResult($, "/dictionarymanage/businessDistrict/selectDistrictTypes", request, function (data) {
            $(districtTypeObj).html("<option value=''>房源类型</opton>");
            console.log(7777,data)
            $(data.result).each(function (i, e) {
                $(districtTypeObj).append("<option value='" + e.itemID + "'>" + e.itemName + "</option>");
            });
            if (value != null) {
                $(districtTypeObj).val(value);
            }
            layui.use('form', function () {
                var form = layui.form;
                var stext=$("#"+e.webDistrictIDStr).find("option:selected").text();
                console.log(6655,stext)
                if(stext==="无"){
                    $('#districtTypeRequiredText').hide();
                    $('#districtType').removeAttr("lay-verify")
                }
                else{
                    $('#districtTypeRequiredText').show();
                    $('#districtType').attr("lay-verify","required")
                }

                form.render("select");
            });
        }.bind(this))
        return returnIsCheck;
    }

    this.clearSelectAll=function(){
        this.clearSelect(this.cityIDStr)
    }

    this.clearSelect = function (obj) {
        var cityID = $("select[name='"+this.cityIDStr+"']")[0];
        var districtID = $("select[name='"+this.districtIDStr+"']")[0];
        var webDistrictID = $("select[name='"+this.webDistrictIDStr+"']")[0];
        var zoneID = $("select[name='"+this.zoneIDStr+"']")[0];
        var gscopeID = $("select[name='"+this.gscopeIDStr+"']")[0];
        var shopDistrictID=$("select[name='"+this.shopDistrictIDStr+"']")[0];
        var shopZoneID=$("select[name='"+this.shopZoneIDStr+"']")[0];
        var officeDistrictID=$("select[name='"+this.officeDistrictIDStr+"']")[0];
        var officeZoneID=$("select[name='"+this.officeZoneIDStr+"']")[0];
        console.log("bbb123",obj)
        if (obj === this.cityIDStr) {
            console.log("aaa",officeZoneID)
            cityID.value="";
            districtID.value = "";
            webDistrictID.value = "";
            zoneID.value = "";
            gscopeID.value = "";
            shopDistrictID.value="";
            officeDistrictID.value="";
            shopZoneID.value = "";
            officeZoneID.value="";
            $("#"+this.districtIDStr+" option:gt(0)").remove();
            $("#"+this.webDistrictIDStr+" option:gt(0)").remove();
            $("#"+this.zoneIDStr+" option:gt(0)").remove();
            $("#"+this.gscopeIDStr+" option:gt(0)").remove();
            $("#"+this.shopDistrictIDStr+" option:gt(0)").remove();
            $("#"+this.shopZoneIDStr+" option:gt(0)").remove();
            $("#"+this.officeDistrictIDStr+" option:gt(0)").remove();
            $("#"+this.officeZoneIDStr+" option:gt(0)").remove();
            this.tempCityID = "";
            this.tempDistrictID = "";
            this.tempWebDistrictID="";
            this.tempShopDistrictID="";
            this.tempOfficeDistrictID="";
        }
        if (obj === this.districtIDStr) {
            gscopeID.value = "";
            $("#"+this.gscopeIDStr+" option:gt(0)").remove();
            this.tempDistrictID = "";
        }
        if (obj === this.webDistrictIDStr) {
            zoneID.value = "";
            $("#"+this.zoneIDStr+" option:gt(0)").remove();
            this.tempWebDistrictID = "";
        }
        if(obj===this.shopDistrictIDStr){
            shopZoneID.value = "";
            $("#"+this.shopZoneIDStr+" option:gt(0)").remove();
            this.tempShopDistrictID = "";
        }
        if(obj === this.officeDistrictIDStr){
            officeZoneID.value = "";
            $("#"+this.officeZoneIDStr+" option:gt(0)").remove();
            this.tempOfficeDistrictID = "";
        }

        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    }


    this.listen= function () {
        var form = layui.form;
        var e=this
        form.on("select("+e.cityIDStr+")", function (data) {
            console.log("ccc")
            var isCheck= e.bindDistrict(true, data.value , null,$("select[name='"+e.districtIDStr+"']")[0]);
            e.bindWebDistrict(isCheck, data.value, null,$("select[name='"+e.webDistrictIDStr+"']")[0]);
            e.bindShopDistrict(isCheck, data.value, null,$("select[name='"+e.shopDistrictIDStr+"']")[0]);
            e.bindOfficeDistrict(isCheck, data.value, null,$("select[name='"+e.officeDistrictIDStr+"']")[0]);

            e.bindGscope(true, isCheck?$("#"+e.districtIDStr).val():"", null,$("select[name='"+e.gscopeIDStr+"']")[0]);
            e.bindBusinessZone(true, isCheck?$("#"+e.webDistrictIDStr).val():"", null,$("select[name='"+e.zoneIDStr+"']")[0]);
            e.bindShopZone(true, isCheck?$("#"+e.shopDistrictIDStr).val():"", null,$("select[name='"+e.shopZoneIDStr+"']")[0]);
            e.bindOfficeZone(true, isCheck?$("#"+e.officeDistrictIDStr).val():"", null,$("select[name='"+e.officeZoneIDStr+"']")[0]);
        }.bind(this));



        form.on("select("+e.districtIDStr+")", function (data) {
            e.bindGscope(true, data.value, null,$("select[name='"+e.gscopeIDStr+"']")[0]);
        }.bind(this));

        form.on("select("+e.webDistrictIDStr+")", function (data) {
            var isCheck=  e.bindBusinessZone(true, data.value, null,$("select[name='"+e.zoneIDStr+"']")[0]);
            e.bindDistrictType(isCheck, data.value, null,$("select[name='"+e.districtTypeStr+"']")[0]);
        }.bind(this));

        form.on("select("+e.shopDistrictIDStr+")", function (data) {
            e.bindShopZone(true, data.value, null,$("select[name='"+e.shopZoneIDStr+"']")[0]);
        }.bind(this));

        form.on("select("+e.officeDistrictIDStr+")", function (data) {
            e.bindOfficeZone(true, data.value, null,$("select[name='"+e.officeZoneIDStr+"']")[0]);
        }.bind(this));

    }

    this.render= function (dataResult) {
        this.bindCity(false,dataResult==null?null: dataResult.cityID);
        this.bindDistrict(false,dataResult==null?null:dataResult.cityID, dataResult==null?null:dataResult.districtID,$("select[name='"+this.districtIDStr+"']")[0]);
        this.bindWebDistrict(false,dataResult==null?null:dataResult.cityID, dataResult==null?null:dataResult.webDistrictID,$("select[name='"+this.webDistrictIDStr+"']")[0]);
        this.bindBusinessZone(false,dataResult==null?null:dataResult.webDistrictID, dataResult==null?null:dataResult.zoneID,$("select[name='"+this.zoneIDStr+"']")[0])
        this.bindGscope(false,dataResult==null?null:dataResult.districtID, dataResult==null?null:dataResult.gscopeID,$("select[name='"+this.gscopeIDStr+"']")[0]);
        this.bindShopDistrict(false,dataResult==null?null:dataResult.cityID, dataResult==null?null:dataResult.shopDistrictID,$("select[name='"+this.shopDistrictIDStr+"']")[0]);
        this.bindOfficeDistrict(false,dataResult==null?null:dataResult.cityID, dataResult==null?null:dataResult.officeDistrictID, $("select[name='"+this.officeDistrictIDStr+"']")[0]);
        this.bindShopZone(false,dataResult==null?null:dataResult.shopDistrictID, dataResult==null?null:dataResult.shopZoneID, $("select[name='"+this.shopZoneIDStr+"']")[0]);
        this.bindOfficeZone(false, dataResult==null?null:dataResult.officeDistrictID, dataResult==null?null:dataResult.officeZoneID, $("select[name='"+this.officeZoneIDStr+"']")[0]);
        this.bindDistrictType(false, dataResult==null?null:dataResult.webDistrictID, dataResult==null?null:dataResult.districtType, $("select[name='"+this.districtTypeStr+"']")[0]);
    }

    if(isListPage){
        this.listInit();
    }
    else{
        this.infoInit();
    }
}




