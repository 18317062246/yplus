
var pageIndex = 1;
var pageSize = 20;
var tempTotalCount = -1;
var radioIndex = 0
var deleteflag=false;
var bigestateID ;
var districtTypeName;
let detailAddressList;
let estateCode;
let estateName;
var pageEstateFrameBuildingInfoList=new pagelist({
    "tdHtmlName": "#tdEstateFrameBuildingInfo",
    "tdTmplName": "#tdEstateFrameBuildingInfoTmpl",
    "url": "/building/info/list",
    "data": {
        "estateID": getQueryString("estateID")
    }
});
$(function () {
    verifypermissions.verifyPagePermission("nav.hdc.estate.frame","无楼盘框架权限");

    layui.use(['laypage', 'layer'], function () {
        var laypage = layui.laypage,
            layer = layui.layer;
        var form = layui.form;

        form.on('checkbox(cbxChooseAllEstateFrameBuilding)', function (data) {
            var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]').not('.cbxChooseAllRoom').not('.cbxChooseRoom').not('.cbxChooseAllCarport').not('.cbxChooseCarport');
            child.each(function (index, item) {
                item.checked = data.elem.checked;
            });
            form.render('checkbox');
        });

        form.on('checkbox(cbxChooseEstateFrameBuilding)', function (data) {
            isChange=false
        });
    });
    var estateID = getQueryString("estateID");


    pageEstateFrameBuildingInfoList.queryWrap2()
    //queryEstateFrameBuildingInfoList(null, null, queryrender);

    queryEstateFrameDetailSync(estateID, function (data) {
        bigestateID=data.result.parentEstateID
        districtTypeName=data.result.districtTypeName;
        detailAddressList=data.result.detailAddressList
        estateCode=data.result.estateCode
        estateName=data.result.estateName
        renderEstateFrameDetail(data);
    });

    //批量锁定栋座
    $("body").on("click", "#batchLockBuilding", function (e) {
        var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseEstateFrameBuilding");
        cbxButtonAjax(e.target, checked, function (item) {
            return parseInt(item.attr("buildingID"));
        }, function (ids, callback) {
            ajaxDataResult($, "/building/batchlock", {"buildingIds": ids,"denyAdd": true,"denyDelete": true}, function (data) {
                pageEstateFrameBuildingInfoList.queryWrap2()
                //queryEstateFrameBuildingInfoList(null, null, queryrender);
                callback();
            })
        })
    })

    //批量解锁栋座
    $("body").on("click", "#batchUnLockBuilding", function (e) {
        var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseEstateFrameBuilding");
        cbxButtonAjax(e.target, checked, function (item) {
            return parseInt(item.attr("buildingID"));
        }, function (ids, callback) {
            ajaxDataResult($, "/building/batchlock", {"buildingIds": ids,"denyAdd": false,"denyDelete": false}, function (data) {
                pageEstateFrameBuildingInfoList.queryWrap2()
                //queryEstateFrameBuildingInfoList(null, null, queryrender);
                callback();
            })
        })
    })


    //批量编辑栋座详情
    $(".batchEditBuilding").click(function (e) {
        var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseEstateFrameBuilding");
        if(checked==null||checked.length<1){
            layer.msg("请选择数据(最少勾选一条数据)！")
            return;
        }

        var index = layer.open({
            title: "批量编辑栋座",
            type: 1,
            skin: 'layui-layer-batchEditBuilding', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['540px', '285px'],
            content: $(".batchEditBuildingHtml").html(),
            shade: [0.8, '#393D49']
        });
        bindDate("#batchEditBuildingCompleteYear",null,"year");
        $("#cancelBatchEditBuildingSave").click(function () {
            layer.close(index);
        })

        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form;
            //批量编辑栋座
            form.on("submit(batchEditBuildingSave)", function (data) {

                console.log(444,data.field)

                cbxButtonAjax(null, checked, function (item) {
                    return parseInt(item.attr("buildingID"));
                }, function (ids, callback) {

                    ajaxDataResult($, "/building/completeyear/update", {
                        "buildingIds": ids,
                        "completeYear":data.field["batchEditBuildingCompleteYear"],
                        "denyAdd":data.field["cbxDenyAdd"]=='on'?true:false,
                        "denyDelete":data.field["cbxDenyDelete"]=='on'?true:false}, function (data) {
                        callback();
                        pageEstateFrameBuildingInfoList.queryWrap2()
                        // queryEstateFrameBuildingInfoList(null, null, queryrender);
                        layer.close(index);
                    })
                })
            })

            form.render('checkbox');
        })

    })


    //房间列表或者车位列表
    $("body").on("click", "#tdRoomNum", function () {
        var buildingIDRoom = $(this).attr("buildingID");
        var buildingNameRoom = $(this).attr("buildingName");
        var pageIndex = 1;
        var pageSize = 5;
        var tempTotalCount = -1;
        let cbxChooseRoomArray=[]


        var queryRoomInfoList = function (data, first, callback) {
            if (first == true) {
                callback(data);
            } else {
                console.log("first " + first);
                var $ = layui.jquery;
                ajaxPagingResult($, "/house/info/list", {
                    "pageIndex": pageIndex,
                    "pageSize": pageSize,
                    "buildingID": buildingIDRoom,
                    "roomNo": $('#tableContentInput').val()
                }, function (data) {
                    callback(data);
                })
            }
        }
        var renderRoom = function (data) {
            var laypage = layui.laypage;
            layui.use(['laypage'], function () {
                laypage.render({
                    elem: 'pageRoom' //注意，这里的 test1 是 ID，不用加 # 号
                    , count: data.totalCount //数据总数，从服务端得到
                    , limit: pageSize
                    , last: '末页'
                    , curr: pageIndex
                    , first: '首页'
                    , prev: '上一页'
                    , next: '下一页'
                    , limits:[5, 10, 20]
                    , layout:['count','limit','prev', 'page', 'next','skip']
                    , jump: function (obj, first) {
                        jumpRoom(obj, first, data);
                    }
                });
            });
        }
        var jumpRoom = function (obj, first, data) {
            pageIndex = obj.curr;
            pageSize = obj.limit
            queryRoomInfoList(data, first, function (data) {
                console.log(111)
                var obj = $(thisObj).parents("tr:eq(0)").next().find("#tdtableListtwoTmpl:eq(0)")
                //console.log($(obj).parent().parent().text())
                $(obj).empty();

                if (data.data.length > 0) {
                    $.each(data.data,function(index,item1){
                        let state=false
                        $.each(cbxChooseRoomArray,function(index,item2){
                            console.log(3331,item1["roomCode"])
                            console.log(3332,item2["roomCode"])
                            if(item1["roomCode"]===parseInt(item2["roomCode"])){
                                item1['checked']='checked'
                                state=true;
                                return false
                            }
                        })
                        if(state===false){
                            item1['checked']=''
                        }
                    });

                    console.log(data.data,222)
                    $("#tdtableListtwoTmplTmpl").tmpl(data.data).appendTo(obj);

                } else {
                    var notHtml = "<tr><td align='center' colspan=" + ($("#tdtableListtwoTmplTmpl").attr("length")) + ">暂无数据</td></tr>";
                    $(notHtml).appendTo(obj);
                }
                console.log(333)
                layui.use('form', function () {
                    var form = layui.form;
                    form.render("checkbox");
                });
                //checkRoom(first, data);
                jumpcheck(first, data,queryRoomInfoList,renderRoom);
            });
        }


        var queryCarportInfoList = function (data, first, callback) {
            if (first == true) {
                callback(data);
            } else {
                console.log("first " + first);
                var $ = layui.jquery;
                ajaxPagingResult($, "/house/info/list", {
                    "pageIndex": pageIndex,
                    "pageSize": pageSize,
                    "buildingID": buildingIDRoom,
                    "roomNo": $('#tableContentInputCarport').val()
                }, function (data) {
                    callback(data);
                })
            }
        }
        var renderCarport = function (data) {
            var laypage = layui.laypage;
            layui.use(['laypage'], function () {
                laypage.render({
                    elem: 'pageCarport' //注意，这里的 test1 是 ID，不用加 # 号
                    , count: data.totalCount //数据总数，从服务端得到
                    , limit: pageSize
                    , last: '末页'
                    , curr: pageIndex
                    , first: '首页'
                    , prev: '上一页'
                    , next: '下一页'
                    , limits:[5, 10, 20]
                    , layout:['count','limit','prev', 'page', 'next','skip']
                    , jump: function (obj, first) {
                        jumpCarport(obj, first, data);
                    }
                });
            });
        }
        var jumpCarport = function (obj, first, data) {
            pageIndex = obj.curr;
            pageSize = obj.limit
            queryCarportInfoList(data, first, function (data) {
                var obj = $(thisObj).parents("tr:eq(0)").next().find("#tdtableListthreeTmpl:eq(0)")
                console.log(444)
                console.log($(thisObj).html())
                console.log($(thisObj).parent().html())
                console.log($(obj).parent().text())
                console.log($(obj).parent().parent().text())
                $(obj).empty();
                if (data.data.length > 0) {
                    $.each(data.data,function(index,item1){
                        let state=false
                        $.each(cbxChooseRoomArray,function(index,item2){
                            console.log(3331,item1["roomCode"])
                            console.log(3332,item2["roomCode"])
                            if(item1["roomCode"]===parseInt(item2["roomCode"])){
                                item1['checked']='checked'
                                state=true;
                                return false
                            }
                        })
                        if(state===false){
                            item1['checked']=''
                        }
                    });
                    console.log(555)
                    $("#tdtableListthreeTmplTmpl").tmpl(data.data).appendTo(obj);

                } else {
                    var notHtml = "<tr><td align='center' colspan=" + ($("#tdtableListthreeTmplTmpl").attr("length")) + ">暂无数据</td></tr>";
                    $(notHtml).appendTo(obj);
                }
                console.log(666)
                layui.use('form', function () {
                    var form = layui.form;
                    form.render("checkbox");
                });
                jumpcheck(first, data,queryCarportInfoList,renderCarport);
                //checkCarport(first, data);
            });
        }


        var propertyUsage = $(this).attr("propertyUsage");
        var buildingTypeName=$(this).attr("buildingTypeName");
        var thisObj = $(this);
        var thisNext = $(thisObj).parents("tr:eq(0)").next();
        if (thisNext.hasClass("trRoom")) {
            $(thisNext).remove();
        }
        else {
            //收起所有展开
            var lis=$("body").find(".tdRoomNum");
            $.each(lis, function (i, e) {
                var tobj=$(e).parents("tr:eq(0)").next();
                if (tobj.hasClass("trRoom")) {
                    $(tobj).remove();
                }
            });

            //展开当前选择
            if (buildingTypeName === '车位') {
                //$(thisObj).parents("tr:eq(0)").after($("#tableListthreeTmpl").html());
                var tr=$(thisObj).parents("tr:eq(0)");
                $(tr).after($("#tableListthreeTmpl").tmpl([{"buildingid":buildingIDRoom,"buildingName":buildingNameRoom,"estateID":estateID}]))
                queryCarportInfoList(null, null, renderCarport);
            } else {
                var tr=$(thisObj).parents("tr:eq(0)");
                $(tr).after($("#tableListtwoTmpl").tmpl([{"buildingid":buildingIDRoom,"buildingName":buildingNameRoom,"estateID":estateID}]))
                queryRoomInfoList(null, null, renderRoom);
            }
        }

        //批量编辑房间
        $(".tableList").off("click", "#batchEditRoom");
        $(".tableList").on("click", "#batchEditRoom", function () {

            var index = layer.open({
                title: "批量编辑房间",
                type: 1,
                skin: 'layui-layer-batchEditRoom', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['730px', '525px'],
                content: $(".batchEditRoomHtml").html()
            });
            var bind=function(){
                ajaxPagingResult($, "/house/info/list", {
                    "buildingID": buildingIDRoom,
                }, function (data) {
                    $('#batchEditRoomTableBody').empty();
                    $("#batchEditRoomTableBodyTmpl").tmpl(data.data).appendTo('#batchEditRoomTableBody');
                })
            }
            bind();
            $(".layui-layer-batchEditRoom #closeBtn").click(function () {
                bind();
            })

            $("#saveBtn").click(function (e) {

                let rows = $("#batchEditRoomTable tr")
                let request = []
                for (let i=1, len = rows.length; i < len; i++) {
                    var roomNo = $($($(rows[i]).children()[2]).children()[0]).val();
                    var houseRightName = $($($(rows[i]).children()[3]).children()[0]).val();
                    var roomCode = $($(rows[i]).children()[0]).attr("roomCode");
                    request.push({
                        "houseID": roomCode,
                        "roomNo": roomNo.trim(),
                        "houseRightName": houseRightName.trim()
                    });

                }
                console.log(request)

                buttonConfirm('修改',  function (callback) {

                    ajaxDataResult($, "/house/roomno/batchupdate", {
                        "buildingID": buildingIDRoom,
                        "roomNoPos": request,
                    }, function (data) {
                        queryRoomInfoList(null, null, renderRoom);
                        callback();
                        layer.close(index);

                    })
                })
            })
        })

        //批量编辑车位
        $(".tableList").off("click", "#batchEditCarport");
        $(".tableList").on("click", "#batchEditCarport", function () {

            var index = layer.open({
                title: "批量编辑房间",
                type: 1,
                skin: 'layui-layer-batchEditRoom', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['730px', '525px'],
                content: $(".batchEditRoomHtml").html()
            });
            var bind=function(){
                ajaxPagingResult($, "/house/info/list", {
                    "buildingID": buildingIDRoom,
                }, function (data) {
                    $('#batchEditRoomTableBody').empty();
                    $("#batchEditRoomTableBodyTmpl").tmpl(data.data).appendTo('#batchEditRoomTableBody');
                })
            }
            bind();
            $(".layui-layer-batchEditRoom #closeBtn").click(function () {
                bind();
            })

            $("#saveBtn").click(function (e) {

                let rows = $("#batchEditRoomTable tr")
                let request = []
                for (let i=1, len = rows.length; i < len; i++) {
                    var roomNo=$($($(rows[i]).children()[2]).children()[0]).val();
                    var houseRightName=$($($(rows[i]).children()[3]).children()[0]).val();
                    var roomCode=$($(rows[i]).children()[0]).attr("roomCode");
                    request.push({"houseID":roomCode,"roomNo":roomNo,"houseRightName":houseRightName});

                }
                console.log(request)

                buttonConfirm('修改',  function (callback) {

                    ajaxDataResult($, "/house/roomno/batchupdate", {
                        "buildingID": buildingIDRoom,
                        "roomNoPos": request,
                    }, function (data) {
                        queryCarportInfoList(null, null, renderCarport);
                        callback();
                        layer.close(index);

                    })
                })
            })
        })


        //合并房间
        $(".tableList").off("click", ".mergeroom");
        $(".tableList").on("click", ".mergeroom", function () {
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseRoom");
            /*                if(checked==null||checked.length!=2){
                                layer.msg("请选择数据(只能选择两条数据)！")
                                return;
                            }*/
            if(cbxChooseRoomArray==null||cbxChooseRoomArray.length!==2){
                layer.msg("请选择数据(只能选择2条数据，现在是"+cbxChooseRoomArray.length+"条)！")
                return;
            }
            var index = layer.open({
                title: "合并房间信息",
                type: 1,
                skin: 'layui-layer-mergeRoomHtml', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['600px', '300px'],
                content: $(".mergeRoomHtml").html(),
                shade: [0.8, '#393D49'],
            });

            var ids = [];
            var roomNos = [];
            /*                $.each(checked, function (i, e) {
                                var item = $(e);
                                ids.push(parseInt(item.attr("roomCode")));
                                roomNos.push(item.attr("roomNo"));
                            });*/
            $.each(cbxChooseRoomArray, function (i, e) {
                ids.push(e["roomCode"]);
                roomNos.push(e["roomNo"]);
            });

            ajaxDataResult($, "/house/getAPlusHouseMapping", {
                "houseId": ids
            }, function (data) {
                $('#mergeRoomInput1').val(roomNos[0]+"["+data.result[0].houseCode+"]")
                $('#mergeRoomInput2').val(roomNos[1]+"["+data.result[1].houseCode+"]")
                console.log(data);

                /*                    var selectPropertyChiefNameObj=$('#selectPropertyChiefName');
                                    $(selectPropertyChiefNameObj).html("<option value=''>归属人</opton>");
                                    $(data.result).each(function (i, e) {
                                        console.log(1111,e)
                                        $(selectPropertyChiefNameObj).append("<option value='" + e.PropertyChiefKeyId+"/"+e.PropertyChiefDeptKeyId + "'>" + e.PropertyChiefName + "</option>");
                                    });*/


                $(".arrow").click(function (e) {
                    var temp = $('#mergeRoomInput2').val();
                    $('#mergeRoomInput2').val($('#mergeRoomInput1').val())
                    $('#mergeRoomInput1').val(temp)

                    var idstemp=ids[0];
                    ids[0]=ids[1]
                    ids[1]=idstemp
                    console.log(ids)
                })
                layui.use('form', function () {
                    var form = layui.form;
                    var $ = layui.jquery;
                    form.render("select");
                    form.render("checkbox");
                    //form.on("submit(saveBtn)", function (e) {
                    $("#saveBtn").click(function (e) {
                        buttonConfirmAjax(e, function (callback) {

                            ajaxDataResult($, "/house/merge", {
                                "isMergeContact": $('#isMergeContact')[0].checked,
                                "isMergeDeal": $('#isMergeDeal')[0].checked,
                                "isMergeEntrust": $('#isMergeEntrust')[0].checked,
                                "isMergeFollow": $('#isMergeFollow')[0].checked,
                                "isMergeKey": $('#isMergeKey')[0].checked,
                                "isMergeSurvey": $('#isMergeSurvey')[0].checked,
                                "originBuildingId": buildingIDRoom,
                                "originHouseId": ids[0],// $('#mergeRoomInput1').val().split('[')[0],
                                /*                                    "propertyChiefDeptKeyId": $('#selectPropertyChiefName').val().split('/')[1],
                                                                    "propertyChiefKeyId": $('#selectPropertyChiefName').val().split('/')[0],*/
                                "targetHouseId": ids[1]//  $('#mergeRoomInput2').val().split('[')[0],
                            }, function (data) {
                                callback();
                                cbxChooseRoomArray=[];
                                queryRoomInfoList(null, null, renderRoom);
                                layer.close(index);
                            })
                        })
                    })
                })

            })



            $("#closeBtn").click(function () {
                layer.close(index);
            })
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
                form.render("checkbox");
            });

        })

        //合并车位
        $(".tableList").off("click", ".mergecarport");
        $(".tableList").on("click", ".mergecarport", function () {
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseCarport");
            /*                if(checked==null||checked.length!=2){
                                layer.msg("请选择数据(只能选择两条数据)！")
                                return;
                            }*/
            if(cbxChooseRoomArray==null||cbxChooseRoomArray.length!==2){
                layer.msg("请选择数据(只能选择2条数据，现在是"+cbxChooseRoomArray.length+"条)！")
                return;
            }
            var index = layer.open({
                title: "合并房间信息",
                type: 1,
                skin: 'layui-layer-mergeRoomHtml', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['600px', '300px'],
                content: $(".mergeRoomHtml").html(),
                shade: [0.8, '#393D49'],
            });

            var ids = [];
            var roomNos=[];
            /*                $.each(checked, function (i, e) {
                                var item = $(e);
                                ids.push(parseInt(item.attr("roomCode")));
                                roomNos.push(item.attr("roomNo"));
                            });*/

            $.each(cbxChooseRoomArray, function (i, e) {
                ids.push(e["roomCode"]);
                roomNos.push(e["roomNo"]);
            });

            ajaxDataResult($, "/house/getAPlusHouseMapping", {
                "houseId": ids
            }, function (data) {
                $('#mergeRoomInput1').val(roomNos[0]+"["+data.result[0].houseCode+"]")
                $('#mergeRoomInput2').val(roomNos[1]+"["+data.result[1].houseCode+"]")
                console.log(data);

                /*                    var selectPropertyChiefNameObj=$('#selectPropertyChiefName');
                                    $(selectPropertyChiefNameObj).html("<option value=''>归属人</opton>");
                                    $(data.result).each(function (i, e) {
                                        console.log(1111,e)
                                        $(selectPropertyChiefNameObj).append("<option value='" + e.PropertyChiefKeyId+"/"+e.PropertyChiefDeptKeyId + "'>" + e.PropertyChiefName + "</option>");
                                    });*/

                $(".arrow").click(function (e) {
                    var temp = $('#mergeRoomInput2').val();
                    $('#mergeRoomInput2').val($('#mergeRoomInput1').val())
                    $('#mergeRoomInput1').val(temp)

                    var idstemp=ids[0];
                    ids[0]=ids[1]
                    ids[1]=idstemp
                    console.log(ids)
                })

                layui.use('form', function () {
                    var form = layui.form;
                    form.render("select");
                    form.render("checkbox");
                    //form.on("submit(saveBtn)", function (e) {
                    $("#saveBtn").click(function (e) {
                        buttonConfirmAjax(e, function (callback) {

                            ajaxDataResult($, "/house/merge", {
                                "isMergeContact": $('#isMergeContact')[0].checked,
                                "isMergeDeal": $('#isMergeDeal')[0].checked,
                                "isMergeEntrust": $('#isMergeEntrust')[0].checked,
                                "isMergeFollow": $('#isMergeFollow')[0].checked,
                                "isMergeKey": $('#isMergeKey')[0].checked,
                                "isMergeSurvey": $('#isMergeSurvey')[0].checked,
                                "originBuildingId": buildingIDRoom,
                                "originHouseId":ids[0],// $('#mergeRoomInput1').val().split('[')[0],
                                /*                                    "propertyChiefDeptKeyId": $('#selectPropertyChiefName').val().split('/')[1],
                                                                    "propertyChiefKeyId": $('#selectPropertyChiefName').val().split('/')[0],*/
                                "targetHouseId":ids[1]//  $('#mergeRoomInput2').val().split('[')[0],
                            }, function (data) {
                                callback();
                                cbxChooseRoomArray=[];
                                queryCarportInfoList(null, null, renderRoom);
                                layer.close(index);
                            })
                        })
                    })
                });


            })

            $("#closeBtn").click(function () {
                layer.close(index);
            })
            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
                form.render("checkbox");
            });

        })

        //转移房间
        $(".tableList").off("click", ".transferroom");
        $(".tableList").on("click", ".transferroom", function (){
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseRoom");
            if(checked==null||checked.length<1){
                layer.msg("请选择数据(最少勾选一条数据)！")
                return;
            }
            var index = layer.open({
                title: "转移房间至",
                type: 1,
                skin: 'layui-layer-transferRoomHtml', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['600px', '285px'],
                content: $(".transferRoomHtml").html(),
                shade: [0.8, '#393D49'],
            });

            $("#closeBtn").click(function () {
                layer.close(index);
            })
            //bindEstate($(".estateSumo"));

            bindEstate2($("#estateSumo2"),false,null,null,$('#cityName').val());
            //initBuildingSumo($(".buildingSumo"))
            bindBuildingSumo2($('#buildingSumo2'),0, 0);

            $("#estateSumo2").on("change", function(e) {
                var values = $('.estateSumo2').val();
                if (!values) {
                    bindBuildingSumo2($('#buildingSumo2'), parseInt(values), 0);

                } else {
                    bindBuildingSumo2($('#buildingSumo2'), parseInt(values));

                }
            });
            /*                $('.estateSumo').on( 'sumo:closed' , function(sumo) {
                                var values = $('.estateSumo').val();
                                if(values==null){
                                    clearBuildingSumo($(".buildingSumo"));
                                }
                                else{
                                    bindBuildingSumo($("select.buildingSumo"),parseInt(values));
                                }
                            });*/

            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
            $("#saveBtn").click(function (e) {
                if(!checkMultipleSelectRequired('.buildingSumo2')){
                    return false;
                }
                cbxButtonAjax(e.target, checked, function (item) {
                    return parseInt(item.attr("roomCode"));
                }, function (ids, callback) {
                    var values = $('.buildingSumo2').val();
                    ajaxDataResult($, "/house/transfer", {
                        "houseIds": ids,
                        "originBuildingId": parseInt(buildingIDRoom),
                        "targetBuildingId": parseInt(values)
                    }, function (data) {
                        callback();
                        queryRoomInfoList(null, null, renderRoom);
                        layer.close(index);
                    })
                })
            })
        })

        //转移车位
        $(".tableList").off("click", ".transfercarport");
        $(".tableList").on("click", ".transfercarport", function (){
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseCarport");
            if(checked==null||checked.length<1){
                layer.msg("请选择数据(最少勾选一条数据)！")
                return;
            }
            var index = layer.open({
                title: "转移车位至",
                type: 1,
                skin: 'layui-layer-transferRoomHtml', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['600px', '285px'],
                content: $(".transferRoomHtml").html(),
                shade: [0.8, '#393D49'],
            });

            $("#closeBtn").click(function () {
                layer.close(index);
            })
            //bindEstate($(".estateSumo"));
            bindEstate2($("#estateSumo2"),false,null,null,$('#cityName').val());
            //initBuildingSumo($(".buildingSumo"))
            bindBuildingSumo2($('#buildingSumo2'),0, 0);

            $("#estateSumo2").on("change", function(e) {
                var values = $('.estateSumo2').val();
                if (!values) {
                    bindBuildingSumo2($('#buildingSumo2'), parseInt(values), 0);

                } else {
                    bindBuildingSumo2($('#buildingSumo2'), parseInt(values));

                }
            });
            /*                $('.estateSumo').on( 'sumo:closed' , function(sumo) {
                                var values = $('.estateSumo').val();
                                if(values==null){
                                    clearBuildingSumo($(".buildingSumo"));
                                }
                                else{
                                    bindBuildingSumo($("select.buildingSumo"),parseInt(values));
                                }
                            });*/

            layui.use('form', function () {
                var form = layui.form;
                form.render("select");
            });
            $("#saveBtn").click(function (e) {
                if(!checkMultipleSelectRequired('.buildingSumo2')){
                    return false;
                }
                cbxButtonAjax(e.target, checked, function (item) {
                    return parseInt(item.attr("roomCode"));
                }, function (ids, callback) {
                    var values = $('.buildingSumo2').val();
                    ajaxDataResult($, "/house/transfer", {
                        "houseIds": ids,
                        "originBuildingId": parseInt(buildingIDRoom),
                        "targetBuildingId": parseInt(values)
                    }, function (data) {
                        callback();
                        queryCarportInfoList(null, null, renderCarport);
                        layer.close(index);
                    })
                })




            })
        })

        //搜索房间
        $(".tableList").off("click", "#searchRoom");
        $(".tableList").on("click", "#searchRoom", function () {
            cbxChooseRoomArray=[]
            buildingIDRoom = $(this).attr("buildingID");
            pageIndex=1;
            queryRoomInfoList(null, null, renderRoom);
        })

        //搜索车位
        $(".tableList").off("click", "#searchCarport");
        $(".tableList").on("click", "#searchCarport", function () {
            cbxChooseRoomArray=[]
            buildingIDRoom = $(this).attr("buildingID");
            pageIndex=1;
            queryCarportInfoList(null, null, renderCarport);
        })

        //导出房间
        $(".tableList").off("click", "#exportRoom");
        $(".tableList").on("click", "#exportRoom", function (e) {
            buildingIDRoom = $(this).attr("buildingID");
            buildingNameRoom=$(this).attr("buildingName");
            buttonConfirm('导出', function (callback) {
                var tempPageIndex=pageIndex;
                var temPageSize=pageSize;
                pageIndex=0;
                pageSize=0;
                queryRoomInfoList(null,null,function (data) {
                    $(data.data).each(function (i,t) {
                        t['roomNoNew']=''
                        t['houseRightNameNew']=''
                        t['floorNew']=''
                        t['estateCode']=estateCode
                        t['estateName']=estateName
                        t['buildingName']=buildingNameRoom
                    })
                    console.log(data.data)

                    pageIndex=tempPageIndex;
                    pageSize=temPageSize;
                    data.data.unshift({
                        estateCode: '楼盘编号',
                        estateName: '楼盘名',
                        houseCode: '房源编号',
                        buildingName: '栋座单元',
                        aplusID: '房源KeyId',
                        roomCode:'房间ID',


                        roomNo: '房间号',
                        houseRightName:'房号产证名',
                        floor: '楼层',
                        roomNoNew: '修改后房间号',
                        houseRightNameNew: '修改后房号产证名',
                        floorNew: '修改后楼层',
                    });
                    // 2. 如果需要调整顺序，请执行梳理函数
                    var data = LAY_EXCEL.filterExportData(data.data, [
                        'estateCode',
                        'estateName',
                        'houseCode',
                        'buildingName',
                        'aplusID',
                        'roomCode',

                        'roomNo',
                        'houseRightName',
                        'floor',
                        'roomNoNew',
                        'houseRightNameNew',
                        'floorNew'
                    ]);

                    LAY_EXCEL.exportExcel( {
                        sheet1: data
                    }, '房间导出.xlsx', 'xlsx')

                    callback();
                })
            })
        })

        //导出车位
        $(".tableList").off("click", "#exportCarport");
        $(".tableList").on("click", "#exportCarport", function (e) {
            buildingIDRoom = $(this).attr("buildingID");
            buildingNameRoom=$(this).attr("buildingName");
            buttonConfirm('导出', function (callback) {
                var tempPageIndex=pageIndex;
                var temPageSize=pageSize;
                pageIndex=0;
                pageSize=0;
                queryCarportInfoList(null,null,function (data) {
                    $(data.data).each(function (i,t) {
                        t['roomNoNew']=''
                        t['houseRightNameNew']=''
                        t['floorNew']=''
                        t['estateCode']=estateCode
                        t['estateName']=estateName
                        t['buildingName']=buildingNameRoom
                    })
                    console.log(data.data)

                    pageIndex=tempPageIndex;
                    pageSize=temPageSize;
                    data.data.unshift({
                        estateCode: '楼盘编号',
                        estateName: '楼盘名',
                        houseCode: '房源编号',
                        buildingName: '栋座单元',
                        aplusID: '房源KeyId',
                        roomCode:'房间ID',


                        roomNo: '房间号',
                        houseRightName:'房号产证名',
                        floor: '楼层',
                        roomNoNew: '修改后房间号',
                        houseRightNameNew: '修改后房号产证名',
                        floorNew: '修改后楼层',
                    });
                    // 2. 如果需要调整顺序，请执行梳理函数
                    var data = LAY_EXCEL.filterExportData(data.data, [
                        'estateCode',
                        'estateName',
                        'houseCode',
                        'buildingName',
                        'aplusID',
                        'roomCode',

                        'roomNo',
                        'houseRightName',
                        'floor',
                        'roomNoNew',
                        'houseRightNameNew',
                        'floorNew'
                    ]);

                    LAY_EXCEL.exportExcel( {
                        sheet1: data
                    }, '房间导出.xlsx', 'xlsx')

                    callback();
                })
            })
        })

        //导入房间
        layui.use('upload', function(){
            var upload = layui.upload;
            //执行实例
            var uploadInst = upload.render({
                elem: '#importRoom' //绑定元素
                , url: '' //上传接口
                , auto: false
                , accept: 'file'
                , choose: function (obj) {// 选择文件回调
                    importExcel(obj, {
                        "houseID": 'F',
                        'roomNo': 'J',
                        'houseRightName': 'K',
                        'floor': 'L'
                    },function (request) {
                        request.splice(0,1);
                        console.log(request)

                        ajaxDataResult($, "/house/roomno/batchupdate", {
                            "buildingID": buildingIDRoom,
                            "roomNoPos": request,
                        }, function (data) {
                            queryRoomInfoList(null, null, renderRoom);
                            console.log('bbb',data)
                            layer.msg('成功', { icon: 1 });
                        })


                    });
                }
            });

        });

        //导入车位
        layui.use('upload', function(){
            var upload = layui.upload;
            //执行实例
            var uploadInst = upload.render({
                elem: '#importCarport' //绑定元素
                , url: '' //上传接口
                , auto: false
                , accept: 'file'
                , choose: function (obj) {// 选择文件回调
                    importExcel(obj, {
                        "houseID": 'F',
                        'roomNo': 'J',
                        'houseRightName': 'K',
                        'floor': 'L'
                    },function (request) {
                        request.splice(0,1);
                        console.log(request)

                        ajaxDataResult($, "/house/roomno/batchupdate", {
                            "buildingID": buildingIDRoom,
                            "roomNoPos": request,
                        }, function (data) {
                            queryCarportInfoList(null, null, renderCarport);
                            console.log('bbb',data)
                            layer.msg('成功', { icon: 1 });
                        })


                    });
                }
            });

        });

        //删除房间
        $(".tableList").off("click", "#roomDelete");
        $(".tableList").on("click", "#roomDelete", function (e) {
            var roomCode = $(this).attr("roomCode");
            var ids = [];
            ids.push(parseInt(roomCode) )

            buttonAjax(e.target, function (callback) {
                ajaxDataResult($, "/house/delete", {"ids": ids}, function (data) {
                    callback();
                    deleteflag=true;
                    queryRoomInfoList(null, null, renderRoom);
                })

            })
        })

        //删除车位
        $(".tableList").off("click", "#carportDelete");
        $(".tableList").on("click", "#carportDelete", function (e) {
            var roomCode = $(this).attr("roomCode");
            var ids = [];
            ids.push(roomCode)

            buttonAjax(e.target, function (callback) {
                ajaxDataResult($, "/house/delete", {"ids": ids}, function (data) {
                    callback();
                    deleteflag=true;
                    queryCarportInfoList(null, null, renderCarport);
                })

            })
        })

        //锁定房间
        $(".tableList").off("click", "#lockRoom");
        $(".tableList").on("click", "#lockRoom", function (e) {
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseRoom");
            cbxButtonAjax(e.target, checked, function (item) {
                return parseInt(item.attr("roomCode"));
            }, function (ids, callback) {
                ajaxDataResult($, "/house/batchSetLockHouse", {"houseIds": ids,"isLock": true}, function (data) {
                    callback();
                    queryRoomInfoList(null, null, renderRoom);
                })
            })
        })

        //锁定车位
        $(".tableList").off("click", "#lockCarport");
        $(".tableList").on("click", "#lockCarport", function (e) {
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseCarport");
            cbxButtonAjax(e.target, checked, function (item) {
                return parseInt(item.attr("roomCode"));
            }, function (ids, callback) {
                ajaxDataResult($, "/house/batchSetLockHouse", {"houseIds": ids,"isLock": true}, function (data) {
                    callback();
                    queryCarportInfoList(null, null, renderCarport);
                })
            })
        })

        //批量删除房间
        $(".tableList").off("click", "#deleteRoom");
        $(".tableList").on("click", "#deleteRoom", function (e) {
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseRoom");
            cbxButtonAjax(e.target, checked, function (item) {
                return parseInt(item.attr("roomCode"));
            }, function (ids, callback) {
                ajaxDataResult($, "/house/delete", {"ids": ids}, function (data) {
                    callback();
                    queryRoomInfoList(null, null, renderRoom);
                })
            })
        })

        //批量删除车位
        $(".tableList").off("click", "#deleteCarport");
        $(".tableList").on("click", "#deleteCarport", function (e) {
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseCarport");
            cbxButtonAjax(e.target, checked, function (item) {
                return parseInt(item.attr("roomCode"));
            }, function (ids, callback) {
                ajaxDataResult($, "/house/delete", {"ids": ids}, function (data) {
                    callback();
                    queryCarportInfoList(null, null, renderCarport);
                })
            })
        })

        //解锁房间
        $(".tableList").off("click", "#unlockRoom");
        $(".tableList").on("click", "#unlockRoom", function (e) {
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseRoom");
            cbxButtonAjax(e.target, checked, function (item) {
                return parseInt(item.attr("roomCode"));
            }, function (ids, callback) {
                ajaxDataResult($, "/house/batchSetLockHouse", {"houseIds": ids,"isLock": false}, function (data) {
                    callback();
                    queryRoomInfoList(null, null, renderRoom);
                })
            })
        })

        //解锁车位
        $(".tableList").off("click", "#unlockCarport");
        $(".tableList").on("click", "#unlockCarport", function (e) {
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseCarport");
            cbxButtonAjax(e.target, checked, function (item) {
                return parseInt(item.attr("roomCode"));
            }, function (ids, callback) {
                ajaxDataResult($, "/house/batchSetLockHouse", {"houseIds": ids,"isLock": false}, function (data) {
                    callback();
                    queryCarportInfoList(null, null, renderCarport);
                })
            })
        })





        //新增房间
        $(".tableList").off("click", ".addRoom");
        $(".tableList").on("click", ".addRoom", function () {
            var obj = $(this).parents("tr:eq(0)").prev();
            var buildingID = $(obj).attr("buildingid");
            var index = layer.open({
                title: "新增房间",
                type: 1,
                skin: 'layui-layer-xzfj', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['630px', '425px'],
                content: $(".addRoomHtml").html()
            });
            if(districtTypeName==='一手盘'){
                $("#isNewHouse").prop("checked",true);
            }

            queryEstateFrameBuildingDetail(buildingID, function (data) {
                $('#noPublicRent').prop("checked", data.result.noPublicRent);
                $('#noPublicSale').prop("checked", data.result.noPublicSale);
                layui.use('form', function () {
                    var form = layui.form;
                    form.render("checkbox");
                });
            });

            bindSelectDirection("direction");
            bindSelectDirection("directionBatch");

            //取消添加地理片区
            $("#roomCancel").click(function () {
                layer.close(index);
            })

            $('.roomplus').hide();
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form;

                form.verify({
                    NumberAndCapitalCharacter: [/^[A-Z0-9]+$/, "只能填写大写英文和数字"],
                });

                form.on('checkbox(isDuplexHouse)', function (data) {
                    if(data.elem.checked===true){
                        $('.roomplus').show();
                    }
                    else{
                        $('.roomplus').hide();
                        $('.houseRightNameTmplContent').remove();
                    }
                });

                form.on("radio(roomSingle)", function (data) {
                    var val = data.value;
                    if(val==="roomBatch"){
                        layverify.displaynone('.divSingle');
                        layverify.displayclear(".divBatch")
                        layverify.addVerifyNumber('.inputBatchNumberVerify');
                        layverify.addVerifyRequired('.inputBatchRequiredVerify');
                        layverify.addNumberAndCapitalCharacterVerifyRequired('.inputBatchRequiredVerify2');

                    }
                    if(val==="roomSingle"){
                        layverify.displayclear('.divSingle');
                        layverify.displaynone('.divBatch');
                        layverify.addVerifyNumber('.inputSingleNumberVerify');
                        layverify.addVerifyRequired('.inputSingleRequiredVerify');
                    }
                });

                form.on("submit(roomSave)", function (data) {
                    data.field["buildingID"] = buildingID;


                    var houseRightName=""
                    $(".houseRightName").each(function (index,item) {
                        if($(item).val()!==""){
                            houseRightName+=$(item).val()+','
                        }
                    })
                    if(houseRightName!==""){
                        houseRightName=houseRightName.substring(0,houseRightName.length-1)
                    }
                    console.log(houseRightName,111)
                    data.field["houseRightName"]=houseRightName;

                    if(data.field["excludeRoomNumber"]==='on'){
                        data.field["excludeRoomNumber"]=4
                    }
                    if(data.field["excludeFloorNumber"]==='on'){
                        data.field["excludeFloorNumber"]=4
                    }

                    checkDataFiledBool(data,['isLock','isNewHouse','noPublicRent','noPublicSale','isSpecialRoomNo','isDuplexHouse'])

                    console.log(data.field);
                    buttonConfirmAjax($("#roomSave"), function (callback) {
                        ajaxDataResult($, "/house/detail/edit", data.field, function (data) {
                            callback(data);
                            queryRoomInfoList(null, null, renderRoom);
                            layer.close(index);
                        })
                    })

                    return false;
                })

                form.render('select'); //刷新select选择框渲染
                form.render('checkbox');
                form.render('radio');
            })

        })




        //编辑房间
        $(".tableList").off("click", "#editRoom");
        $(".tableList").on("click", "#editRoom", function () {
            var queryRoomDetail = function (roomCode, callback) {
                ajaxDataResult($, "/house/detail", {"houseId": roomCode}, function (data) {
                    callback(data);
                })
            }
            var renderRoomDetail = function (data) {
                $("#roomNo").val(data.result.roomNo);
                $("#floor").val(data.result.floor);
                $("#buildingArea").val(data.result.buildingArea);
                $("#actualArea").val(data.result.actualArea);
                //$("#houseRightName").val(data.result.houseRightName);

                var houseRightNameList=data.result.houseRightName==null?[]: data.result.houseRightName.split(',');
                $(houseRightNameList).each(function (index,item) {
                    if (index > 0) {
                        plusHouseRightName();
                    }
                })

                $(".houseRightName").each(function (index,item) {
                    $(item).val(houseRightNameList[index])
                })


                $("#roomNumber").val(data.result.roomNumber);

                if(data.result.isNotUpdateRoomNo===true){
                    $("#roomNo").attr("readonly","true")
                }
                $("#hallNumber").val(data.result.hallNumber);
                $("#toiletNumber").val(data.result.toiletNumber);
                $("#balconyNumber").val(data.result.balconyNumber);
                $("#kitchenNumber").val(data.result.kitchenNumber);

                $('#isLock').prop("checked", data.result.isLock);
                $('#isNewHouse').prop("checked", data.result.isNewHouse);
                $('#isSpecialRoomNo').prop("checked", data.result.isSpecialRoomNo);
                $('#isDuplexHouse').prop("checked", data.result.isDuplexHouse);
                $('#noPublicRent').prop("checked", data.result.noPublicRent);
                $('#noPublicSale').prop("checked", data.result.noPublicSale);
                if('checked'===data.result.isDuplexHouse){
                    $('.roomplus').show();
                }
                bindSelectDirection("direction",data.result.direction);
                layui.use('form', function () {
                    var form = layui.form;
                    form.render("checkbox");
                });
            }

            var index = layer.open({
                title: "修改房间",
                type: 1,
                skin: 'layui-layer-xgfj', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['630px', '435px'],
                content: $(".addRoomHtml").html(),
                /*                    success: function(layero, index) {
                                        //找到当前弹出层的iframe元素
                                        console.log(layui.$(layero))
                                    }*/
            });



            //取消添加地理片区
            $("#roomCancel").click(function () {
                layer.close(index);
            })



            var roomCode = $(this).attr("roomCode");
            queryRoomDetail(roomCode, function (data) {
                renderRoomDetail(data);
            });

            $('.roomplus').hide();
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form;

                form.on('checkbox(isDuplexHouse)', function (data) {
                    if(data.elem.checked===true){
                        $('.roomplus').show();
                    }
                    else{
                        $('.roomplus').hide();
                        $('.houseRightNameTmplContent').remove();
                    }
                });

                $('.layui-layer-xgfj .addRoomDiv').css("visibility","hidden");
                form.on("submit(roomSave)", function (data) {
                    data.field["houseId"] = roomCode;

                    var houseRightName=""
                    $(".houseRightName").each(function (index,item) {
                        if($(item).val()!==""){
                            houseRightName+=$(item).val()+','
                        }

                    })
                    if(houseRightName!==""){
                        houseRightName=houseRightName.substring(0,houseRightName.length-1)
                    }
                    console.log(houseRightName,111)
                    data.field["houseRightName"]=houseRightName;

                    checkDataFiledBool(data,['isLock','isNewHouse','noPublicRent','noPublicSale','isSpecialRoomNo','isDuplexHouse'])

                    console.log(data.field)
                    buttonConfirmAjax($("#roomSave"), function (callback) {
                        queryRoomDetail(roomCode, function (qdata) {
                            qdata=setDataFiled(qdata,data);
                            console.log(135,qdata)
                            ajaxDataResult($, "/house/detail/edit", qdata.result, function (data) {
                                callback(data);
                                queryRoomInfoList(null, null, renderRoom);
                                layer.close(index);
                            },false)
                        });
                    })
                    return false;
                })

                form.render('select'); //刷新select选择框渲染
                form.render('checkbox');
                form.render('radio');
            })
        })


        //新增车位
        $(".tableList").off("click", ".addCarport");
        $(".tableList").on("click", ".addCarport", function () {
            var obj = $(this).parents("tr:eq(0)").prev();
            var buildingID = $(obj).attr("buildingid");
            var index = layer.open({
                title: "新增车位",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['600px', '240px'],
                content: $(".addCarportHtml").html()
            });

            //取消添加地理片区
            $("#carportCancel").click(function () {
                layer.close(index);
            })


            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form;

                form.on("radio(radioCarport)", function (data) {
                    var val = data.value;
                    if(val=="roomBatch"){
                        layverify.displaynone('.divSingle');
                        layverify.displayblock(".divBatch")
                        layverify.addVerifyNumber('.inputBatchNumberVerify');
                        layverify.addVerifyRequired('.inputBatchRequiredVerify');
                    }
                    if(val=="roomSingle"){
                        layverify.displayblock('.divSingle');
                        layverify.displaynone('.divBatch');
                        layverify.addVerifyNumber('.inputSingleNumberVerify');
                        layverify.addVerifyRequired('.inputSingleRequiredVerify');
                    }
                });

                form.on("submit(carportSave)", function (data) {
                    data.field["buildingID"] = buildingID;
                    data.field["roomSingle"] =  data.field["radioCarport"];
                    buttonConfirmAjax($("#carportSave"), function (callback) {
                        ajaxDataResult($, "/house/detail/edit", data.field, function (data) {
                            callback(data);
                            queryCarportInfoList(null, null, renderCarport);
                            layer.close(index);
                        })
                    })

                    return false;
                })

                form.render('select'); //刷新select选择框渲染
                form.render('checkbox');
                form.render('radio');
            })

        })

        //编辑车位
        $(".tableList").off("click", "#editCarport");
        $(".tableList").on("click", "#editCarport", function () {
            var queryCarportDetail = function (roomCode, callback) {
                ajaxDataResult($, "/house/detail", {"houseId": roomCode}, function (data) {
                    callback(data);
                })
            }
            var renderCarportDetail = function (data) {
                $("#roomNo").val(data.result.roomNo);
                $("#floor").val(data.result.floor);
                $("#houseRightName").val(data.result.houseRightName);


                layui.use('form', function () {
                    var form = layui.form;
                    form.render("checkbox");
                });
            }

            var index = layer.open({
                title: "修改车位",
                type: 1,
                skin: 'layui-layer-xgcw', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['600px', '240px'],
                content: $(".addCarportHtml").html()
            });

            $(".addRoomDiv").css("visibility","hidden")

            //取消添加地理片区
            $("#carportCancel").click(function () {
                layer.close(index);
            })


            var roomCode = $(this).attr("roomCode");
            queryCarportDetail(roomCode, function (data) {
                renderCarportDetail(data);
            });

            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form;
                $('.layui-layer-xgcw .addCarportContentTop').css("visibility","hidden");
                form.on("submit(carportSave)", function (data) {
                    data.field["houseId"] = roomCode;
                    data.field["roomSingle"] =  data.field["radioCarport"];
                    buttonConfirmAjax($("#carportSave"), function (callback) {
                        queryCarportDetail(roomCode, function (qdata) {
                            qdata=setDataFiled(qdata,data);
                            console.log(135,qdata)
                            ajaxDataResult($, "/house/detail/edit", data.field, function (data) {
                                callback(data);
                                queryCarportInfoList(null, null, renderCarport);
                                layer.close(index);
                            },false)
                        });
                    })



                    return false;
                })

                form.render('select'); //刷新select选择框渲染
                form.render('checkbox');
                form.render('radio');
            })
        })


        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form;

            //勾选所有房间
            form.on('checkbox(cbxChooseAllRoom)', function (data) {
                var child = $(data.elem).parent().parent().parent().parent().parent().find('tbody input[type="checkbox"]');
                child.each(function (index, item) {
                    item.checked = data.elem.checked;
                    cbxChooseRoomArrayFunction(item)
                });
                form.render('checkbox');
            });

            //勾选单个房间
            form.on('checkbox(cbxChooseRoom)', function (data) {
                cbxChooseRoomArrayFunction(data.elem)
                form.render('checkbox');
            });

            var cbxChooseRoomArrayFunction=function(e){
                let roomCode=$(e).attr("roomCode");
                let roomNo=$(e).attr("roomNo");
                if(e.checked===true){
                    var state=true
                    $.each(cbxChooseRoomArray,function(index,item){
                        if(item['roomCode']===roomCode){
                            state=false;
                            return false;
                        }
                    })
                    if(state){
                        cbxChooseRoomArray.push({'roomCode':roomCode,'roomNo':roomNo} )
                    }

                }
                else{
                    console.log('bbb',cbxChooseRoomArray)
                    console.log('ccc',cbxChooseRoomArray.length)
                    $.each(cbxChooseRoomArray,function(index,item){
                        console.log('aaa',item)
                        if(item['roomCode']===roomCode){
                            console.log('ddd',item['roomCode'])
                            cbxChooseRoomArray.splice(index,1);
                            return false;
                        }
                    })
                }
                console.log(cbxChooseRoomArray,e.checked)
            }

            //勾选所有车位
            form.on('checkbox(cbxChooseAllCarport)', function (data) {
                var child = $(data.elem).parent().parent().parent().parent().parent().find('tbody input[type="checkbox"]');
                child.each(function (index, item) {
                    item.checked = data.elem.checked;
                    cbxChooseRoomArrayFunction(item)
                });
                form.render('checkbox');
            });

            //勾选单个车位
            form.on('checkbox(cbxChooseCarport)', function (data) {
                cbxChooseRoomArrayFunction(data.elem)
                form.render('checkbox');
            });

            form.render('select'); //刷新select选择框渲染
            form.render('checkbox');
            form.render('radio');
        })

    })



    //批量删除栋座
    $(".deleteBuilding").click(function (e) {
        var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseEstateFrameBuilding");
        console.log(checked)
        cbxButtonAjax(e.target, checked, function (item) {
            return parseInt(item.attr("buildingID"));
        }, function (ids, callback) {
            ajaxDataResult($, "/building/delete", {"ids": ids}, function (data) {
                callback();
                pageEstateFrameBuildingInfoList.queryWrap(true)
                //queryEstateFrameBuildingInfoList(null, null, queryrender);
                console.log(11111)
            })
        })
    })

    //新增栋座详情
    $(".addBuilding").click(function (e) {

        var index = layer.open({
            title: "新增栋座",
            type: 1,
            skin: 'layui-layer-addBuildingHtml', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['786px', '663px'],
            content: $(".addBuildingHtmlTmpl").html(),
            shade: [0.8, '#393D49']
        });
        //第一次自动加号一次
        addBuildingHtmlPic();

        $(".cancelAdd").click(function () {
            layer.close(index);
        })

        //加号
        $(".popHeader").off("click", "#addBuildingHtmlPic");
        $(".popHeader").on("click", "#addBuildingHtmlPic", function () {
            addBuildingHtmlPic();
        })

        //减号
        $(".addBuildingHtmlContent").off("click", ".jianhao");
        $(".addBuildingHtmlContent").on("click", ".jianhao", function () {
            $(this).parent().parent().remove();
        })

        //批量新增栋座详情
        $("body").off("click", ".addSomeBuild");
        $("body").on("click", ".addSomeBuild", function () {
            var indexBatchAddBuildingHtml = layer.open({
                title: "批量新增栋座",
                type: 1,
                skin: 'layui-layer-batchAddBuildingHtmlContent', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['748px', '463px'],
                content: $(".batchAddBuildingHtmlContentTmpl").html(),
                shade: [0.8, '#393D49']
            });

            $("#cancelBatchAddBuildingHtml").click(function () {
                layer.close(indexBatchAddBuildingHtml);
            })


            var batchAddBuildingBuildingTypeHtml = $(".batchAddBuildingBuildingTypeHtml");
            queryBuildingType(function (data) {
                var obj={"data": data.data};
                $(data.data).each(function (i, e) {
                    if(e.enumItemName=="车位"){
                        data.data.splice(i,1)
                    }
                });

                console.log(123,obj)
                batchAddBuildingBuildingTypeHtml.append($(".batchAddBuildingBuildingTypeTmpl").tmpl(obj));
            },false)

            bindSelectStairType("stairType");
            bindSelectBuildingNoSuffix("buildingNamePostfix");

            bindSelectAddress(detailAddressList,"address");

            var estateID = getQueryString("estateID");
            var completeYear=null;
            var roomNoRule=null;
            queryCommunityDetail(estateID, function (data) {
                completeYear = data.result.completeYear;
                roomNoRule = data.result.roomNoRule;

                bindDate("#completeYear", function () {
                    if (!!completeYear) {
                        $("#completeYear").val(completeYear)
                    }
                });
                bindRoomNoRule("roomNoRule", roomNoRule)
            });


            layui.use('form', function () {
                var form = layui.form;
                var $ = layui.jquery;
                //批量新增栋座
                form.on("submit(saveBatchAddBuildingHtml)", function (data) {
                    $(detailAddressList).each(function (i,e) {
                        if(e.addressID==data.field["address"]){
                            data.field["address"]=e.address
                        }
                    })

                    checkDataFiledBool(data,["noPublicRent","noPublicSale"])
                    convertDataStringToBool(data,['noPublicRent','noPublicSale'])
                    checkDataFiled(data);
                    console.log(data.field)

                    buttonConfirmAjax($("#saveBatchAddBuildingHtml"), function (callback) {
                        data.field["estateID"]=estateID

                        if(!!data.field["completeYear"]){
                            data.field["completeYear"]=data.field["completeYear"]+"-01-01"+" 00:00:00"
                        }
                        ajaxDataResult($, "/building/batchGenerate", {
                            "model": data.field
                        }, function (data) {
                            callback(data);
                            pageEstateFrameBuildingInfoList.queryWrap2()
                            //queryEstateFrameBuildingInfoList(null, null, queryrender);
                            layer.close(indexBatchAddBuildingHtml);
                        })
                    })
                    return false;
                })
                form.render('select'); //刷新select选择框渲染
                form.render('checkbox');
                form.render('radio');
            })
        })

        layui.use('form', function () {
            var form = layui.form;
            var $ = layui.jquery;
            //新增栋座
            form.on("submit(saveAddBuildingHtml)", function (data) {
                console.log(data.field)
                var arr = Object.entries(data.field).reduce(function (acc, [key, val]) {
                    var reg = new RegExp(/\[\d*\]$/);
                    var index = /\[(\d?)\]$/.exec(key)[1];
                    if (!acc[index]) {
                        acc[index] = {};
                    }
                    acc[index][key.replace(reg, '')] = val
                    return acc;
                }, []);

                var field = [];
                for (var i = 0; i < arr.length; i++) {
                    var obj = arr[i];
                    if (obj != null){
                        obj["estateID"]=estateID;
                        field.push(obj);
                    }
                }
                var flag=false;
                for (var i = 0; i < field.length; i++){

                    if(field[i]["buildingType"]!="车位"){
                        flag=true;
                    }
                    if(field[i]["buildingType"]=="无车位"){
                        layer.msg("栋座类型缺少车位")
                        return
                    }
                }

                for (let y = 0; y < field.length; y++){
                    let fi= field[y]["address"];
                    $(detailAddressList).each(function (i,e) {
                        if(e.addressID==fi){
                            field[y]["address"]=e.address
                        }
                    })
                }

                for (let y = 0; y < field.length; y++){
                    checkDataFiledBoolArray(field[y],["noPublicRent","noPublicSale"])
                }



                console.log("flag",flag)
                console.log(field)

                if(flag==false){
                    buttonConfirmAjax($("#saveAddBuildingHtml"), function (callback) {
                        ajaxDataResult($, "/building/detail/edit", field, function (data) {
                            callback(data);
                            pageEstateFrameBuildingInfoList.queryWrap(null,false)
                            //queryEstateFrameBuildingInfoList(null, null, queryrender);
                            layer.close(index);
                            layer.close(index2);
                        })
                    })
                }
                else{
                    var index2 = layer.open({
                        title: "请选择推送给该栋楼层的属性",
                        type: 1,
                        skin: 'layui-layer-addBuildingUpdateFloorHtml', //样式类名
                        anim: 2,
                        scrollbar: false,
                        area: ['382px', '225px'],
                        content: $(".addBuildingUpdateFloorTmpl").html(),
                        shade: [0.8, '#393D49']
                    });

                    bindSelectPropertyUsage("propertyUsage");

                    form.on("submit(submitAddBuilding)", function (data) {
                        console.log(data.field)
                        if(data.field["propertyUsage"]!=null){
                            $(field).each(function (index,item) {
                                item["propertyUsage"]=data.field["propertyUsage"]
                            })

                        }
                        buttonConfirmAjax($("#saveAddBuildingHtml"), function (callback) {
                            ajaxDataResult($, "/building/detail/edit", field, function (data) {
                                callback(data);
                                pageEstateFrameBuildingInfoList.queryWrap(null,false)
                                //queryEstateFrameBuildingInfoList(null, null, queryrender);
                                layer.close(index);
                                layer.close(index2);
                            })
                        })
                        return false;
                    })
                    form.render('select');
                }
                return false;
            })

            form.render('select'); //刷新select选择框渲染
            form.render('checkbox');
            form.render('radio');
        });
    })

    //编辑栋座详情
    $("body").on("click", ".editBuilding", function () {

        console.log(this)
        var estateID = getQueryString("estateID");
        var buildingID = $(this).attr("buildingID");
        var buildingTypeName=$(this).attr("buildingTypeName");

        var index
        if(buildingTypeName!=="车位"){
            index = layer.open({
                title: "编辑栋座",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['445px', '540px'],
                content: $(".editRoomBuildingHtml").html()
            });

        }
        else {
            index = layer.open({
                title: "编辑栋座",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['470px', '290px'],
                content: $(".editCarportBuildingHtml").html()
            });

        }

        bindBuildingType("buildingType","车位");
        bindRoomNoRule("roomNoRule");
        bindDate("#completeYear");
        bindSelectAddress(detailAddressList, "address")
        //取消添加地理片区
        $(".cancelAdd").click(function () {
            layer.close(index);
        })
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form;

            //编辑栋座
            form.on("submit(editEstateFrameBuildingDetail)", function (data) {
                data.field["buildingID"] = buildingID;
                data.field["estateID"] = estateID;

                $(detailAddressList).each(function (i,e) {
                    if(e.addressID==data.field["address"]){
                        data.field["address"]=e.address
                    }
                })

                console.log(data.field)

                checkDataFiledNumber(data,["elevatorNumber","elevatorRoomNumber"])
                checkDataFiledDate(data,["completeYear"])
                checkDataFiledBool(data,["cbxDenyAdd","cbxDenyDelete","noPublicRent","noPublicSale"])
                buttonConfirmAjax($("#editEstateFrameBuildingDetail"), function (callback) {
                    var list = [];
                    list.push(data.field);

                    ajaxDataResult($, "/building/detail/edit", list, function (data) {
                        callback(data);


                        pageEstateFrameBuildingInfoList.queryWrap2()

                        //queryEstateFrameBuildingInfoList(null,null,pagelist.render)
                        //queryEstateFrameBuildingInfoList(null, null, queryrender);
                        layer.close(index);
                    })

                })
                return false;
            })

            form.render('select'); //刷新select选择框渲染
            form.render('checkbox');
        });

        queryEstateFrameBuildingDetail(buildingID, function (data) {
            renderEstateFrameBuildingDetail(data);
        });

    })


    //楼层列表
    $("body").on("click", ".floorList", function () {
        //楼层列表
        var pageIndex = 1;
        var pageSize = 1000;
        var tempTotalCount = -1;



        var queryBuildingFloorList = function (data, first, callback) {
            if (first == true) {
                callback(data);
            } else {
                console.log("first " + first);
                var $ = layui.jquery;
                ajaxPagingResult($, "/floor/info/list", {
                    "pageIndex": pageIndex,
                    "pageSize": pageSize,
                    "buildingId": buildingID
                }, function (data) {
                    callback(data);
                })
            }
        }
        var renderBuildingFloorList = function (data) {
            var laypage = layui.laypage;
            layui.use(['laypage'], function () {
                laypage.render({
                    elem: 'pageBuildingFloor' //注意，这里的 test1 是 ID，不用加 # 号
                    , count: data.totalCount //数据总数，从服务端得到
                    , limit: pageSize
                    , last: '末页'
                    , curr: pageIndex
                    , first: '首页'
                    , prev: '上一页'
                    , next: '下一页'
                    , jump: function (obj, first) {
                        jumpBuildingFloorList(obj, first, data);
                    }
                });
            });
        }
        var jumpBuildingFloorList = function (obj, first, data) {
            pageIndex = obj.curr;
            pageSize = obj.limit
            queryBuildingFloorList(data, first, function (data) {
                $("#tdBuildingFloorInfo").empty();
                if (data.data.length > 0) {
                    $("#tdBuildingFloorInfoTmpl").tmpl(data.data).appendTo("#tdBuildingFloorInfo");
                } else {
                    var notHtml = "<tr><td align='center' colspan=" + ($("#tdBuildingFloorInfoTmpl").attr("length")) + ">暂无数据</td></tr>";
                    $(notHtml).appendTo("#tdBuildingFloorInfo");
                }
                layui.use('form', function () {
                    var form = layui.form;
                    form.render("checkbox");
                });
                jumpcheck(first, data,queryBuildingFloorList,renderBuildingFloorList);
            });
        }

        var buildingID = $(this).attr("buildingID");
        queryBuildingFloorList(null, null, renderBuildingFloorList);

        var index = layer.open({
            title: "编辑楼层",
            type: 1,
            skin: 'layui-layer-editFloor', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['900px', '450px'],
            content: $(".floorListHtml").html()
        });

        //取消添加地理片区
        $(".cancelAdd").click(function () {
            layer.close(index);
        })
        layui.use('form', function () {
            var $ = layui.jquery,
                form = layui.form;

            //全选楼层列表
            form.on('checkbox(cbxChooseAllBuildingFloor)', function (data) {
                var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
                child.each(function (index, item) {
                    item.checked = data.elem.checked;
                });
                form.render('checkbox');
            });

            form.render('select'); //刷新select选择框渲染
            form.render('checkbox');
        });

        var queryBuildingFloorDetail = function (floorID, callback,sync) {
            ajaxDataResult($, "/floor/detail", {"floorId": floorID}, function (data) {
                if(data.result!=null){
                    callback(data);
                }
            },sync)
        }

        //编辑楼层详情
        $("body").off("click", ".editFloor");
        $("body").on("click", ".editFloor", function () {

            var renderBuildingFloorDetail = function (data) {
                console.log(111)
                console.log(data);
                $("#roomNoRule").val(data.result.roomNoRule);
                $("#selectPropertyUsage").val(data.result.propertyUsage);
                $("#selectEstateBusinessType").val(data.result.estateBusinessType);
                $('#isOnlyRent').prop("checked", data.result.isOnlyRent);
                $('#noPublic').prop("checked", data.result.noPublic);
                $("#floorDESC").val(data.result.floorDESC);
                $("#floorHight").val(data.result.floorHight);
                bindMappingFloor($("#mappingFloor"),   {"mappingFloorID":data.result.mappingFloorID})

                layui.use('form', function () {
                    var $ = layui.jquery,
                        form = layui.form;
                    form.render('select'); //刷新select选择框渲染
                    form.render('checkbox');
                });
            }

            var floorID = $(this).attr("floorID");
            var floorName = $(this).attr("floorName");



            var index = layer.open({
                title: "编辑楼层",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['400px', '500px'],
                content: $(".editFloorHtml").html()
            });
            bindSelectPropertyUsage("propertyUsage");
            bindSelectEstateBusinessType("estateBusinessType");
            bindRoomNoRule("roomNoRule");

            bindMappingFloor($("#mappingFloor"),null)
            //取消添加地理片区
            $(".cancelAdd").click(function () {
                layer.close(index);
            })
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form;

                //编辑楼层
                form.on("submit(editBuildingFloorDetail)", function (data) {
                    if(!checkMultipleSelectRequired($(".mappingFloor"))){
                        return false;
                    }

                    data.field["floorID"] = floorID;
                    //data.field["floorName"] =floorName
                    data.field["buildingID"] =buildingID
                    if(data.field["isOnlyRent"]=="on"){
                        data.field["isOnlyRent"]=true;
                    }
                    else{
                        data.field["isOnlyRent"]=false;
                    }
                    if(data.field["noPublic"]=="on"){
                        data.field["noPublic"]=true;
                    }
                    else{
                        data.field["noPublic"]=false;
                    }

                    var mappingFloor = $('#mappingFloor').val();
                    if(!!mappingFloor){
                        data.field["mappingFloorID"]=parseInt(mappingFloor);
                    }

                    queryBuildingFloorDetail(floorID, function (qdata) {
                        buttonConfirmAjax($("#editBuildingFloorDetail"), function (callback) {

                            for (var a in data.field) {
                                console.log('这是属性名' + a + ' 属性值' + data.field[a] + ' 寻找', qdata.result[a]); /*属性名*/
                                qdata.result[a] = data.field[a]
                            }
                            ;

                            ajaxDataResult($, "/floor/detail/edit", {"model": qdata.result}, function (data) {
                                callback(data);
                                queryBuildingFloorList(null, null, renderBuildingFloorList);
                                layer.close(index);
                            })
                        })
                    })

                    return false;
                })

                form.render('select'); //刷新select选择框渲染
                form.render('checkbox');
            });

            queryBuildingFloorDetail(floorID, function (data) {
                renderBuildingFloorDetail(data);
            });
        })

        //新增单个楼层详情
        $("body").off("click", ".addFloor");
        $("body").on("click", ".addFloor", function () {


            var index = layer.open({
                title: "新增单个楼层",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['400px', '550px'],
                content: $(".addFloorHtml").html()
            });
            bindSelectPropertyUsage("propertyUsage");
            bindSelectEstateBusinessType("estateBusinessType");
            bindRoomNoRule("roomNoRule");

            bindMappingFloor($("#mappingFloor"),null)
            //取消添加地理片区
            $(".cancelAdd").click(function () {
                layer.close(index);
            })

            $('#floorName').on('keyup', function(event) {
                console.log($('#floorName').val());

                queryMappingFloor(function (result) {
                    $(result).each(function (i, e) {
                        if(e.floorName===$('#floorName').val()){
                            var obj=$("#mappingFloor");
                            var option = new Option(e.floorName + "(" + e.searchFloor + ")", e.mappingFloorID, false, true);
                            obj.append(option);
                            obj.trigger('change');
                        }
                    });
                })
            });

            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form;

                //新增楼层
                form.on("submit(editBuildingFloorDetail)", function (data) {
                    if(!checkMultipleSelectRequired($(".mappingFloor"))){
                        return false;
                    }

                    data.field["buildingID"] = buildingID
                    if (data.field["isOnlyRent"] == "on") {
                        data.field["isOnlyRent"] = true;
                    } else {
                        data.field["isOnlyRent"] = false;
                    }
                    if (data.field["noPublic"] == "on") {
                        data.field["noPublic"] = true;
                    } else {
                        data.field["noPublic"] = false;
                    }

                    var mappingFloor = $('#mappingFloor').val();
                    if (!!mappingFloor) {
                        data.field["mappingFloorID"] = parseInt(mappingFloor);
                    }


                    buttonConfirmAjax($("#editBuildingFloorDetail"), function (callback) {

                        ajaxDataResult($, "/floor/detail/edit", {"model": data.field}, function (data) {
                            callback(data);
                            queryBuildingFloorList(null, null, renderBuildingFloorList);
                            layer.close(index);
                        })
                    })


                    return false;
                })

                form.render('select'); //刷新select选择框渲染
                form.render('checkbox');
            });

        })

        //批量新增楼层详情
        $("body").off("click", ".batchAddFloor");
        $("body").on("click", ".batchAddFloor",function (e) {
            var index = layer.open({
                title: "批量新增楼层",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['375px', '470px'],
                content: $(".batchAddFloorHtml").html()
            });
            bindSelectPropertyUsage("propertyUsage");
            bindSelectEstateBusinessType("estateBusinessType");
            bindRoomNoRule("roomNoRule");
            //取消添加地理片区
            $(".cancelAdd").click(function () {
                layer.close(index);
            })
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form;

                //新增楼层
                form.on("submit(addBuildingFloorDetail)", function (data) {

                    data.field["buildingID"] = buildingID;
                    data.field["mappingFloorID"]=0;
                    if(data.field["isOnlyRent"]=="on"){
                        data.field["isOnlyRent"]=true;
                    }
                    else{
                        data.field["isOnlyRent"]=false;
                    }
                    if(data.field["noPublic"]=="on"){
                        data.field["noPublic"]=true;
                    }
                    else{
                        data.field["noPublic"]=false;
                    }

                    console.log(data.field)
                    buttonConfirmAjax($("#addBuildingFloorDetail"), function (callback) {
                        ajaxDataResult($, "/floor/batchgenerate", {"model":data.field}, function (data) {
                            callback(data);
                            queryBuildingFloorList(null, null, renderBuildingFloorList);
                            layer.close(index);
                        })
                    })

                    return false;
                })

                form.render('select'); //刷新select选择框渲染
                form.render('checkbox');
            });
        })

        //批量编辑楼层详情
        $("body").off("click", ".batchEditFloor");
        $("body").on("click", ".batchEditFloor",function (e) {
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseBuildingFloor");
            if(checked==null||checked.length<1){
                layer.msg("请选择数据(最少勾选一条数据)！")
                return;
            }
            var index = layer.open({
                title: "批量编辑楼层",
                type: 1,
                skin: 'layui-layer-demo', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['410px', '360px'],
                content: $(".batchEditFloorHtml").html()
            });

            $('.divSingle').css("display","none");

            bindSelectPropertyUsage("propertyUsage");
            bindSelectEstateBusinessType("estateBusinessType");
            bindRoomNoRule("roomNoRule");
            //取消添加地理片区
            $(".cancelAdd").click(function () {
                layer.close(index);
            })
            layui.use('form', function () {
                var $ = layui.jquery,
                    form = layui.form;

                //批量编辑楼层
                form.on("submit(editBuildingFloorDetail)", function (data) {

                    console.log(111111,data)
                    cbxButtonAjax(e.target, checked, function (item) {
                        return item.attr("floorID");
                    }, function (ids, callback) {
                        console.log(ids)
                        var list = [];
                        ids.forEach(function (value,index){
                            var data2= JSON.parse(JSON.stringify(data))
                            data2.field["floorID"] = value;

                            data2.field["buildingID"] = buildingID;
                            data2.field["mappingFloorID"]=0;
                            if(data2.field["isOnlyRent"]=="on"){
                                data2.field["isOnlyRent"]=true;
                            }
                            else{
                                data2.field["isOnlyRent"]=false;
                            }
                            if(data2.field["noPublic"]=="on"){
                                data2.field["noPublic"]=true;
                            }
                            else{
                                data2.field["noPublic"]=false;
                            }
                            console.log(data2.field);
                            list.push(data2.field);
                            /* queryBuildingFloorDetail(value, function (qdata) {
                                 for (var a in data2.field) {
                                     console.log('这是属性名' + a); /!*属性名*!/
                                     console.log('属性值' + data2.field[a]); /!*属性值*!/
                                     console.log('寻找',qdata.result[a])

                                     if(data2.field[a]!=null&&data2.field[a]!==""){
                                         qdata.result[a]=data2.field[a]
                                         console.log('赋值',qdata.result[a])
                                     }
                                 };
                                 list.push(qdata.result);
                             },false);*/



                        });
                        console.log(list)
                        ajaxDataResult($, "/floor/detail/batch/edit",{"models":list} , function (data) {
                            callback();
                            queryBuildingFloorList(null, null, renderBuildingFloorList);
                            layer.close(index);
                            //console.log(3333333,$('.cbxChooseAllBuildingFloor'))
                            $('#cbxChooseAllBuildingFloor').removeAttr("checked");
                            //form.render('checkbox');

                        })
                    })
                    return false;
                })

                form.render('select'); //刷新select选择框渲染
                form.render('checkbox');
            });
        })

        //批量删除楼层
        $("body").off("click", "#batchDeleteFloor");
        $("body").on("click", "#batchDeleteFloor",function (e) {
            var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseBuildingFloor");
            cbxButtonAjax(e.target, checked, function (item) {
                return item.attr("floorID");
            }, function (ids, callback) {
                ajaxDataResult($, "/floor/delete", {"floorIds": ids}, function (data) {
                    callback();
                    queryBuildingFloorList(null, null, renderBuildingFloorList);
                })
            })
        })

        //删除楼层
        $("body").off("click", "#deleteFloor");
        $("body").on("click", "#deleteFloor", function (e) {
            var floorID = $(this).attr("floorID");
            var ids = [];
            ids.push(floorID)

            buttonAjax(e.target, function (callback) {
                ajaxDataResult($, "/floor/delete", {"floorIds": ids}, function (data) {
                    callback();
                    queryBuildingFloorList(null, null, renderBuildingFloorList);
                })

            })
        })


    })

})

var isChange=true

var changeColor=function (e) {


    if(isChange){
        $('#tdEstateFrameBuildingInfo').children('tr').each(function (index, item) {
            $(item).removeClass('changeColor')
        });
        $(e).attr("class", "changeColor");
    }
    isChange=true;
}


//合并栋座
var mergebuilding=function (e) {
    var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseEstateFrameBuilding");
    if(checked==null||checked.length<1){
        layer.msg("请选择数据(最少勾选一条数据)！")
        return;
    }
    var index = layer.open({
        title: "合并栋座信息",
        type: 1,
        skin: 'layui-layer-mergeBuildingHtml', //样式类名
        anim: 2,
        scrollbar: false,
        area: ['600px', '400px'],
        content: $(".mergeBuildingHtml").html(),
        shade: [0.8, '#393D49'],
    });

    //bindEstate($(".estateSumo"));
    bindEstate2($("#estateSumo2"),false,null);

    $("#closeBtn").click(function () {
        layer.close(index);
    })
    var data = [];
    $.each(checked, function (i, e) {
        var item = $(e);
        data.push({"fromBuildingID":parseInt(item.attr("buildingID")),"fromBuildingName":item.attr("buildingName")});
    });
    $("#tdBuildingRelationLeft").empty();
    $("#tdBuildingRelationLeftTmpl").tmpl(data).appendTo("#tdBuildingRelationLeft");

    $("#tdBuildingRelationRight").empty();
    $("#tdBuildingRelationRightTmpl").tmpl(data).appendTo("#tdBuildingRelationRight");

    $(data).each(function (index,item) {
        console.log(111,item)
        var temp="#buildingSumo"+item.fromBuildingID
        bindBuildingSumo2($(temp),0,0);
    })

    /*    initBuildingSumo($('.buildingSumo'));*/
    console.log(data)
    $("#estateSumo2").on("change", function(e) {
        var values = $('.estateSumo2').val();
        if(!values){
            $(data).each(function (index,item) {
                console.log(111,item)
                var temp="#buildingSumo"+item.fromBuildingID
                bindBuildingSumo2($(temp),parseInt(values),0);
            })
        }
        else{
            $(data).each(function (index,item) {
                console.log(111,item)
                var temp="#buildingSumo"+item.fromBuildingID
                bindBuildingSumo2($(temp),parseInt(values));
            })
        }
    });

    /*    $('.estateSumo').on( 'sumo:closed' , function(sumo) {
            var values = $('.estateSumo').val();
            if(values==null){
                clearBuildingSumo($(".buildingSumo"));
            }
            else{
                bindBuildingSumo($("select.buildingSumo"),parseInt(values));
            }
        });*/

    $("#saveBtn").click(function (e) {
        var values = $('.estateSumo2').val();
        let rows = $("#tableBuildingRelationRight tr")
        let tableBuildingRelationRight = []
        for (let i=1, len = rows.length; i < len; i++) {
            var a=$(rows[i]).children()[1];
            console.log(a)
            let fromBuildingID = $(rows[i]).children()[0].innerText
            var temp="#buildingSumo"+fromBuildingID
            var toBuildingID=parseInt($(a).find(temp).val());

            console.log(123,toBuildingID,fromBuildingID)
            if(!!toBuildingID){
                tableBuildingRelationRight.push({"fromBuildingID": fromBuildingID,"toBuildingID":toBuildingID})
            }

        }
        console.log(tableBuildingRelationRight)
        var originBuildingIds=[];
        var targetBuildingIds=[];
        tableBuildingRelationRight.forEach(function (value,index){
            originBuildingIds.push(value.fromBuildingID)
            targetBuildingIds.push(value.toBuildingID)

        })
        if(targetBuildingIds.length<(rows.length-1)){
            layer.msg('不能为空',{icon: 5})
            return false;
        }

        cbxButtonAjax(e.target, checked, function (item) {
            return parseInt(item.attr("buildingID"));
        }, function (ids, callback) {


            var estateID = getQueryString("estateID");
            var request={
                "originBuildingIds": originBuildingIds,
                "originEstateId": estateID,
                "targetBuildingIds": targetBuildingIds,
                "targetEstateId": parseInt(values)
            }
            console.log(request)
            ajaxDataResult($,"/building/merge",request,function (data) {
                callback();
                pageEstateFrameBuildingInfoList.queryWrap2()
                //queryEstateFrameBuildingInfoList(null, null, queryrender);
                layer.close(index);
            })
        })
    })
}

//转移栋座
var transferbuilding=function (e) {
    var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChooseEstateFrameBuilding");
    if(checked==null||checked.length<1){
        layer.msg("请选择数据(最少勾选一条数据)！")
        return;
    }
    var index = layer.open({
        title: "转移栋座信息",
        type: 1,
        skin: 'layui-layer-transferBuildingHtml', //样式类名
        anim: 2,
        scrollbar: false,
        area: ['600px', '240px'],
        content: $(".transferBuildingHtml").html(),
        shade: [0.8, '#393D49'],
    });

    $("#closeBtn").click(function () {
        layer.close(index);
    })
    //bindEstate($(".estateSumo"));
    bindEstate2($("#estateSumo2"),false,null,null,$('#cityName').val());

    layui.use('form', function () {
        var form = layui.form;
        form.render("select");
    });
    $("#saveBtn").click(function (e) {
        console.log(checked)
        if(!checkMultipleSelectRequired($(".estateSumo2"))){
            return false;
        }

        cbxButtonAjax(e.target, checked, function (item) {
            return parseInt(item.attr("buildingID"));
        }, function (ids, callback) {
            var values = $('.estateSumo2').val();
            console.log(values);
            ajaxDataResult($,"/building/transfer",{
                "buildingIds": ids,
                "targetEstateId": parseInt(values)
            },function (data) {
                callback();
                pageEstateFrameBuildingInfoList.queryWrap2()
                //queryEstateFrameBuildingInfoList(null, null, queryrender);
                layer.close(index);
            })
        })
    })
}

//栋作详情
var renderEstateFrameBuildingDetail = function (data) {
    console.log("aaaaaaaaaaaa")
    console.log(data.result)
    $("#buildingName").val(data.result.buildingName);
    $("#certName").val(data.result.certName);

    if($("#address").is("select")){
        console.log(111,$("#address"),data.result.address)
        //$('select#address').val(data.result.address);
        //$('#address option:contains('+data.result.address+')').attr("selected",true);
        $('#address option').filter(function() {
            return $(this).text().indexOf(data.result.address) !== -1;
        }).attr("selected",true);
    }
    else {
        $("#address").val(data.result.address);
    }



    $("#startFloor").val(data.result.startFloor);
    $("#totalFloors").val(data.result.totalFloors);
    $("#completeYear").val(data.result.completeYear);
    $("#roomNoRule").val(data.result.roomNoRule);
    $('#cbxDenyAdd').prop("checked", data.result.cbxDenyAdd);
    $('#cbxDenyDelete').prop("checked", data.result.cbxDenyDelete);
    $("#elevatorNumber").val(data.result.elevatorNumber);
    $("#elevatorRoomNumber").val(data.result.elevatorRoomNumber);
    $("#buildingType").val(data.result.buildingType);
    $('#noPublicRent').prop("checked", data.result.noPublicRent);
    $('#noPublicSale').prop("checked", data.result.noPublicSale);
    layui.use('form', function () {
        var form = layui.form;
        form.render("checkbox");
        form.render("select");
    });
}

//加号
var addBuildingHtmlPic = function () {
    var addBuildingHtmlContent = $(".addBuildingHtmlContent:eq(0)");
    /*    var contentTops= addBuildingHtmlContent.find(".contentTop");
        var addBuildingHtmlContentTopTmpl = $($("#addBuildingHtmlContentTopTmpl").html());*/

    queryBuildingType(function (data) {
        var flag=false
        var obj={"id": radioIndex,"data": data.data};
        $(data.data).each(function (i, e) {
            if(e.enumItemName=="车位"){
                data.data.splice(i,1)
                flag=true
                obj["carportTitle"]=e.enumItemName
            }
        });
        if(!flag){
            obj["carportTitle"]="无车位"
        }
        console.log(123,obj)
        addBuildingHtmlContent.append($("#addBuildingHtmlContentTopTmpl").tmpl(obj));
    },false)

    bindSelectEstateBusinessType("estateBusinessType["+radioIndex+"]")

    bindSelectStairType("selectStairType["+radioIndex+"]");


    bindSelectAddress(detailAddressList,"address["+radioIndex+"]");

    var estateID = getQueryString("estateID");
    var completeYear=null;
    var roomNoRule=null;
    var roomNoRuleName="roomNoRule["+radioIndex+"]";
    var completeYearName='completeYear['+radioIndex+']';
    if(estateID!=null&&estateID!==""&&estateID!=='0'){
        queryCommunityDetail(estateID, function (data) {
            completeYear=data.result.completeYear;
            roomNoRule=data.result.roomNoRule;
            bindRoomNoRule(roomNoRuleName,roomNoRule);


            bindDate("input[name='"+completeYearName+"']",function () {
                if(!!completeYear){
                    $("input[id='"+completeYearName+"']").val(completeYear)
                }
            });
        });
    }






    layui.use('form', function () {
        var $ = layui.jquery,
            form = layui.form;

        form.on("radio(buildingType["+radioIndex+"])", function (data) {
            if(data.value=="车位"){
                $(this).parent().parent().parent().css("height","140px")
                layverify.displayblock2($(this).parent().parent().next());
                layverify.displaynone2($(this).parent().parent().next().next())
                layverify.displaynone2($(this).parent().parent().next().next().next())
                layverify.displaynone2($(this).parent().parent().next().next().next().next())
            }
            else{
                $(this).parent().parent().parent().css("height","238px")
                layverify.displaynone2($(this).parent().parent().next())
                layverify.displayblock2($(this).parent().parent().next().next());
                layverify.displayblock2($(this).parent().parent().next().next().next());
                layverify.displayblock2($(this).parent().parent().next().next().next().next());
            }
            form.render('select');
        });

        form.render('select'); //刷新select选择框渲染
        form.render('radio');
        form.render('checkbox');
    });


    radioIndex = radioIndex + 1;
}
//栋作详情


//楼盘框架详情
var renderEstateFrameDetail = function (data) {
    $("#estateName").text(data.result.estateName);
    $("#estateFrameDetailCertName").text(data.result.certName==null?"":data.result.certName);


    $(data.result.propertyUsageObjects).each(function (i, e){
        if(e.itemName=='商铺'){
            $("#districtName").text(data.result.shopDistrictName==null?"":data.result.shopDistrictName);
            $("#zoneName").text(data.result.shopZoneName==null?"":data.result.shopZoneName);
        }
        else if(e.itemName=='写字楼'){
            $("#districtName").text(data.result.officeDistrictName==null?"":data.result.officeDistrictName);
            $("#zoneName").text(data.result.officeZoneName==null?"":data.result.officeZoneName);
        }
        else{
            $("#districtName").text(data.result.businessDistrictName==null?"":data.result.businessDistrictName);
            $("#zoneName").text(data.result.zoneName==null?"":data.result.zoneName);
        }

        console.log(444,e.itemName)
    })



    $("#estateCode").text(data.result.estateCode);
    $(document).attr("title",data.result.estateName+"楼盘框架栋座列表");
}

//楼盘框架详情

var plusHouseRightName=function () {
    if($('.roomplus').length>=5){
        layer.msg("房号产证名最多添加五个！")
        return;
    }

    $("#houseRightNameHtml").after($("#houseRightNameTmpl").tmpl());
}

var reduceHouseRightName=function (e) {
    console.log(e)
    $(e).parent().remove();
}

/*//栋座列表
var queryEstateFrameBuildingInfoList = function (data, first, callback) {
    var estateID = getQueryString("estateID");
    if (first == true) {
        callback(data,jump);
    } else {
        console.log("first " + first);
        var $ = layui.jquery;
        ajaxPagingResult($, "/building/info/list", {
            "pageIndex": pageIndex,
            "pageSize": pageSize,
            "estateID": estateID
        }, function (data) {
            callback(data,jump);
        })
    }
}

var tdHtmlName="#tdEstateFrameBuildingInfo"
var tdTmplName="#tdEstateFrameBuildingInfoTmpl"
var query=queryEstateFrameBuildingInfoList;*/



//栋座列表
