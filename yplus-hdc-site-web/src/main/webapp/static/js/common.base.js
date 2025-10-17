/*
document.write(
    '<meta charset="utf-8" />' +
    '<meta name="viewport" content="width=device-width, initial-scale=1.0" />' +
    '<meta http-equiv="X-UA-Compatible" content="IE=edge" />' +
    '<link href="/static/lib/jqueryUI/jquery-ui.min.css" rel="stylesheet" />' +
    '<link href="/static/js/swfUpload/webuploader.css" rel="stylesheet" />' +
    '<link href="/static/css/centanet.css" rel="stylesheet" />' +
    '<script src="/static/lib/jquery.min.js"></script>' +
    '<script src="/static/lib/jqueryUI/jquery-ui.min.js"></script>' +
    '<script src="/static/lib/jquery.tmpl.min.js"></script>' +
    '<script src="/static/lib/json2.js"></script>' +
    '<script src="/static/js/estate.base.js"></script>' +
    '<script src="/static/js/swfUpload/webuploader.min.js"></script>' +
    '<script src="/static/js/common.js"></script>' +
    '<script src="/static/js/head.js"></script>' +
    '<link rel="stylesheet" type="text/css" href="https://unpkg.com/layui@2.6.8/dist/css/layui.css" />' +
    '<script type="text/javascript" src="https://unpkg.com/layui@2.6.8/dist/layui.js"></script>');*/

var pageIndex=1;
var pageSize=20;
var tempTotalCount = -1;
var deleteflag=false;




var jumpcheck = function (first, data,querycallback,rendercallback) {
    console.log("数量对比 " + (tempTotalCount - data.totalCount));
    if ((tempTotalCount - data.totalCount) == 0) {
        console.log("数量无变化 " + tempTotalCount + " " + data.totalCount);
    } else {
        if (first != true) {//删除数量变化，可能导致页数有问题
            console.log("数量有变化 " + tempTotalCount + " " + data.totalCount);
            querycallback(null, null, rendercallback);
        } else {
            if(deleteflag==true){
                deleteflag=false;
                console.log("数量有变化但第一次 是删除" + tempTotalCount + " " + data.totalCount);
                querycallback(null, null, rendercallback);
            }
            else{
                console.log("数量有变化但第一次 不是删除" + tempTotalCount + " " + data.totalCount);
            }

        }
        tempTotalCount = data.totalCount;
    }
}

/*var queryrender= function (data,jumpCallback) {
    var laypage = layui.laypage;
    layui.use(['laypage'], function () {
        laypage.render({
            elem: 'page' //注意，这里的 test1 是 ID，不用加 # 号
            , count: data.totalCount //数据总数，从服务端得到
            , limit: pageSize
            , last: '末页'
            , curr: pageIndex
            , first: '首页'
            , prev: '上一页'
            , next: '下一页'
            , limits:[10,20, 30, 40, 50]
            , layout:['count','limit','prev', 'page', 'next','skip']
            , jump: function (obj, first) {
                jumpCallback(obj, first, data);
            }
        });
    });
}

var jump=function (obj, first, data) {
    pageIndex = obj.curr;
    pageSize = obj.limit
    query(data, first, function (data) {
        $(tdHtmlName).empty();
        if (data.data.length > 0) {
            $(tdTmplName).tmpl(data.data).appendTo(tdHtmlName);
        } else {
            var notHtml = "<tr><td align='center' colspan=" + ($(tdTmplName).attr("length")) + ">暂无数据</td></tr>";
            $(notHtml).appendTo(tdHtmlName);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("checkbox");
        });
        jumpcheck(first, data,query,queryrender);
    });
}*/

var importExcel=function (obj, convert, callback) {
    var files = obj.pushFile()
    var fileArr = Object.values(files)// 注意这里的数据需要是数组，所以需要转换一下
    // 用完就清理掉，避免多次选中相同文件时出现问题
    for (var index in files) {
        if (files.hasOwnProperty(index)) {
            delete files[index]
        }
    }
    try {
        LAY_EXCEL.importExcel(fileArr, {
            // 可以在读取数据的同时梳理数据
            fields: convert
        }, function (data, book) {
            console.log('aaa',data)
            // data: {1: {sheet1: [{id: 1, name: 2}, {...}]}}// 工作表的数据对象
            // book: {1: {Sheets: {}, Props: {}, ....}} // 工作表的整个原生对象，https://github.com/SheetJS/js-xlsx#workbook-object
            // 也可以全部读取出来再进行数据梳理
            /*        data = excel.filterImportData(data, {
                      'id': 'A'
                      , 'username': 'B'
                      , 'experience': 'C'
                      , 'sex': 'D'
                      , 'score': 'E'
                      , 'city': 'F'
                      , 'classify': 'G'
                      , 'wealth': 'H'
                      , 'sign': 'I'
                    })*/
            // 如果不需要展示直接上传，可以再次 $.ajax() 将JSON数据通过 JSON.stringify() 处理后传递到后端即可
            /**
             * 2019-06-21 JeffreyWang 应群友需求，加一个单元格合并还原转换
             * 思路：
             * 1. 渲染时为每个cell加上唯一的ID，demo里边采用 table-export-文件索引-sheet名称-行索引-列索引
             * 2. 根据 book[文件索引].Sheets[sheet名称]['!merge'] 参数，取左上角元素设置 colspan 以及 rowspan，并删除其他元素
             */
            console.log(data[0]['sheet1'])
            callback(data[0]['sheet1'])

        })
    } catch (e) {
        layer.msg('失败', { icon: 2 });
    }
}


var bindSelectStairType=function (sname) {
    var request={enumName: "StairType", isShow: true};
    ajaxPagingResult($,"/dictionarymanage/enumitem/list",request,function (data) {
        var selectStairType =$("select[name='"+sname+"']")[0];
        console.log("select[name='"+sname+"']")
        $(selectStairType).html("<option value=''>楼梯类型</opton>");
        $(data.data).each(function (i, e) {
            $(selectStairType).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
        });
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindSelectAddress=function (detailAddressList,name) {
    $("select[name='"+name+"']").each(function (j,k) {
        var selectAddress =k;
        console.log("select[name='"+name+"']")
        $(selectAddress).html("<option value=''>栋座地址</opton>");
        $(detailAddressList).each(function (i, e) {
            console.log(666666666,e.address)
            $(selectAddress).append("<option value='" + e.addressID + "'>" +e.address + "</option>");
        });
    })

}


var bindSelectDirection=function (name,value) {
    var request={enumName: "Direction"};
    ajaxPagingResult($,"/dictionarymanage/enumitem/list",request,function (data) {

        $("select[name='"+name+"']").each(function (j,k) {


            var selectDirection =k;
            console.log("select[name='"+name+"']")
            $(selectDirection).html("<option value=''>朝向</opton>");
            $(data.data).each(function (i, e) {
                $(selectDirection).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
            });
            if (value != null) {
                $(selectDirection).val(value);
            }
        })


        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindSelectBuildingNoSuffix=function (name,value) {
    var request={enumName: "BuildingNoSuffix"};
    ajaxPagingResult($,"/dictionarymanage/enumitem/list",request,function (data) {
        var selectDirection =$("select[name='"+name+"']")[0];
        console.log("select[name='"+name+"']")
        $(selectDirection).html("<option value=''>后缀</opton>");
        $(data.data).each(function (i, e) {
            $(selectDirection).append("<option value='" + e.enumItemName + "'>" +e.enumItemName + "</option>");
        });
        if (value != null) {
            $(selectDirection).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindFloorHeightType=function (name,value) {
    var request={enumName: "FloorHeightType"};
    ajaxPagingResult($,"/dictionarymanage/enumitem/list",request,function (data) {
        var select =$("select[name='"+name+"']")[0];
        console.log("select[name='"+name+"']")
        $(select).html("<option value=''>物业类型</opton>");
        $(data.data).each(function (i, e) {
            $(select).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
        });
        if (value != null) {
            $(select).val(value);
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}

var bindSelectPropertyUsage=function (name) {
    var request={enumName: "PropertyUsage", isShow: true};
    ajaxPagingResult($,"/dictionarymanage/enumitem/list",request,function (data) {
        var selectPropertyUsage =$("select[name='"+name+"']")[0];
        $(selectPropertyUsage).html("<option value=''>物业用途</opton>");
        $(data.data).each(function (i, e) {

            $(selectPropertyUsage).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
        });
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    },false)
}

var bindSelectEstateBusinessType=function (estateBusinessTypeName) {
    var request={enumName: "EstateBusinessType", isShow: true};
    ajaxPagingResult($,"/dictionarymanage/enumitem/list",request,function (data) {
        var selectEstateBusinessType =$("select[name='"+estateBusinessTypeName+"']")[0];
        console.log("select[name='"+estateBusinessTypeName+"']")
        $(selectEstateBusinessType).html("<option value=''>划盘用途</opton>");
        $(data.data).each(function (i, e) {
            $(selectEstateBusinessType).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
        });
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    },false)
}

var bindBuildingType=function (buildingTypeName,besides) {
    var request={enumName: "BuildingType"};
    ajaxPagingResult($,"/dictionarymanage/enumitem/list",request,function (data) {
        var roomNoRule =$("select[name='"+buildingTypeName+"']")[0];

        $(roomNoRule).html("<option value=''>栋座类型</opton>");
        $(data.data).each(function (i, e) {
            //alert(besides)
            if(besides!=null&& besides==e.enumItemName){
            }
            else {
                $(roomNoRule).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
            }

        });
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    },false)
}

var queryBuildingType=function (callback, sync){
    var request={enumName: "BuildingType"};
    ajaxPagingResult($,"/dictionarymanage/enumitem/list",request,function (data) {
        callback(data)
    },sync)
}

var bindRoomNoRule=function (roomNoRuleName,value) {
    var request={enumName: "RoomNoRule"};
    ajaxPagingResult($,"/dictionarymanage/enumitem/list",request,function (data) {
        var roomNoRule =$("select[name='"+roomNoRuleName+"']")[0];

        $(roomNoRule).html("<option value=''>房号规则</opton>");
        $(data.data).each(function (i, e) {
            $(roomNoRule).append("<option value='" + e.enumItemID + "'>" +e.enumItemName + "</option>");
        });
        if (value != null) {
            $(roomNoRule).val(value);
        }

        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    },false)
}



var getSumoSelectValues=function (obj){
    var lis=obj.next().find("li.selected");
    var arr=[];
    $.each(lis, function (i, e) {
        arr.push($(e).find("label").text())
    });
    return arr;
}

var bindPortConfiguration=function (tmplName,HtmlName, portConfigurationlist) {
    var request = {enumName: "PortConfiguration", isShow: true};
    ajaxPagingResult($, "/dictionarymanage/enumitem/list", request, function (data) {
        $(HtmlName).empty();
        if (data.data.length > 0) {
            if (portConfigurationlist != null) {
                $(data.data).each(function (index, item) {
                    $(portConfigurationlist).each(function (i, e) {
                        if (item.enumItemID == e.id) {
                            data.data[index]["value"] = e.value;
                        }
                    })
                })
            }
            console.log("aaa", data.data)
            $(tmplName).tmpl(data.data).appendTo(HtmlName);
        }
    })
}

var getPortConfiguration=function (submitData) {
    var list=[]
    var request = {enumName: "PortConfiguration", isShow: true};
    ajaxPagingResult($, "/dictionarymanage/enumitem/list", request, function (data) {
        $(data.data).each(function (i, e) {
            var key="portConfiguration"+e.enumItemID;
            console.log(111,submitData.field[key]);
            list.push({"id":e.enumItemID,"value":submitData.field[key]})
        });
    },false)
    return list;
}

var bindPropertyUsage=function (obj) {
    var request = {enumName: "PropertyUsage", isShow: true};
    ajaxPagingResult($, "/dictionarymanage/enumitem/list", request, function (data) {
        var propertyUsage = obj;
        $(data.data).each(function (i, e) {
            $(propertyUsage).append("<option value='" + e.enumItemID + "'>" + e.enumItemName + "</option>");
        });
        obj.SumoSelect({
            //placeholder:"请选择1",
            csvDispCount :  0
        });
    })
}

var bindBigEstateAddress=function(obj,detailAddress,value) {
    $(obj).empty()
    $(obj).append('<option></option>');
    console.log(8888888888)
    var estateAddresslist=detailAddress==null?[]: detailAddress.split(',');
    var data=[]

    var flag=false;
    $(estateAddresslist).each(function (index,item) {
        if(value!=null){
            if(item==value){
                flag=true
            }
        }
        data.push({"id":item,"text":item});
    })

    if(value!=null){
        if(flag==false){
            data.push({"id":value,"text":value});
        }
    }
    console.log("678",data)

    $(obj).select2({
        tags: true,
        language: {
            noResults: function(params) {
                return '暂无数据';
            }
        },
        placeholder: '请选择',
        allowClear: true,
        data: data,
    });

    if(value!=null){
        console.log("aaaaaaaaaaaa")
        $(obj).val(value).trigger("change");
    }
}

var bindSchoolName=function(obj,tags) {
    $(obj).select2({
        language: {
            noResults: function(params) {
                return '暂无数据';
            }
        },
        //laceholderOption: "first",
        placeholder: '请输入学校名称',
        allowClear: true,
        tags: tags==null?false:true,
        ajax: {
            async:true,
            url: '/estatemanage/searchSchool',
            type: "POST",
            contentType: "application/json",
            data: function (params) {
                var query = {
                    "pageIndex": 1,
                    "pageSize": 20,
                    "schoolNameMatch": params.term
                }
                return JSON.stringify(query);
            },
            processResults: function (data) {
                var list = [];
                console.log(data);
                $(data.result.list).each(function (i, e) {
                    list.push({"id": e.schoolID, "text": e.schoolName})
                });
                console.log(list);
                return {
                    results: list
                };
            }
        }
    });
}

var bindEstateName=function(obj,isBigEstate,estates,max,type,tags) {
    $(obj).select2({
        language: {
            noResults: function(params) {
                return '暂无数据';
            }
        },
        //laceholderOption: "first",
        placeholder: '请输入楼盘名称',
        allowClear: true,
        //tags: tags==null?false:true,
/*        createTag: function (params) {
            /!*            // Don't offset to create a tag if there is no @ symbol
                        if (params.term.indexOf('@') === -1) {
                            // Return null to disable tag creation
                            return null;
                        }*!/

            var flag = false;
            ajaxPagingResult($, "/estateframe/info/list", {
                "pageIndex": 1,
                "pageSize": 1,
                "isBigEstate": isBigEstate == null ? false : isBigEstate,
                "estateName": params.term
            }, function (data) {
                if (data.data.length > 0) {
                    flag = true;
                }
            }, false)

            if (flag) {
                return {
                    id: params.term,
                    text: params.term
                }
            }
            else{
                return null;
            }
        },*/

        insertTag: function (data, tag) {

            if(data.length>0){
                data.unshift(tag);
            }

        },
        ajax: {
            async:true,
            url: '/estateframe/info/list',
            type: "POST",
            contentType: "application/json",
            data: function (params) {
                var query = {
                    "pageIndex": 1,
                    "pageSize": 20,
                    "isBigEstate": isBigEstate == null ? false : isBigEstate,
                    "estateName": params.term
                }
                return JSON.stringify(query);
            },
            processResults: function (data) {
                var list = [];
                console.log(data);
                $(data.data).each(function (i, e) {
                    var name = "";
                    if(type==1){
                        name =  e.estateName;
                    }
                    else{
                        name = e.businessDistrictName + " " + e.businessZoneName + " " + e.estateName;
                    }
                    list.push({"id": name, "text": name})
                });
                console.log(list);
                return {
                    results: list
                };
            }
        }
    });

    $(estates).each(function (index,item) {
        // create the option and append to Select2
        if(item.estateID!=null&&item.estateID!=0){
            console.log("123",item.estateID)
            var option = new Option(item.estateName, item.estateID, false, true);
            obj.append(option).trigger('change');
        }

    })
}

var bindMappingFloor=function(obj,mappingFloor) {

    $(obj).select2({
        language: {
            noResults: function (params) {
                return '暂无数据';
            }
        },
        //laceholderOption: "first",
        placeholder: '请输入楼层字典名称',
        allowClear: true,
        ajax: {
            async: true,
            url: '/floor/mapping/list',
            type: "POST",
            contentType: "application/json",
            processResults: function (data, params) {
                var list = [];
                console.log(data, params);
                $(data.result).each(function (i, e) {
                    if (e.FloorName.indexOf(params.term) > -1 || params.term == null) {
                        list.push({"id": e.MappingFloorID, "text": e.FloorName + "(" + e.SearchFloor + ")"})
                    }

                });
                console.log(list);
                return {
                    results: list
                };
            }
        }
    });


    if (mappingFloor != null && mappingFloor.mappingFloorID != null && mappingFloor.mappingFloorID !== 0) {
        queryMappingFloor(function (result) {
            $(result).each(function (i, e) {
                if(e.MappingFloorID===mappingFloor.mappingFloorID){
                    var option = new Option(e.floorName + "(" + e.searchFloor + ")", mappingFloor.mappingFloorID, false, true);
                    obj.append(option);
                    obj.trigger('change');
                }
            });
        })

    }
}



var queryMappingFloor=function (callback) {
    ajaxPagingResult($,"/floor/mapping/list",{
    },function (data) {
        callback(data.result)
    })
}

var bindEstate2=function(obj,isBigEstate,estates,max,type,tags) {
    $(obj).select2({
        language: {
            noResults: function(params) {
                return '暂无数据';
            }
        },
        //laceholderOption: "first",
        placeholder: '请输入楼盘名称',
        allowClear: true,
        tags: tags==null?false:true,
        ajax: {
            async:true,
            url: '/estateframe/info/list',
            type: "POST",
            contentType: "application/json",
            data: function (params) {
                var query = {
                    "pageIndex": 1,
                    "pageSize": 20,
                    "isBigEstate": isBigEstate == null ? false : isBigEstate,
                    "estateName": params.term
                }
                return JSON.stringify(query);
            },
            processResults: function (data) {
                var list = [];
                console.log(data);
                $(data.data).each(function (i, e) {
                    let name = "";
                    if(type==1){
                        name =  e.estateName;
                    }
                    else if(type==11){
                        name =  e.districtName + " " + e.gscopeName+" "+e.estateName;
                    }
                    else if(type=='sz'){
                        let temp="";
                        if(e.businessDistrictName!='无'&&!!e.businessDistrictName){
                            temp+="住宅/";
                        }
                        if(e.shopDistrictName!='无'&&!!e.shopDistrictName){
                            temp+="商铺/";
                        }
                        if(e.officeDistrictName!='无'&&!!e.officeDistrictName){
                            temp+="写字楼/";
                        }
                        if(!!temp){
                            temp=temp.substring(0, temp.length - 1);
                            temp="（"+temp+"）"
                        }

                        name = e.districtName + " " + e.gscopeName+" "+e.estateCode + " " + e.estateName+temp;
                    }
                    else{
                        name = e.districtName + " " + e.gscopeName+" "+e.estateCode + " " + e.estateName;
                    }
                    console.log('type22222222222222',name)
                    list.push({"id": e.estateID, "text": name})
                });
                console.log('type11111111111111',type)
                console.log(list);
                return {
                    results: list
                };
            }
        }
    });

    console.log('yyyyyyyyyyyy',estates)
    $(estates).each(function (index,item) {
        // create the option and append to Select2
        if(item.estateID!=null&&item.estateID!=0){
            let name = "";
            if(type==1){
                name =  item.estateName;
            }
            else if(type==11){
                name =  item.districtName + " " + item.gscopeName+" "+item.estateName ;
            }
            else{
                name = item.districtName + " " + item.gscopeName+" "+item.estateCode + " " + item.estateName;
            }
            console.log('type3333333333',type)
            console.log("123",item.estateID)
            var option = new Option(name, item.estateID, false, true);
            obj.append(option);
        }

        //obj.select2('val',item.estateID)
        //obj.val([item.estateID]).trigger('change');

    })
    obj.trigger('change');
/*    // manually trigger the `select2:select` event
    studentSelect.trigger({
        type: 'select2:select',
        params: {
            data: data
        }
    });*/
}

var addAddress=function (obj,addressList) {
    $(addressList).each(function (index,item) {
        var option = new Option(item.address, item.addressID, false, true);
        obj.append(option);
        console.log('呵呵2',item);

    })
    obj.trigger('change');
}

var bindAddress=function (obj,addressList,parentEstateID,estateIds,callback) {
    $(obj).select2({
        language: {
            noResults: function(params) {
                return '暂无数据';
            }
        },
        placeholder: '请输入地址',
        allowClear: true,
        ajax: {
            async:true,
            url: '/estateframe/address/search',
            type: "POST",
            contentType: "application/json",
            data: function (params) {
                var query = {
                    "parentEstateID": parentEstateID,
                    "estateIds": estateIds,
                    "address": params.term,
                    "count":100
                }
                return JSON.stringify(query);
            },
            processResults: function (data) {
                var list = [];
                console.log('ggggggggggggggggg',data);
                $(data.result.estateAddressPoList).each(function (i, e) {
                    list.push({"id": e.addressID, "text": e.address})
                });
                console.log('呵呵1',list);
                if(callback!=null){
                    callback(data.result.estateAddressPoList)
                }

                return {
                    results: list
                };
            }
        }
    });

    $(addressList).each(function (index,item) {
        var option = new Option(item.address, item.addressID, false, true);
        obj.append(option);
        console.log('呵呵2',item);

    })
    obj.trigger('change');

}

var bindEstate=function(obj,isBigEstate,bigestateIDs,max){
    ajaxPagingResult($,"/estateframe/info/list",{
        "pageIndex": 1,
        "pageSize": 10000,
        "isBigEstate":isBigEstate==null?false:isBigEstate,
    },function (data) {
        $(data.data).each(function (i, e) {
            $(obj).append("<option value='" + e.estateID + "'>"+e.businessDistrictName+" " +e.businessZoneName+" "+ e.estateName + "</option>");
        });
        var sumo= obj.SumoSelect({
            max:max==null?1:max,
            search:true,
            csvDispCount :  5
        });
        if(bigestateIDs!=null){
            console.log("aaa"+bigestateIDs)
            $(bigestateIDs).each(function (index,item) {
                $(obj)[0].sumo.selectItem(item.toString());
            })
            $(obj)[0].sumo.reload()
        }
    })
}

var initBuildingSumo=function (obj) {
    $(obj).empty();
    obj.SumoSelect({
        max:1,
        search:true,
        csvDispCount :  5
    });
}

var clearBuildingSumo=function (obj) {
    $(obj).empty();
    var buildingSumoObj = $(obj)[0].sumo
    console.log("111",buildingSumoObj)
    buildingSumoObj.reload()
}

var bindBuildingSumo=function(obj,estateID){
    ajaxPagingResult($,"/building/info/list",{
        "pageIndex": 1,
        "pageSize": 10000,
        "estateID":estateID,
    },function (data) {
        $(obj).empty();
        $(data.data).each(function (i, e) {
            $(obj).append("<option value='" + e.buildingID + "'>" +e.buildingName + "</option>");
        });
        console.log(2222,$(obj))
        obj.each(function (index, item) {
            //console.log(1111)
            var buildingSumoObj = item.sumo
            console.log("111", buildingSumoObj)
            buildingSumoObj.reload()
            //console.log(item)
        });

/*        var buildingSumoObj = $(obj)[0].sumo
        console.log("111",buildingSumoObj)
        buildingSumoObj.reload()*/

    })
}

var bindBuildingSumo2=function(obj,estateID,pageSize) {
    $(obj).select2({
        //laceholderOption: "first",
        language: {
            noResults: function(params) {
                return '暂无数据';
            }
        },
        placeholder: '请选择',
        allowClear: true,
        ajax: {
            async:true,
            url: '/building/info/list',
            type: "POST",
            contentType: "application/json",
            data: function (params) {
                var query = {
                    "pageIndex": 1,
                    "pageSize":pageSize==null? 20:pageSize,
                    "estateID":estateID,
                    "buildingName": params.term
                }
                return JSON.stringify(query);
            },
            processResults: function (data) {
                var list = [];
                console.log(data);
                $(data.data).each(function (i, e) {
                    list.push({"id": e.buildingID, "text": e.buildingName})
                });
                console.log(list);
                return {
                    results: list
                };
            }
        }
    });


}

var bindPropertyUsageValue=function (obj,data) {
    $(data.result.propertyUsageObjects).each(function (i, e) {
        $(obj)[0].sumo.selectItem(e.itemID.toString());
    });
    $(obj)[0].sumo.reload()
}


var bindDate=function (idf,callback,type){
    layui.use('laydate', function(){
        var laydate = layui.laydate;
        //执行一个laydate实例
        laydate.render({
            elem: idf, //指定元素
            type:(!type==true)?"year":type
        });
        if(callback!=null){
            callback();
        }
    });
}

var buttonAjax=function(target,callbackAjax){
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form;
        layer.confirm('确定吗？', {
            btn: ['确定', '取消'] //按钮
        }, function (index) {
            callbackAjax(function () {
                layer.msg('成功', { icon: 1 });
                layer.close();
            });
        }, function () {
            layer.close();
        });
    });
}

var buttonConfirm=function(type,callbackAjax,isClose) {
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form;
        layer.confirm('确定' + type + '吗？', {
            btn: ['确定', '取消'] //按钮
        }, function (index) {
            callbackAjax(function () {
                layer.msg('成功', {icon: 1});
                layer.close();
                if (isClose != null) {
                    if (isClose === true) {
                        layer.confirm(type + '成功！是否关闭页面？', {
                            btn: ['关闭'] //按钮
                        }, function () {
                            window.close();
                        });
                    }
                }
            });
        }, function () {
            layer.close();
        });
    });
}


var buttonConfirmAjax=function(target,callbackAjax,isConfirm){
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form;
        layer.confirm('确定吗？', {
            btn: ['确定', '取消'] //按钮
        }, function (index) {
            callbackAjax(function () {
                layer.msg('成功', { icon: 1 });
                layer.close();
                if(isConfirm!=null){
                    if(isConfirm===true){
                        layer.confirm('成功！是否关闭页面？', {
                            btn: ['关闭'] //按钮
                        }, function () {
                            window.close();
                        });
                    }
                }

            });
        }, function () {
            layer.close();
        });
    });
}

var cbxButtonAjax=function (target,checked,callbackArray,callbackAjax) {
    var length = checked.length;
    if (length <= 0) {
        layer.msg("请选择数据(最少勾选一条数据)！")
        return;
    }
    var ids = [];
    $.each(checked, function (i, e) {
        var item = $(e);
        ids.push(callbackArray(item));
    });
    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form;
        layer.confirm('确定吗？', {
            btn: ['确定', '取消'] //按钮
        }, function (index) {
            callbackAjax(ids,function () {
                layer.msg('成功', { icon: 1 });
                layer.close();
            });
        }, function () {
            layer.close();
        });
    });
}

var ajaxDataResult=function($,url,data,callback,async){
    OpenLoading();
    $.ajax({
        type: "POST",
        async:async==null?true:async,
        url: url,
        data:  JSON.stringify(data),
        contentType: "application/json",
        success: function (data) {
            console.log(data);
            if(data!=null){
                if(data.resultNo==null){
                    layer.msg("登陆过期，请重新登陆", { icon: 2 });
                }
                else {
                    if(data.resultNo==0) {
                        callback(data);
                    }
                    else{
                        layer.msg("请求错误:" + data.message, { icon: 2 });
                    }
                }
            }
            else {
                layer.msg("请求错误:data为空", { icon: 2 });
            }
            CloseLoading();
        },
        error: function () {
            layer.msg("请求错误", { icon: 2 });
            CloseLoading();
        }
    });
}

var ajaxDataResultNoLoading=function($,url,data,callback,async){
    $.ajax({
        type: "POST",
        async:async==null?true:async,
        url: url,
        data:  JSON.stringify(data),
        contentType: "application/json",
        success: function (data) {
            console.log(data);
            if(data!=null){
                if(data.resultNo==null){
                    layer.msg("登陆过期，请重新登陆", { icon: 2 });
                }
                else {
                    if(data.resultNo==0) {
                        callback(data);
                    }
                    else{
                        layer.msg("请求错误:" + data.message, { icon: 2 });
                    }
                }
            }
            else {
                layer.msg("请求错误:data为空", { icon: 2 });
            }
        },
        error: function () {
            layer.msg("请求错误", { icon: 2 });
        }
    });
}

var queryEstateFrameDetail=function (estateID,callback) {
    ajaxDataResult($,"/estateframe/detail", {"estateId":estateID},function (data) {
        callback(data);
    })
}

var queryEstateFrameDetailSync=function (estateID,callback) {
    ajaxDataResult($,"/estateframe/detail", {"estateId":estateID},function (data) {
        callback(data);
    },false)
}

var checkSubEstateUseAddress=function (estateID,addressID,callback) {
    ajaxDataResult($,"/estateframe/subEstateUseAddress/check", {"estateID":estateID,"addressID":addressID},function (data) {
        callback(data);
    },false)
}

var queryEstateFrameBuildingDetail = function (buildingID, callback) {
    ajaxDataResult($, "/building/detail", {"buildingId": buildingID}, function (data) {
        callback(data);
    })
}

var queryCommunityDetail = function (estateID, callback,sync) {
    ajaxDataResult($, "/estateframe/detail", {"estateId": estateID}, function (data) {
        callback(data);
    },sync)
}

var winClose= function() {
    window.history.back()
    window.opener = null;
    window.open('', '_self');
    window.close();
}


var queryRoomHouseTypeImg = function (houseId, callback) {
    ajaxPagingResult($, "/house/housetypeimg", {
        "houseId": houseId
    }, function (data) {
        callback(data);
    })
}

//经纬度获取片区
var queryBusinessZoneByLatLong=function (longitudes,latitudes,callback) {
    ajaxDataResultNoLoading($, "/dictionarymanage/BusinessZoneByLatLong", {"longitudes": longitudes,"latitudes":latitudes}, function (data) {
        callback(data);
    })
}

//经纬度获取板块
var queryGscopeByLatLong=function (longitudes,latitudes,callback) {
    ajaxDataResultNoLoading($, "/dictionarymanage/GscopeByLatLong", {"longitudes": longitudes,"latitudes":latitudes}, function (data) {
        callback(data);
    })
}

var ajaxPagingResult=function($,url,data,callback,async,isLoading){
    console.log('xxxxxxxxxxxxxxxxxxxxx',isLoading)
    if(isLoading==null||typeof isLoading=='undefined'){
        isLoading=true;
    }

    if(isLoading){
        console.log('ggggggggggggggggggggggggggg',isLoading)
        OpenLoading();
    }

    $.ajax({
        type: "POST",
        url: url,
        data:  JSON.stringify(data),
        async:async==null?true:async,
        contentType: "application/json",
        success: function (data) {
            console.log(data);
            if(data!=null) {
                if(data.resultNo==null){
                    layer.msg("登陆过期，请重新登陆", { icon: 2 });
                }
                else {
                    if(data.resultNo==0) {
                        callback(data);
                    }
                    else{
                        layer.msg("请求错误:" + data.message, { icon: 2 });
                    }
                }
            }
            else{
                layer.msg("请求错误:data为空", { icon: 2 });
            }
            if(isLoading){
                CloseLoading();
            }

        },
        error: function () {
            layer.msg("请求错误", { icon: 2 });
            if(isLoading){
                CloseLoading();
            }
        }
    });
}

var getQueryString =function(name) {
    var reg = new RegExp("(^|&)"+ name +"=([^&]*)(&|$)",'i');
    var r = window.location.search.substr(1).match(reg);
    if(r!=null)return  unescape(r[2]); return null;
}

var checkMultipleSelectRequired=function (obj) {
    var val=$(obj).val();
    console.log(val,"aaaaaaaaaaaaa")
    if(val==null||val===""){
        var cname = $(obj).attr("cname");
        console.log(cname,"cname1")
        if(cname==null||cname===""){
            cname="必填项"
            console.log(cname,"cname2")
        }
        console.log(cname,"cname3")
        layer.msg(cname+'不能为空',{icon: 5})
        return false
    }
    return true;
}

var checkDataFiled=function (data) {
    for(var p in data.field){
        if(data.field[p]==""){
            data.field[p]=null
        }
    }
}

var checkDataFiledNumber=function (data, arr) {
    for (var q in arr){
        var flag=false;
        for(var p in data.field) {
/*            console.log('p:' + p);
            console.log('q:' + arr[q]);*/
            if (p == arr[q]) {
                if (!data.field[p]) {
                    data.field[p] = -1
                }
                flag = true;
                break;
            }
        }
        if(!flag){
            data.field[arr[q]]=-1
        }
    }

}

var convertDataStringToBool=function (data,arr) {
    for (var q in arr){
        var flag=false;
        for(var p in data.field) {
            if (p == arr[q]) {
                if (data.field[p]=="off") {
                    data.field[p] = false
                }
                else if (data.field[p]=="on") {
                    data.field[p] = true
                }
                break;
            }
        }
    }
}

var checkDataFiledBool=function (data,arr) {
    for (var q in arr){
        var flag=false;
        for(var p in data.field) {
/*            console.log('p:' + p);
            console.log('q:' + arr[q]);*/
            if (p == arr[q]) {
                if (!data.field[p]) {
                    data.field[p] = "off"
                }
                flag = true;
                break;
            }
        }
        if(!flag){
            data.field[arr[q]]="off"
        }
    }
}

var checkDataFiledBoolArray=function (data,arr) {
    for (var q in arr){
        var flag=false;
        for(var p in data) {
            if (p == arr[q]) {
                if (!data[p]) {
                    data[p] = "off"
                }
                flag = true;
                break;
            }
        }
        if(!flag){
            data[arr[q]]="off"
        }
    }
}

var checkDataFiledDate=function (data,arr) {
    for (var q in arr){
        var flag=false;
        for(var p in data.field) {
/*            console.log('p:' + p);
            console.log('q:' + arr[q]);*/
            if (p == arr[q]) {
                if (!data.field[p]) {
                    data.field[p] = "1900-01-01"
                }
                flag = true;
                break;
            }
        }
        if(!flag){
            data.field[arr[q]]="1900-01-01"
        }
    }
}

var checkDataFiledListNumber=function (data,arr) {
    for (var q in arr){
        if(!data.field[arr[q]]){
            data.field[arr[q]]=[]
        }
    }
}


var setDataFiled=function (qdata,data) {
    console.log("hahaahha1",qdata.result);
    console.log("hahaahha2",data.field);
    for (var a in data.field) {
        console.log('这是属性名' + a+'属性值' + data.field[a]+'寻找',qdata.result[a]); /*属性名*/
        qdata.result[a]=data.field[a]
    }
    console.log("hahaahha3",qdata.result);
    return qdata;
}


var verifyLayerMsg=function (msg){
    layer.msg(msg, { icon: 2 });
    return false;
}

var intToString=function(e){
    return !e?null:e.toString();
}