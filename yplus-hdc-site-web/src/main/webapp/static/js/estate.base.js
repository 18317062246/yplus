var Estate = {};
    //默认初始化
    var estateDict = function () {
        this.dicData = [];
        try {
            this.dicData = sysParam;
        } catch (e) {
            this.dicData = [];
           
        } finally {
        }
        //用于数据搜索项配置
        this.itemConfig = {
            data:null,
            dicType: "",
            search:null
        };
        ///用于select(selt)/dl 下拉项值展示模板配置
        this.templSeltConfig = {
            defmode:true,
            attrValN: "value",   //属性值名
            defAttrV:"all",
            tagName: "option",   //生成数据项标签
            defval: "-请选择-",  //默认值
            dataN: "",  // 字典项名称key
            valN:""     //选择项值key
        }
        var enumItemDic = "EnumItem";
        var enumDicName = "EnumName";
        var enumVal = "ItemID";
        var enumText = "ItemName";
        var enumItemCSelt = [{ dicType: enumItemDic }, { dataN: enumText, valN: enumVal }];
        var enumItemCSeltDef_1 = [{ dicType: enumItemDic }, { dataN: enumText, valN: enumVal,defAttrV:"no" }];
        //此处为数据集合所有类型数据及查询数据项配置
        this.defConfig = {
            District: [{ dicType: "District", search: null }, { dataN: "DistrictName", valN: "DistrictID" }],
            Zone: [{ dicType: "Zone", search: null }, { dataN: "ZoneName", valN: "ZoneID" }],
            Gscope: [{ dicType: "Gscope", search: null }, { dataN: "GscopeName", valN: "GscopeID" }],
            Line: [{ dicType: "Line", search: null }, { dataN: "LineName", valN: "LineID" }],
            Station: [{ dicType: "Station", search: null }, { dataN: "StationName", valN: "StationID" }],
            EnumItem: enumItemCSelt,
            EnumItemSelt_1:enumItemCSeltDef_1,
            HouseType: enumItemCSelt,
            PropertyRight: enumItemCSelt,  //产权性质
            PeerCompanyEstate: [{ dicType: enumItemDic }], //行家楼盘
            BuildingNoSuffixSelt: [{ dicType: enumItemDic }, { dataN: enumText, valN: enumText, defval: "无" }]
        };
    }

    //数据项获取及搜索或指定数据搜索
    estateDict.prototype.getDataItems = function (option) {
        var opt = $.extend(this.itemsConfig, option);
        if (opt.dicType.length === 0) return undefined;

        var tData = opt.data;
        if (tData == null) {
            tData = (this.dicData)[opt.dicType] ||[];
        }
        if (typeof opt.search === "function") {
            return $.grep(tData, opt.search);
        } 
        return tData;
    }
    estateDict.prototype.getEnumItems = function (callback) {
        var option = $.extend(this.itemConfig, {
            dicType: "EnumItem",
            search: function (n, i) {
                if (typeof callback === "function") {
                    return callback(n, i);
                } else {
                    return true;
                }
            }
        });
        return this.getDataItems(option);
    };

    //返回查询记录，多条默认去第一条
    estateDict.prototype.getEnumFirst = function (callback) {
        var data = this.getEnumItems(callback);
        return (data || [])[0]||[];
    };
    //返回查询记录，多条默认去第一条
    estateDict.prototype.getEnumItemName = function (callback) {
        var item = this.getEnumFirst(callback);
        if (!item) return "";
        return (item.ItemName || "");
    };
    //select/dl 等下拉项值生成templ html模板
    estateDict.prototype.seltTempl = function (data,option) { 
        var cof = $.extend(this.templSeltConfig, option);
        var templHtml = $("<temp>");
        if (cof.defmode) {
            var $defHtml = $("<" + cof.tagName + ">");
            $defHtml.attr(cof.attrValN, cof.defAttrV);
            $defHtml.text(cof.defval);
            templHtml.append($defHtml[0]);
        }
        $.each(data, function (i, e) {
            var name = e[cof.dataN || ""];
            var value = e[cof.valN || ""];
            if (name != undefined && value != undefined &&  (name+"").length >0&& (value+"").length > 0 ) {
                var $temp = $("<" + cof.tagName + ">");
                $temp.attr(cof.attrValN, value);
                $temp.text(name);
                templHtml.append($temp[0]);
            } 
        });
        return templHtml.html();
    } 

    ///ele：元素对象 选择器例：#id .class itemOpt:itemConfig templOpt:templOption
    estateDict.prototype.seltSet = function (ele, itemOpt, templOpt) {
        var tiOpt = $.extend(this.itemConfig, itemOpt);
        var tlOpt = $.extend(this.templSeltConfig, templOpt);
        var data = this.getDataItems(tiOpt);
        var templHtml = this.seltTempl(data, tlOpt);
        $(ele).html(templHtml); 
    }
    //自定义模板获取项，默认为选择项
    estateDict.prototype.commTemlSet = function (ele, itemOpt,templ) {
        var templHtml = "";
        var tiOpt = $.extend(this.itemConfig, itemOpt);
        var data = this.getDataItems(tiOpt);
        if (typeof templ === "function") {
            templHtml = templ(data);
        } else {   // 默认为下拉选择模板
            var tlOpt = $.extend(this.templSeltConfig, templ);
            templHtml = this.seltTempl(data, tlOpt);
        }
        $(ele).html(templHtml);
    }
    //字典值获取指定配置项(config)
    estateDict.prototype.seltCInit = function (ele, configType, search) {
        var option = configType || [];
        var tiOpt = $.extend(this.itemConfig, $(option)[0]);
        var tlOpt = $.extend(this.templSeltConfig, $(option)[1]);
        if (typeof search === "function") {
            var tiOpt = $.extend(this.itemConfig, { search: search }); 
        }
        this.seltSet(ele, tiOpt, tlOpt);
    }

    //所有字典项 指定配置项名(内部获取配置项可防止修改)
    estateDict.prototype.seltInit = function (ele, strType, search) {
        var option = this.defConfig[strType]; 
        if (option == undefined) return;
        var tiOpt = $.extend(this.itemConfig, $(option)[0], { search: search });
        var tlOpt = $.extend(this.templSeltConfig, $(option)[1]);
        if (typeof search === "function") {
            tiOpt = $.extend(this.itemConfig, { search: search });
        }
        this.seltSet(ele, tiOpt, tlOpt);
    }
    
    //公共自定义数据输出及模板
    estateDict.prototype.commInit = function (ele, strType, search,templ) {
        var option = this.defConfig[strType];
        if (option == undefined) return;
        var tiOpt = $.extend(this.itemConfig, $(option)[0], { search: search });
        var tlOpt = {};
        if (typeof templ === "function") {
            tlOpt = templ;
        } else {
            tlOpt = $.extend(this.templSeltConfig, $(option)[1]);
        }
        if (typeof search === "function") {
            tiOpt = $.extend(this.itemConfig, { search: search });
        }
        this.commTemlSet(ele, tiOpt, tlOpt);
    }
    //字典参数项值查询
    estateDict.prototype.seltEnumItemsInit = function (ele, search, templ) {
        var strType = "EnumItem";
        if (typeof templ === "function") {
            this.commInit(ele, strType, search, templ);
        } else {
            this.seltInit(ele, strType, search);
        }
    }
 
//estateDict.prototype.
    //此处提供枚举使用方法
    //estateDict.prototype.seltItemsInit = function (ele, itemOpt, templOpt) {  
    //    $.extend(itemOpt, { data: dicData["EnumItem"] });
    //    this.seltInit(ele, itemOpt, templOpt);
    //}
    var dicItems = new estateDict();
   
    //body 预留扩展 
    Estate.dicLoad = function (body, callback) {
        var diclist =  new estateDict();
        callback(body,diclist);
    };
    Estate.autocomplete = function (ele) {
    //    $( "#birds" ).autocomplete({
    //        source: function( request, response ) {
    //            $.ajax( {
    //                url: "search.php",
    //                dataType: "jsonp",
    //                data: {
    //                    term: request.term
    //                },
    //                success: function( data ) {
    //                    response( data );
    //                }
    //            } );
    //        },
    //        minLength: 2,
    //        select: function( event, ui ) {
    //            log( "Selected: " + ui.item.value + " aka " + ui.item.id );
    //        }
    //    });
    //} );
    };

    //时间格式化 yyyy-MM-dd hh:mm:ss
    Date.prototype.Format = function (fmt) {
        var o = {
            "M+": this.getMonth() + 1, //月份 
            "d+": this.getDate(), //日 
            "h+": this.getHours(), //小时 
            "m+": this.getMinutes(), //分 
            "s+": this.getSeconds(), //秒 
            "q+": Math.floor((this.getMonth() + 3) / 3), //季度 
            "S": this.getMilliseconds() //毫秒 
        };
        if (/(y+)/.test(fmt)) fmt = fmt.replace(RegExp.$1, (this.getFullYear() + "").substr(4 - RegExp.$1.length));
        for (var k in o)
            if (new RegExp("(" + k + ")").test(fmt)) fmt = fmt.replace(RegExp.$1, (RegExp.$1.length == 1) ? (o[k]) : (("00" + o[k]).substr(("" + o[k]).length)));
        return fmt;
    }

       //estateComm.
    //var Estate = function () {
    //    this.ajaxConfog = {
    //        type: "",
    //        url: "",
    //        data: "",
    //        callback: function () { }
    //    };  
    //};

    //Estate.prototype.set = function (option) {
    //    var that = this;
    //    $.extend(true, that.ajaxConfog, option);
    //    return that;
    //}

    //Estate.prototype.msg = function (msg,callback) {
    //    if (typeof callback == 'function')
    //        callback(msg);
    //    else
    //        alert(msg);
    //}

    //Estate.prototype.ajaxData = function (options,callback) {
    //    var option = this.set(options),thisEst = $(this);
    //    $.ajax({
    //        type:option.type,
    //        url: option.url,
    //        data: option.data,
    //        success: function (data) {
    //            var dv = callbackl(data); 
    //        },
    //        error: function (xhl) {
    //            thisEst("异常错误");
    //        }
    //    });
    //}  
 

    //Estate.cookie = function () {

    //}

    //function setCookie(c_name, value, expiredays, path) {
    //    var exdate = new Date();
    //    exdate.setDate(exdate.getDate() + expiredays);
    //    document.cookie = c_name + "=" + escape(value) + ((expiredays == null) ? "" : ";expires=" + exdate.toGMTString()) + ";" + ((path == null) ? "" : "path=" + escape(path));
    //}

    //function getCookie(c_name) {
    //    if (document.cookie.length > 0) {
    //        c_start = document.cookie.indexOf(c_name + "=");
    //        if (c_start != -1) {
    //            c_start = c_start + c_name.length + 1;
    //            c_end = document.cookie.indexOf(";", c_start);
    //            if (c_end == -1) c_end = document.cookie.length;
    //            return unescape(document.cookie.substring(c_start, c_end));
    //        }
    //    }
    //    return "";
    //}

    //function delCookie(name) {
    //    var date = new Date();
    //    date.setTime(date.getTime() - 10000);
    //    document.cookie = name + "=a; expires=" + date.toGMTString() + ";path=*";
    //}