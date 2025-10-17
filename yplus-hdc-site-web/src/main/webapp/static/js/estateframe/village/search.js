var pageIndex=1;
var pageSize=20;
var tempTotalCount = -1;

$(function () {
    verifypermissions.verifyPagePermission("nav.hdc.estate.frame","无楼盘框架权限");
    searchAnjkCommunity(null, null, render);
    $("#btnSearch").click(function () {
        pageIndex = 1;
        searchAnjkCommunity(null, null, render);
    })
})




var render=function (data) {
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
            , limits:[20, 30, 40, 50]
            , layout:['count','limit','prev', 'page', 'next','skip']
            , jump: function (obj, first) {
                jump(obj,first,data);
            }
        });
    });
}


var searchAnjkCommunity= function (data, first, callback) {
    if(first===true){
        callback(data);
    }
    else{
        console.log("first " + first);
        var $ = layui.jquery;
        var name = $("#name").val();
        ajaxPagingResult($, "/common/searchanjkcommunity", {
            "name": name===""?null:name
        }, function (data) {
            callback(data);
        })
    }
}

var jump=function (obj,first,data) {
    pageIndex = obj.curr;
    pageSize = obj.limit
    searchAnjkCommunity(data,first, function (data) {
        $("#tdVillage").empty();
        if (data.data.length > 0) {
            $("#tdVillageTmpl").tmpl(data.data).appendTo("#tdVillage");
        } else {
            var notHtml = "<tr><td align='center' colspan=" + ($("#tdVillageTmpl").attr("length")) + ">暂无数据</td></tr>";
            $(notHtml).appendTo("#tdVillage");
        }
        check(first,data);
    });
}

var check=function (first,data) {
    console.log("数量对比 " + (tempTotalCount - data.totalCount));
    if ((tempTotalCount - data.totalCount) === 0) {
        console.log("数量无变化 " + tempTotalCount + " " + data.totalCount);
    } else {
        if (first !== true) {
            console.log("数量有变化 " + tempTotalCount + " " + data.totalCount);
            searchAnjkCommunity(null,null, render);
        } else {
            console.log("数量有变化但第一次 " + tempTotalCount + " " + data.totalCount);
        }
        tempTotalCount = data.totalCount;
    }
}



