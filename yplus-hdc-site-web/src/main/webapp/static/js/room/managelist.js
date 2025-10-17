var pageIndex=1;
var pageSize=10000;
var tempTotalCount = -1;

$(function () {
    window.onresize = resetWidth;
    resetWidth();

    verifypermissions.verifyPagePermission("nav.hdc.estate.frame","无楼盘框架权限");
    layui.use(['laypage', 'layer'], function() {
        var laypage = layui.laypage,
            layer = layui.layer;
    });

    var buildingID = getQueryString("buildingID");
    if(buildingID==null){
        layer.msg("缺少参数", { icon: 2 });
        return;
    }
    var estateID = getQueryString("estateID");
    var buildingName
    var estateName
    queryEstateFrameBuildingDetail(buildingID, function (data) {
        buildingName= data.result.buildingName;
        estateName= data.result.estateName
        renderEstateFrameBuildingDetail(data);
    });


    queryRoomGroupByFloorList(null, null, renderRoomGroupByFloorList);



    // 关联户型图
    $(".layoutPic").click(function(e) {
        var roomCodes=[]
        var child = $('body').find('.cellCheckRoom');
        child.each(function (index, item) {
            if(item.checked==true){
                var roomCode = $(this).attr("roomCode");
                roomCodes.push(roomCode)
            }
        });
        if (roomCodes.length <= 0) {
            layer.msg("请选择数据(最少勾选一条数据)！")
            return;
        }
        var index = layer.open({
            title: "户型图关联",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['710px', '530px'],
            content: $(".layoutPicHtml").html()
        });
        bindHouseTypeImageGroup();
        //取消添加地理片区
        $("#layoutPicCancel").click(function() {
            layer.close(index);
        })
        queryHouseTypeImageList(null, null, renderHouseTypeImageList);
        layui.use('form', function() {
            var $ = layui.jquery,
                form = layui.form;
            //绑定户型图
            form.on("submit(layoutPicSave)", function (data) {
                data.field["buildingID"]=buildingID;
                data.field["state"]=1;
                var child = $(data.elem).parents('form').find('.layoutCard-one');
                var houseTypeImgIDs=[];
                child.each(function (index, item) {
                    var check = $(this).attr("check");
                    if(check=="1"){
                        var houseTypeImgID = $(this).attr("houseTypeImgID");
                        houseTypeImgIDs.push(houseTypeImgID)
                    }
                });
                data.field["houseTypeImgIDs"]=houseTypeImgIDs;
                if(houseTypeImgIDs.length<1){
                    layer.msg("请选择数据(最少勾选一条数据)！")
                    return;
                }
                var roomCodes=[]
                var child = $('body').find('.cellCheckRoom');
                child.each(function (index, item) {
                    if(item.checked==true){
                        var roomCode = $(this).attr("roomCode");
                        roomCodes.push(roomCode)
                    }
                });
                data.field["roomCodes"]=roomCodes;

                buttonConfirmAjax($("#manageEdit"), function (callback) {
                    ajaxDataResult($, "/house/housetype/bindimage", data.field, function (data) {
                        callback(data);
                        queryRoomGroupByFloorList(null, null, renderRoomGroupByFloorList);
                        layer.close(index);
                    })
                })

                return false;
            })
            form.render('select'); //刷新select选择框渲染nn
            form.render('checkbox');
        })

        $("#selectUpload").click(function(e) {
            var indexSelectUpload = layer.open({
                title: "上传户型图",
                type: 1,
                skin: 'layui-layer-layoutPicUploadHtml', //样式类名
                anim: 2,
                scrollbar: false,
                area: ['620px', '720px'],
                content: $(".layoutPicUploadHtml").html()
            });

            $("#btnlayoutPicUploadClose").click(function() {
                layer.close(indexSelectUpload);
            })

            $('#layoutPicUploadBuildingName').text(estateName+" "+buildingName)

            /*            layui.use('form', function () {
                            var form = layui.form;
                            var $ = layui.jquery;
                            form.on("submit(btnlayoutPicUploadEdit)", function (data) {
                                //alert(1)
                            })

                        })*/

            layui.use('upload', function(){
                var upload = layui.upload;

                //执行实例
                var uploadInst = upload.render({
                    elem: '#uploadPic' //绑定元素
                    ,url: '/common/uploadImg' //上传接口
                    ,auto:false
                    ,bindAction: '#btnlayoutPicUploadEdit'
                    ,choose: function(obj){
                        var files = obj.pushFile();
                        obj.preview(function(index, file, result){
                            $('#imgPic').attr('src', result);
                        });
                    }
                    ,accept: 'images'
                    ,acceptMime: 'image/*'
                    ,before: function(obj){
                        if(!checkMultipleSelectRequired($("#roomNumber"))){
                            return false;
                        }
                        if(!checkMultipleSelectRequired($("#houseTypeName"))){
                            return false;
                        }
                        OpenLoading();
                    }
                    ,done: function(res, index, upload){
                        if(res.resultNo==0){
                            var fileUrl= res.result.fileUrl
                            ajaxDataResult($, "/estatemanage/addSingleHouseTypeImg", {
                                "houseTypeImg": {
                                    "estateID": estateID,
                                    "imgPath": fileUrl,
                                    "houseTypeName": $('#houseTypeName').val(),
                                    "houseTypeImgID": 0,
                                    "roomNumber": $('#roomNumber').val(),
                                    "hallNumber": $('#hallNumber').val(),
                                    "toiletNumber": $('#toiletNumber').val(),
                                    "balconyNumber": $('#balconyNumber').val(),
                                    "shareArea": $('#shareArea').val(),
                                    "buildingArea": $('#buildingArea').val(),
                                    "actualArea": $('#actualArea').val()
                                }
                            }, function (data) {
                                queryHouseTypeImageList(null, null, renderHouseTypeImageList);
                                layer.close(indexSelectUpload);
                                CloseLoading();
                            })
                        }
                        else{
                            layer.msg("请求错误:" + res.message, { icon: 2 });
                            CloseLoading();
                        }
                        console.log(res)


                        //上传完毕回调
                    }
                    ,error: function(index, upload){
                        layer.msg("请求错误", { icon: 2 });
                        CloseLoading();
                    }
                });
            });
        })
    })

    //批量编辑
    $(".main-bottom-btns-add").click(function(e) {
        var roomCodes=[]
        var child = $('body').find('.cellCheckRoom');
        child.each(function (index, item) {
            if(item.checked==true){
                var roomCode = $(this).attr("roomCode");
                roomCodes.push(parseInt(roomCode))
            }
        });
        if (roomCodes.length <= 0) {
            layer.msg("请选择数据(最少勾选一条数据)！")
            return;
        }
        var index = layer.open({
            title: "批量编辑",
            type: 1,
            skin: 'layui-layer-demo', //样式类名
            anim: 2,
            scrollbar: false,
            area: ['810px', '230px'],
            content: $(".batchEditHtml").html()
        });



        //取消添加地理片区
        $("#btnClose").click(function() {
            layer.close(index);
            return false;
        })
        layui.use('form', function() {
            var $ = layui.jquery,
                form = layui.form;

            form.on("submit(batchedit)", function (data) {
                /*                var roomCodes=[]
                                var child = $('body').find('.cellCheckRoom');
                                child.each(function (index, item) {
                                    if(item.checked==true){
                                        var roomCode = $(this).attr("roomCode");
                                        roomCodes.push(parseInt(roomCode))
                                    }
                                });*/
                data.field["houseIds"]=roomCodes;
                console.log( data.field)
                buttonConfirmAjax($("#manageEdit"), function (callback) {
                    ajaxDataResult($, "/house/batch/edit", data.field, function (data) {
                        callback(data);
                        queryRoomGroupByFloorList(null, null, renderRoomGroupByFloorList);
                        layer.close(index);
                    })
                })
                return false;
            })
        })
    })

    //取消绑定户型图
    $(".layoutImgCancel").click(function(e) {
        var roomCodes=[]
        var child = $('body').find('.cellCheckRoom');
        child.each(function (index, item) {
            if(item.checked==true){
                var roomCode = $(this).attr("roomCode");
                roomCodes.push(roomCode)
            }
        });
        if (roomCodes.length <= 0) {
            layer.msg("请选择数据(最少勾选一条数据)！")
            return;
        }
        var data={'roomCodes':roomCodes,'state':0};
        console.log(data);

        buttonConfirmAjax($("#manageEdit"), function (callback) {
            ajaxDataResult($, "/house/housetype/bindimage", data, function (data) {
                callback(data);
                queryRoomGroupByFloorList(null, null, renderRoomGroupByFloorList);
            })
        })
    })



    var tempTotalCount = -1;
    var queryHouseTypeImageList = function (data, first, callback) {
        if (first == true) {
            callback(data);
        } else {
            console.log("first " + first);
            var $ = layui.jquery;
            var selectHousemodeltype = $("#selectHousemodeltype").val();
            var selectRoomType = $("#selectRoomType").val();
            ajaxPagingResult($, "/house/housetype/image/list", {
                "estateId": estateID,
                "houseTypeName": selectHousemodeltype,
                "roomtype": selectRoomType
            }, function (data) {
                callback(data);
            })
        }
    }
    var renderHouseTypeImageList = function (data) {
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
                , jump: function (obj, first) {
                    jumpHouseTypeImageList(obj, first, data);
                }
            });
        });
    }
    var jumpHouseTypeImageList = function (obj, first, data) {
        pageIndex = obj.curr;
        pageSize = obj.limit
        queryHouseTypeImageList(data, first, function (data) {
            if (data.data.length > 0) {
                $("#layoutImg-top").empty();
                $("#tmplImage").tmpl(data.data).appendTo("#layoutImg-top");
            } else {
                $("#layoutImg-top").empty();
            }
            layui.use('form', function () {
                var form = layui.form;
                form.render("checkbox");
            });
            checkHouseTypeImageList(first, data);
        });
    }
    var checkHouseTypeImageList = function (first, data) {
        console.log("数量对比 " + (tempTotalCount - data.totalCount));
        if ((tempTotalCount - data.totalCount) == 0) {
            console.log("数量无变化 " + tempTotalCount + " " + data.totalCount);
        } else {
            if (first != true) {
                console.log("数量有变化 " + tempTotalCount + " " + data.totalCount);
                queryHouseTypeImageList(null, null, render);
            } else {
                console.log("数量有变化但第一次 " + tempTotalCount + " " + data.totalCount);
            }
            tempTotalCount = data.totalCount;
        }
    }

    //搜索户型图
    $("body").on("click", "#selectSearch", function () {
        pageIndex = 1;
        queryHouseTypeImageList(null, null, renderHouseTypeImageList);
    })

    //显示户型图
    $("body").on("click", ".viewImage", function () {
        queryRoomHouseTypeImg($(this).attr('roomCode'),function (data) {
            if(data.result.length>0){
                var path= data.result[0].imgPath;
                layer.photos({
                    photos: { "data": [{"src": path}]}
                });
            }
            console.log(data)
        })

    })

    //放大户型图
    $("body").on("click", ".imgBig", function (event) {
        event.stopPropagation();
        /*        var index = layer.open({
                    title: "查看户型图",
                    type: 1,
                    skin: 'layui-layer-demo', //样式类名
                    anim: 2,
                    scrollbar: false,
                    area: ['710px', '630px'],
                    content: $(".layoutPicViewHtml").html()
                });
                var path= $(this).attr("path");
                $('#imgPicView').attr('src', path);*/
        var path= $(this).attr("path");
        layer.photos({
            photos: { "data": [{"src": path}]}
        });
    })
    //点击户型图
    $("body").on("click", ".layoutCard-one", function () {
        var housetypeimgidthis = $(this).attr("housetypeimgid");
        $(".layoutCard-one").each(function (index, item) {
            var housetypeimgiditem = $(item).attr("housetypeimgid");
            console.log(housetypeimgiditem,housetypeimgidthis)
            if(housetypeimgiditem!=housetypeimgidthis){
                $(item).attr('check','0')
                $(item).css("border","2px solid white");
            }

        })


        var check=$(this).attr('check');
        if(check=="1"){
            $(this).attr('check','0')
            $(this).css("border","2px solid white");
        }
        else {
            $(this).attr('check','1')
            $(this).css("border","2px solid red");
        }


    })

    layui.use('form', function() {
        var $ = layui.jquery,
            form = layui.form;
        form.on('checkbox(allCheckRoom)', function (data) {
            var child = $(data.elem).parents('table').find('input[type="checkbox"]');
            child.each(function (index, item) {
                item.checked = data.elem.checked;
            });
            form.render('checkbox');
        });

        form.on('checkbox(columnCheckRoom)', function (data) {
            var column1 = $(data.elem).attr("column");

            var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
            child.each(function (index, item) {
                var column2 = $(item).attr("column");
                if(column1==column2){
                    item.checked = data.elem.checked;
                }
            });
            form.render('checkbox');
        });

        form.on('checkbox(rowCheckRoom)', function (data) {
            var child = $(data.elem).parents('tr:eq(0)').find('input[type="checkbox"]');
            child.each(function (index, item) {
                item.checked = data.elem.checked;
            });
            form.render('checkbox');
        });



        form.render('select'); //刷新select选择框渲染nn
        form.render('checkbox');
    });
})

function resetWidth() {
    var width=$(window).width()-$('.el-aside').width()-parseInt($('.main-middle').css('margin-left').replace('px',''))-parseInt($('.main-middle').css('margin-right').replace('px',''))-parseInt($('.tableList').css('margin-right').replace('px',''))*2;
    $('.tableList').css("width",width+"px");
    $('.tableList').css("overflow-x","auto");
}

var bindHouseTypeImageGroup=function(){
    var estateID = getQueryString("estateID");
    ajaxPagingResult($,"/house/housetype/image/group/list", {"estateId":estateID},function (data) {
        var selectHousemodeltype =$("select[name='selectHousemodeltype']")[0];
        $(selectHousemodeltype).html("<option value='-1'>全部</opton>");
        $(data.data).each(function (i, e) {
            $(selectHousemodeltype).append("<option value='" + e.houseTypeName + "'>" +e.houseTypeName + "</option>");
        });
        layui.use('form', function () {
            var form = layui.form;
            form.render("select");
        });
    })
}



var queryEstateFrameBuildingDetail = function (buildingID, callback) {
    ajaxDataResult($, "/building/detail", {"buildingId": buildingID}, function (data) {
        callback(data);
    })
}

var renderEstateFrameBuildingDetail = function (data) {
    $("#buildingName").text(data.result.buildingName);
    $("#districtName").text(data.result.districtName==null?"":data.result.districtName);
    $("#gscopeName").text(data.result.gscopeName==null?"":data.result.gscopeName);
    $("#estateName").text(data.result.estateName);
    $("#roomCount").text(data.result.roomCount);
}


var queryRoomGroupByFloorList= function (data,first,callback) {
    if(first==true){
        callback(data);
    }
    else{
        console.log("first " + first);
        var $ = layui.jquery;
        var buildingID = getQueryString("buildingID");

        ajaxPagingResult($, "/house/groupbyfloor/list", {
            "pageIndex": pageIndex,
            "pageSize": pageSize,
            "buildingID": buildingID
        }, function (data) {
            callback(data);
        })
    }
}

var renderRoomGroupByFloorList=function (data) {
    var laypage = layui.laypage;
    layui.use(['laypage'], function () {
        laypage.render({
            elem: 'page' //注意，这里的 test1 是 ID，不用加 # 号
            , count: data.totalCount //数据总数，从服务端得到
            , limit: pageSize
            , last: '末页'
            , curr:pageIndex
            , first: '首页'
            , prev: '上一页'
            , next: '下一页'
            , jump: function (obj, first) {
                jumpRoomGroupByFloorList(obj,first,data);
            }
        });
    });
}

var jumpRoomGroupByFloorList=function (obj,first,data) {
    pageIndex = obj.curr;
    pageSize = obj.limit
    queryRoomGroupByFloorList(data,first, function (data) {
        $("#tbodyRoomList").empty();
        $("#theadRoomList").empty();
        if (data.data.length > 0) {

            //var users = [{ floor: '1层', room: [{'roomCode':'101','area':11}, {'roomCode':'102','area':12}] }, { floor: '2层', room:[{'roomCode':'201','area':21}]}];
            //$("#tmpl1").tmpl(users).appendTo('#tmpl');
            $("#tmpl1").tmpl(data.data).appendTo('#tbodyRoomList');

            console.log(111,data.data)


            var l=0;
            var tmpl3Data;
            $(data.data).each(function (index, item) {
                if(item.rooms.length>l){
                    tmpl3Data=item;
                    l=item.rooms.length;
                }
                //console.log("a",index,item.rooms.length);
            })
            //console.log(222,data.data[0])
            $("#tmpl3").tmpl(tmpl3Data).appendTo('#theadRoomList');
        } else {
            var notHtml = "<tr><th><input type='checkbox' lay-skin='primary' name='vehicle' /></th><th>楼层</th></tr>";
            $(notHtml).appendTo("#theadRoomList");
        }
        layui.use('form', function () {
            var form = layui.form;
            form.render("checkbox");
        });
        checkRoomGroupByFloorList(first,data);
    });
}

var checkRoomGroupByFloorList=function (first,data) {
    console.log("数量对比 " + (tempTotalCount - data.totalCount));
    if ((tempTotalCount - data.totalCount) == 0) {
        console.log("数量无变化 " + tempTotalCount + " " + data.totalCount);
    } else {
        if (first != true) {
            console.log("数量有变化 " + tempTotalCount + " " + data.totalCount);
            queryRoomGroupByFloorList(null,null, render);
        } else {
            console.log("数量有变化但第一次 " + tempTotalCount + " " + data.totalCount);
        }
        tempTotalCount = data.totalCount;
    }
}
