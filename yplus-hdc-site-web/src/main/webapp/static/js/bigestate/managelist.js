var locationSelect2 = new LocationSelect2(true);

var newPagelist=function(obj) {
    if (obj == null) {
        obj = {}
    }
    var pl = new pagelist({
        "pkidname": "estateID",
        "tdHtmlName": "#tdCommunityInfo",
        "tdTmplName": "#tdCommunityInfoTmpl",
        "url": "/estateframe/info/list",
        "data": function () {
            var districtID = $("#selectDistrict").val();
            var cityID = $("#selectCity").val();
            var zoneID, gscopeID;
            zoneID = $("#selectZone").val();
            gscopeID = $("#selectGscope").val();
            var businessDistrictID = $("#selectWebDistrict").val();

            var selectShopDistrict = $("#selectShopDistrict").val();
            var selectShopZone = $("#selectShopZone").val();
            var selectOfficeDistrict = $("#selectOfficeDistrict").val();
            var selectOfficeZone = $("#selectOfficeZone").val();
            var communityName
            var detailAddress
            var certName

            var selectSearchStr = $('#selectSearchStr').val();
            if (selectSearchStr === "estateName") {
                communityName = v.estateName;//$("#communityNameSelect").val();
            }
            if (selectSearchStr === "detailAddress") {
                detailAddress = $("#communityName").val();
            }
            if (selectSearchStr === "certName") {
                certName = $("#communityName").val();
            }
            return {
                "pageSize": obj.pageSize,
                "districtID": districtID,
                "businessDistrictID": businessDistrictID,
                "zoneID": zoneID,
                "gscopeID": gscopeID,
                "shopDistrictID": selectShopDistrict,
                "shopZoneID": selectShopZone,
                "officeDistrictID": selectOfficeDistrict,
                "officeZoneID": selectOfficeZone,
                "estateName": communityName,
                "detailAddress": detailAddress,
                "certName": certName,
                "cityId": cityID,

                "isBigEstate": true
            }
        }(),
        "verifyCallback": function () {
            verifypermissions.verifyAPermission("hdc.estate-big.manager.edit", "无编辑权限");
            verifypermissions.verifyAPermission("nav.hdc.estate.frame", "无楼盘框架权限");
        }
    });
    pl.openCheckbox(false)
    return pl;
}

var pageCommunityInfoList;
$(function () {

    verifypermissions.verifyPagePermission("nav.hdc.estate-big.manager","无大盘权限");
    verifypermissions.verifyButtonPermission("hdc.estate-big.manager.add");
    verifypermissions.verifyButtonPermission("hdc.estate-big.manager.delete");
	//bindEstateName($("#communityNameSelect"),true,null,null,1,true);



	locationSelect2.bindCity(false,null,true,function () {
		pageCommunityInfoList=newPagelist()
		pageCommunityInfoList.queryWrap();
	});




	$("#btnSearch").click(function () {
		console.log("hahaha",v.estateName);
		pageCommunityInfoList=newPagelist(pageCommunityInfoList)
		pageCommunityInfoList.queryWrap();
	})


	$("#btnReset").click(function () {
		locationSelect2.clearSelectAll()

		//locationSelect.clearSelectAll();
		$("#communityName").val("");
		v.estateName="";
/*		$("#communityNameSelect").empty();
		$("#communityNameSelect").append('<option></option>');*/
/*		pageCommunityInfoList=newPagelist()
		pageCommunityInfoList.queryWrap();*/

		locationSelect2.bindCity(false,null,true,function () {
			pageCommunityInfoList=newPagelist()
			pageCommunityInfoList.queryWrap();
		});
	})

	$("#main-bottom-btns-del").click(function (e) {
		var checked = $(".layui-table .layui-form-checked").siblings("input.cbxChoose");
		cbxButtonAjax(e.target, checked, function (item) {
			return parseInt(item.attr("estateId"));
		}, function (ids, callback) {
			ajaxDataResult($,"/estateframe/delete",{ "ids": ids},function (data) {
				callback();

				pageCommunityInfoList=newPagelist(pageCommunityInfoList)
				pageCommunityInfoList.queryWrap(true);
			})
		})
	})

	$("#main-bottom-btns-export").click(function (e) {
		buttonAjax(e.target, function (callback) {
			var pageCommunityInfoListExport=newPagelist()
			pageCommunityInfoListExport.queryWrap2({
				"pageIndex":1,
				"pageSize":10000,
				"callback":function (data,jumpCallback) {
					console.log(data.data)
					data.data.unshift({estateID: '大盘ID',estateName: '大盘名称', districtName: '城区', businessZoneName: '地理片区', detailAddress: '大盘地址'});
					// 2. 如果需要调整顺序，请执行梳理函数
					var data = LAY_EXCEL.filterExportData(data.data, [
						'estateID',
						'estateName',
						'districtName',
						'businessZoneName',
						'detailAddress',
					]);

					LAY_EXCEL.exportExcel( {
						sheet1: data
					}, '大盘导出.xlsx', 'xlsx')
					callback();
				}
			})
		})
	})
	

	layui.use('form', function(){
		var form = layui.form;
		locationSelect2.listen()

		form.on("select(selectSearchStr)", function (data) {
			var name = $(data.elem).find('option:selected').text()
			$('#communityName').attr("placeholder","请输入"+ name)

			if(name==="大盘名"){
				$('#communityName').css("display","none");
				$('#communityNameDiv').css("display","block");
			}
			else{
				$('#communityName').css("display","block");
				$('#communityNameDiv').css("display","none");
			}
		});


/*		form.on('checkbox(cbxChooseAll)', function (data) {
			var child = $(data.elem).parents('table').find('tbody input[type="checkbox"]');
			child.each(function (index, item) {
				item.checked = data.elem.checked;
			});
			form.render('checkbox');
		});*/
	});
})










		