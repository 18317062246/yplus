<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>楼盘详情</title>
    <jsp:include page="../include/headNew.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estatemanage/estateDetail.css" />
    <script type="text/javascript" charset="utf-8" src="/static/ueditor/ueditor.config.js"></script>
    <script type="text/javascript" charset="utf-8" src="/static/ueditor/ueditor.all.js"></script>
    <script type="text/javascript" charset="utf-8" src="/static/ueditor/lang/zh-cn/zh-cn.js"></script>
</head>
<style>
    [v-cloak] {
        display: none;
    }
</style>

<body>
<div id="estateDetail" v-cloak>
    <el-container>
        <c:if test="${ inCentaSpace != '1' }">
            <jsp:include page="../include/header.jsp"/>
        </c:if>
        <el-container class="el-container">
            <c:if test="${ inCentaSpace != '1' }">
                <jsp:include page="../include/aside.jsp"/>
            </c:if>
            <el-container v-loading="serchDetailLoading">
                <el-main class="app-main">
                    <div>
                        <div class="app-main-head" style="height: 80px">
                            <el-row type="flex">
                                <el-col :span="4">
                                    <div style="font-size: 16px;font-weight: bold;"><p>{{ estateFrom.estateName }}</p></div>
                                </el-col>
                                <el-col :span="4">
                                    <div style="font-size: 12px;font-weight: bold;margin-top: 18px;">
                                        <p>【{{ estateFrom.certName }}】
                                            <i class="el-icon-lock" v-if="estateFrom.isEstateImgLock" style="text-align: center;width: 21px;height: 17px;background-color: #FCBA70;border-radius: 4px"></i>
                                        </p>
                                    </div>
                                </el-col>
                            </el-row>
                            <el-row type="flex" style="font-size: 12px;color: #999999;">
                                <el-col :span="10">
                                    {{ estateFrom.businessDistrictName }}-{{ estateFrom.zoneName }}/{{ estateFrom.detailAddress }}
                                </el-col>
                                <el-col :span="6">
                                    楼盘编号：{{ estateFrom.estateCode }}
                                </el-col>
                            </el-row>
                        </div>
                        <div class="middle">
                            <div class="sampleImg" :style="{height:sampleImgHeight}">
                                <img :src="estateFrom.defaultImg.imgPath">
                            </div>
                            <div ref="middleDiv">
                                <div class="middle-font">
                                    <div class="middle-one">
                                        <div>楼盘产证名：{{ estateFrom.certName }}</div>
                                        <div>首字母缩写：{{ estateFrom.estateNameFirstPY }}</div>
                                        <div>总户数：{{ estateFrom.houseNum }}</div>
                                        <div>房号规则：{{ estateFrom.roomNoRuleName }}</div>
                                        <div>行家对应：
                                            <span style="margin-right: 15px"
                                                  v-for="(item,index) in estateFrom.estatePeerCompanyEstates"
                                                  :key="index"
                                                  v-if="item.enumDescription=='行家楼盘'">
                                              {{item.peerEstate}}
                                        </span>
                                        </div>
                                    </div>
                                    <div class="middle-two">
                                        <div>官网名称：{{ estateFrom.estateWebName }}</div>
                                        <div>板块：{{ estateFrom.gscopeName }}</div>
                                        <div>宗地号：{{ estateFrom.landNumber }}</div>
                                        <div>竣工年代：{{ estateFrom.completedYear }}</div>
                                    </div>
                                    <div class="middle-three">
                                        <div>官网城区：{{ estateFrom.districtName}}</div>
                                        <div>所属大盘：
                                            <span style="margin-right: 15px"
                                                  v-for="(item,index) in estateFrom.subEstateInfo"
                                                  :key="index">
                                              {{item.estateName}}
                                        </span>
                                        </div>
                                        <div>物业用途：{{ estateFrom.propertyUsagesStr }}</div>
                                        <div>指导均价：{{ estateFrom.avgPrice }} 元/平</div>
                                    </div>
                                </div>
                                <div class="line"></div>
                                <div class="middle-bottom">
                                    <div class="title-one">端口房源对应名称</div>
                                    <div class="title-two">
                                    <span style="margin-right: 15px"
                                          v-for="(item,index) in estateFrom.estatePeerCompanyEstates"
                                          :key="index"
                                          v-if="item.enumDescription=='端口配置'">
                                        {{item.itemName}}：  {{item.peerEstate}}
                                    </span>
                                    </div>
                                    <div>
                                        <el-tag style="margin-left: 10px" :type="estateFrom.showInWeb ? 'warning' : 'info'">官网显示</el-tag>
                                        <el-tag style="margin-left: 10px" :type="estateFrom.isOnlyRent ? 'warning' : 'info'">只租不售</el-tag>
                                        <el-tag style="margin-left: 10px" :type="estateFrom.isEstateImgLock ? 'warning' : 'info'">小区图锁定</el-tag>
                                        <el-tag style="margin-left: 10px" :type="estateFrom.isLock ? 'warning' : 'info'">清洗后锁定</el-tag>
                                        <el-tag style="margin-left: 10px" :type="estateFrom.isHouseTypeImgLock ? 'warning' : 'info'">户型图锁定</el-tag>
                                        <el-tag style="margin-left: 10px" :type="estateFrom.isMainEstate ? 'warning' : 'info'">主营楼盘</el-tag>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="app-main-middle">
                            <el-tabs v-model="activeName" @tab-click="handleClick">
                                <el-tab-pane label="概况信息" name="gkxx">
                                    <el-row style="margin-bottom: 10px">
                                        <el-col :span="24" :push="20">
                                            <el-button type="danger"
                                                       v-if="!isEstateFromGKXXDisabled"
                                                       size="mini"
                                                       @click="saveEstateGKXX(estateFrom)"
                                                       :disabled="isGKXXDisabled">保存</el-button>
                                            <el-button @click="cancelEditEstate(1)" v-if="!isEstateFromGKXXDisabled" size="mini">取消</el-button>
                                            <el-button v-show="verifyPermissions['hdc.estate.manager.information.edit']||verifyPermissions['hdc.estate.manager.overview.edit']||verifyPermissions['hdc.estate.manager.assorted.edit']" type="danger" size="mini" @click="editEstate(1)" v-else>编辑</el-button>
                                        </el-col>
                                    </el-row>
                                    <el-form :model="estateFrom"
                                             :rules="gkxxCheck"
                                             hide-required-asterisk
                                             :disabled="isEstateFromGKXXDisabled"
                                             ref="estateGkxxFromRef"
                                             label-width="auto">
                                        <el-row v-if="verifyPermissions['hdc.estate.manager.information.edit']||(!verifyPermissions['hdc.estate.manager.information.edit']&&!verifyPermissions['hdc.estate.manager.overview.edit']&&!verifyPermissions['hdc.estate.manager.assorted.edit'])" :gutter="20">
                                            <el-col :span="6">
                                                <el-form-item prop="architectureType" :show-message="false">
                                                    <span slot="label">
                                                        建筑类型<span style="color: red;">(必填):</span>
                                                    </span>
                                                    <el-select v-model="estateFrom.architectureType" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="item in architectureTypes"
                                                                :key="item.itemID"
                                                                :label="item.itemName"
                                                                :value="item.itemID">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item label="建筑结构:">
                                                    <el-select v-model="estateFrom.architecturalStructure" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="item in architecturalStructures"
                                                                :key="item.itemID"
                                                                :label="item.itemName"
                                                                :value="item.itemID">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item label="建筑面积:">
                                                    <el-input type="number" min="0" v-model="estateFrom.buildingArea">
                                                        <template slot="append">平</template>
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item label="占地面积:">
                                                    <el-input type="number" min="0" v-model="estateFrom.coverArea">
                                                        <template slot="append">平</template>
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                        <el-row v-if="verifyPermissions['hdc.estate.manager.information.edit']||(!verifyPermissions['hdc.estate.manager.information.edit']&&!verifyPermissions['hdc.estate.manager.overview.edit']&&!verifyPermissions['hdc.estate.manager.assorted.edit'])"  :gutter="20">
                                            <el-col :span="6">
                                                <el-form-item prop="propertyRightYears" :show-message="false">
                                                     <span slot="label">
                                                        产权年限<span style="color: red;">(必填):</span>
                                                     </span>
                                                    <el-select v-model="estateFrom.propertyRightYears" clearable placeholder="请选择">
                                                        <el-option label=10 value=10></el-option>
                                                        <el-option label=15 value=15></el-option>
                                                        <el-option label=20 value=20></el-option>
                                                        <el-option label=40 value=40></el-option>
                                                        <el-option label=50 value=50></el-option>
                                                        <el-option label=70 value=70></el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item prop="propertyRight" :show-message="false">
                                                     <span slot="label">
                                                        产权性质<span style="color: red;">(必填):</span>
                                                     </span>
                                                    <el-select v-model="estateFrom.propertyRight" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="item in propertyRights"
                                                                :key="item.itemID"
                                                                :label="item.itemName"
                                                                :value="item.itemID">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item label="车位数量:">
                                                    <el-input v-model="estateFrom.parkingSpace" placeholder="请输入内容"></el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item label="停车费:">
                                                    <el-input v-model="estateFrom.parkingFeeDesc" placeholder="请输入内容">
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                        <el-row v-if="verifyPermissions['hdc.estate.manager.information.edit']||(!verifyPermissions['hdc.estate.manager.information.edit']&&!verifyPermissions['hdc.estate.manager.overview.edit']&&!verifyPermissions['hdc.estate.manager.assorted.edit'])"  :gutter="20">
                                            <el-col :span="6">
                                                <el-form-item label="房企名称:">
                                                    <el-input v-model="estateFrom.developer" placeholder="请输入内容"></el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item prop="greeningRate" :show-message="false">
                                                    <span slot="label">
                                                        绿化率<span style="color: red;">(必填):</span>
                                                    </span>
                                                    <el-input type="number" min="0" v-model="estateFrom.greeningRate" placeholder="请输入内容">
                                                        <template slot="append">%</template>
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item prop="floorRate" :show-message="false">
                                                    <span slot="label">
                                                        容积率<span style="color: red;">(必填):</span>
                                                    </span>
                                                    <el-input type="number" min="0" v-model="estateFrom.floorRate" placeholder="请输入内容">
                                                        <template slot="append">%</template>
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item label="经度:" prop="longitudes">
                                                    <el-input type="number" min="0" v-model="estateFrom.longitudes" placeholder="请输入内容"></el-input>
                                                    <el-link type="primary" target="_blank" href="http://api.map.baidu.com/lbsapi/getpoint/index.html">获取百度坐标</el-link>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                        <el-row v-if="verifyPermissions['hdc.estate.manager.information.edit']||(!verifyPermissions['hdc.estate.manager.information.edit']&&!verifyPermissions['hdc.estate.manager.overview.edit']&&!verifyPermissions['hdc.estate.manager.assorted.edit'])"  :gutter="20">
                                            <el-col :span="6">
                                                <el-form-item prop="propertyCompany" :show-message="false">
                                                    <span slot="label">
                                                        物业公司<span style="color: red;">(必填):</span>
                                                    </span>
                                                    <el-input v-model="estateFrom.propertyCompany" placeholder="请输入内容"></el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item label="物业电话:">
                                                    <el-input v-model="estateFrom.propertyCompanyTel" placeholder="请输入内容"></el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item prop="propertyManagementFeeDesc" :show-message="false">
                                                    <span slot="label">
                                                        管理费<span style="color: red;">(必填):</span>
                                                    </span>
                                                    <el-input type="number" min="0" v-model="estateFrom.propertyManagementFeeDesc" placeholder="请输入内容">
                                                        <template slot="append">元/m²/月</template>
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item label="纬度:" prop="latitudes">
                                                    <el-input type="number" min="0" v-model="estateFrom.latitudes" placeholder="请输入内容"></el-input>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                        <el-row v-if="verifyPermissions['hdc.estate.manager.information.edit']||(!verifyPermissions['hdc.estate.manager.information.edit']&&!verifyPermissions['hdc.estate.manager.overview.edit']&&!verifyPermissions['hdc.estate.manager.assorted.edit'])"  :gutter="20">
                                            <el-col :span="6">
                                                <el-form-item label="供暖类型:">
                                                    <el-select v-model="estateFrom.heatingType" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="item in heatingTypes"
                                                                :key="item.itemID"
                                                                :label="item.itemName"
                                                                :value="item.itemID">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item prop="waterType" :show-message="false">
                                                    <span slot="label">
                                                        用水类型<span style="color: red;">(必填):</span>
                                                    </span>
                                                    <el-select v-model="estateFrom.waterType" clearable placeholder="请选择">
                                                        <el-option label="民水" value="民水"></el-option>
                                                        <el-option label="商水" value="商水"></el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item prop="electricityType" :show-message="false">
                                                    <span slot="label">
                                                        用电类型<span style="color: red;">(必填):</span>
                                                    </span>
                                                    <el-select v-model="estateFrom.electricityType" clearable placeholder="请选择">
                                                        <el-option label="民电" value="民电"></el-option>
                                                        <el-option label="商电" value="商电"></el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item label="燃气:">
                                                    <el-select v-model="estateFrom.gasType" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="item in gasTypes"
                                                                :key="item.itemID"
                                                                :label="item.itemName"
                                                                :value="item.itemName">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                        <el-row v-if="verifyPermissions['hdc.estate.manager.information.edit']||(!verifyPermissions['hdc.estate.manager.information.edit']&&!verifyPermissions['hdc.estate.manager.overview.edit']&&!verifyPermissions['hdc.estate.manager.assorted.edit'])"  :gutter="20">
                                            <el-col :span="12">
                                                <el-form-item label="产证地址:">
                                                    <el-input
                                                            type="textarea"
                                                            autosize
                                                            placeholder="请输入内容"
                                                            v-model="estateFrom.certAddress">
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item prop="buildingNumber"  >
                                                    <span slot="label">
                                                        规划栋座数<%--<span style="color: red;">(必填):</span>--%>
                                                    </span>
                                                    <el-input type="number"  v-model="estateFrom.buildingNumber" placeholder="请输入内容"></el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="6">
                                                <el-form-item  prop="propertyNumber" >
                                                    <span slot="label">
                                                        规划总户数<%--<span style="color: red;">(必填):</span>--%>
                                                    </span>
                                                    <el-input type="number" min="0"  v-model="estateFrom.propertyNumber" placeholder="请输入内容"></el-input>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>


                                        <el-row v-show="verifyPermissions['hdc.estate.manager.information.edit']||verifyPermissions['hdc.estate.manager.overview.edit']||(!verifyPermissions['hdc.estate.manager.information.edit']&&!verifyPermissions['hdc.estate.manager.overview.edit']&&!verifyPermissions['hdc.estate.manager.assorted.edit'])">
                                            <el-col :span="20">
                                                <el-form-item label="楼盘概况:">
                                                    <el-input
                                                            @input="handleInput(1)"
                                                            type="textarea"
                                                            :rows="4"
                                                            maxlength="200"
                                                            placeholder="请输入内容"
                                                            show-word-limit
                                                            v-model="estateFrom.estateDESC">
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                        <el-row v-show="verifyPermissions['hdc.estate.manager.information.edit']||verifyPermissions['hdc.estate.manager.assorted.edit']||(!verifyPermissions['hdc.estate.manager.information.edit']&&!verifyPermissions['hdc.estate.manager.overview.edit']&&!verifyPermissions['hdc.estate.manager.assorted.edit'])">
                                            <el-col :span="20">
                                                <el-form-item label="周边配套:">
                                                    <el-input
                                                            @input="handleInput(2)"
                                                            type="textarea"
                                                            :rows="4"
                                                            maxlength="200"
                                                            placeholder="请输入内容"
                                                            show-word-limit
                                                            v-model="estateFrom.aroundDESC">
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                    </el-form>
                                </el-tab-pane>
                                <el-tab-pane label="基础设施" name="jcss" >
                                    <el-row>
                                        <el-col :span="24" :push="20">
                                            <el-button type="danger"
                                                       v-if="!isEstateFromJCSSDisabled"
                                                       size="mini"
                                                       @click="saveEstateJJSS(estateFrom)"
                                                       :disabled="isJJSSDisabled">保存</el-button>
                                            <el-button @click="cancelEditEstate(2)" v-if="!isEstateFromJCSSDisabled" size="mini">取消</el-button>
                                            <el-button v-show="verifyPermissions['hdc.estate.manager.infrastructure.edit']" type="danger" size="mini" @click="editEstate(2)" v-else>编辑</el-button>
                                        </el-col>
                                    </el-row>
                                    <el-form :model="estateFrom"
                                             hide-required-asterisk
                                             :rules="estateBaseRules"
                                             :disabled="isEstateFromJCSSDisabled"
                                             ref="estateBaseFromRef"
                                             label-width="auto">
                                        <el-row :gutter="20">
                                            <el-col :span="5">
                                                <el-form-item label="物业等级:">
                                                    <el-select v-model="estateFrom.uplinkInfo.propertyLevel" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="item in propertyLevels"
                                                                :key="item.itemID"
                                                                :label="item.itemName"
                                                                :value="item.itemID">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="5">
                                                <el-form-item prop="landUsage" :show-message="false">
                                                    <span slot="label">
                                                        土地用途<span style="color: red;">(必填):</span>
                                                    </span>
                                                    <el-select v-model="estateFrom.landUsage" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="item in landUsageOptions"
                                                                :key="item.itemID"
                                                                :label="item.itemName"
                                                                :value="item.itemID">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="5">
                                                <el-form-item label="电梯品牌:">
                                                    <el-input v-model="estateFrom.uplinkInfo.elevatorBrand" placeholder="请输入内容"></el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="5">
                                                <el-form-item label="电梯数量:" prop="elevatorNumber">
                                                    <el-input v-model="estateFrom.elevatorNumber" placeholder="请输入内容"></el-input>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                        <el-row :gutter="20">
                                            <el-col :span="5">
                                                <el-form-item label="网络:">
                                                    <el-select v-model="estateFrom.uplinkInfo.networkArray" multiple clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="item in networks"
                                                                :key="item.itemID"
                                                                :label="item.itemName"
                                                                :value="item.itemName">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="5">
                                                <el-form-item label="外墙:">
                                                    <el-select v-model="estateFrom.uplinkInfo.wallOut" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="item in wallOuts"
                                                                :key="item.itemID"
                                                                :label="item.itemName"
                                                                :value="item.itemName">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="5">
                                                <el-form-item label="空调类型:">
                                                    <el-select v-model="estateFrom.uplinkInfo.airConditioningType" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="item in airConditioningTypes"
                                                                :key="item.itemID"
                                                                :label="item.itemName"
                                                                :value="item.itemID">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="7">
                                                <el-form-item label="空调计费方式:">
                                                    <div  style="display: flex">
                                                        <el-select v-model="estateFrom.uplinkInfo.airFeeType" clearable placeholder="请选择" style="width: 40%;margin-right: 5px">
                                                            <el-option
                                                                    v-for="item in airFeeTypeOptions"
                                                                    :key="item.itemID"
                                                                    :label="item.itemName"
                                                                    :value="item.itemID">
                                                            </el-option>
                                                        </el-select>
                                                        <el-input type="number" min="0" v-model="estateFrom.uplinkInfo.airFeeDesc" style="width: 60%">
                                                            <template slot="append">元/度</template>
                                                        </el-input>
                                                    </div>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                        <el-row :gutter="20">
                                            <el-col :span="5">
                                                <el-form-item label="空调开放时间:">
                                                    <el-input v-model="estateFrom.uplinkInfo.airConditioningOpenTime" placeholder="请输入内容">
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="5">
                                                <el-form-item label="可注册公司:">
                                                    <el-select v-model="estateFrom.uplinkInfo.isRegisterCompany" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="item in isRegisterCompanyOptions"
                                                                :key="item.value"
                                                                :label="item.label"
                                                                :value="item.value">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="5">
                                                <el-form-item label="商业总层:">
                                                    <el-input type="number" min="0" v-model="estateFrom.uplinkInfo.businessFloorAll" placeholder="请输入内容">
                                                        <template slot="append">层</template>
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                            <el-col :span="5">
                                                <el-form-item label="标准层高:">
                                                    <el-input type="number" min="0" v-model="estateFrom.uplinkInfo.floorHight" placeholder="请输入内容">
                                                        <template slot="append">米</template>
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                        <el-row :gutter="20">
                                            <el-col :span="5">
                                                <el-form-item label="标准层面积:">
                                                    <el-input type="number" min="0" v-model="estateFrom.uplinkInfo.floorArea" placeholder="请输入内容">
                                                        <template slot="append">平</template>
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                        <el-row>
                                            <el-col :span="20">
                                                <el-form-item label="备注:">
                                                    <el-input
                                                            type="textarea"
                                                            :rows="4"
                                                            show-word-limit
                                                            maxlength="200"
                                                            placeholder="请输入内容"
                                                            v-model="estateFrom.aroundFacilitie">
                                                    </el-input>
                                                </el-form-item>
                                            </el-col>
                                        </el-row>
                                    </el-form>
                                </el-tab-pane>
                                <el-tab-pane label="栋座信息" name="dzxx">
                                    <el-table :data="tableBuildingData" stripe style="width: 100%" size="mini">
                                        <el-table-column prop="buildingName" label="栋座名称">
                                            <template slot-scope="scope">
                                                <el-button :disabled=!verifyPermissions['hdc.estate.manager.info-building.edit']
                                                           type="text"
                                                           size="mini"
                                                           @click="editBuildingInfo(scope.row.buildingID)">
                                                    {{scope.row.buildingName}}
                                                </el-button>
                                            </template>
                                        </el-table-column>
                                        <el-table-column prop="propertyUsagesStr" label="物业用途"></el-table-column>
                                        <el-table-column prop="totalFloors" label="总层数">
                                            <template slot-scope="scope">
                                                <el-button :disabled=!verifyPermissions['hdc.estate.manager.info-building.edit']
                                                           type="text"
                                                           size="mini"
                                                           @click="searchBuildingFloor(scope.row.buildingID,scope.row.buildingName)">
                                                    {{scope.row.totalFloors}}
                                                </el-button>
                                            </template>
                                        </el-table-column>
                                        <el-table-column label="梯/户">
                                            <template slot-scope="scope">
                                                {{scope.row.elevatorNumber}} 梯 {{scope.row.elevatorRoomNumber}} 户
                                            </template>
                                        </el-table-column>
                                        <el-table-column prop="denyAdd" label="禁增" :formatter="denyAddFormat"></el-table-column>
                                        <el-table-column prop="denyDelete" label="禁删" :formatter="denyDeleteFormat"></el-table-column>
                                        <el-table-column prop="completeYear" label="竣工年代"></el-table-column>
                                        <el-table-column prop="stairTypeName" label="楼梯类型"></el-table-column>
                                        <el-table-column prop="airConditioningOpenTimeStr" label="空调开放时间"></el-table-column>
                                        <el-table-column prop="airFeeDescStr" label="空调加班费"></el-table-column>
                                        <el-table-column prop="roomNumber" label="房间"></el-table-column>
                                        <el-table-column prop="schoolNameStr" label="对口学校"></el-table-column>
                                    </el-table>
                                    <el-footer style="text-align: center;margin-top: 10px">
                                        <!-- 分页 -->
                                        <el-pagination
                                                background
                                                @size-change="handleSizeBuildingChange"
                                                @current-change="handleCurrentBuildingChange"
                                                :current-page="currentPage"
                                                :page-sizes="[5, 10]"
                                                :page-size="pageSize"
                                                layout="total, sizes, prev, pager, next, slot"
                                                :total="buildingPoTotal">
                                            <span class="el-pagination__jump">前往
                                                <div class="el-input el-pagination__editor is-in-pagination">
                                                    <input type="number" v-model.number="toCurrentPage" class="el-input__inner">
                                                </div>页
                                            </span>
                                            <el-button  size="mini" type="primary" plain  @click="handleCurrentBuildingChange(toCurrentPage)">确定</el-button>
                                        </el-pagination>
                                    </el-footer>
                                </el-tab-pane>
                                <el-tab-pane label="周边配套" name="zbpt">
                                    <iframe :src="'https://sz.centanet.com/common/map/?lat=' + estateFrom.latitudes + '&lng=' + estateFrom.longitudes + '&estatename=' + estateFrom.estateName "
                                            width="1170" height="560" loading="lazy" >
                                    </iframe>
                                </el-tab-pane>
                                <el-tab-pane label="学校信息" name="school">
                                   <%-- <user-list v-if="activeName === 'school'" />--%>
                                    <el-button v-show="verifyPermissions['hdc.estate.manager.info-school.edit']"
                                               type="danger"
                                               size="mini"
                                               @click="estateSchoolVisible = true">新增对口学校</el-button>
<%--                                    <el-descriptions v-for="school in schoolData" :key="school.schoolID" :title=school.schoolTypeName direction="vertical" :column="8" border size="mini" style="margin-top: 15px">
                                        <el-descriptions-item label="学校名称">{{ school.schoolName }}</el-descriptions-item>
                                        <el-descriptions-item label="学校等级">{{ school.schoolGradeName }}</el-descriptions-item>
                                        <el-descriptions-item label="公/私">{{ school.schoolPropertyName }}</el-descriptions-item>
                                        <el-descriptions-item label="特色标签">{{ school.featureLabel }}</el-descriptions-item>
                                        <el-descriptions-item label="入学积分">{{ school.enrollmentScore }}</el-descriptions-item>
                                        <el-descriptions-item label="招生简章">
                                            <el-button type="text" size="mini" @click="seeEstateSchool(school.schoolID, school.schoolName)">查看</el-button>
                                        </el-descriptions-item>
                                        <el-descriptions-item label="学校地址">{{ school.schoolAddress }}</el-descriptions-item>
                                        <el-descriptions-item label="操作">
                                            <el-button type="text" size="mini"
                                                       :disabled=!verifyPermissions['hdc.estate.manager.info-school.edit']
                                                       @click="deleteEstateSchool(school.schoolID)">删除</el-button>
                                        </el-descriptions-item>
                                    </el-descriptions>--%>
                                       <div v-for="(school,index) in schoolData" :key="index"></div>

                                       <div v-for="(schoolData, key, index) in schoolDataGroup" style="margin-top: 15px">
                                           <div class="el-descriptions__header"><div class="el-descriptions__title">{{key}}</div><div class="el-descriptions__extra"></div></div>
                                           <el-table :data="schoolData" border style="width: 100%" :header-cell-style="{background:'#DDDDDD'}">
                                               <el-table-column prop="schoolName" label="学校名称" ></el-table-column>
                                               <el-table-column prop="schoolGradeName" label="学校等级"></el-table-column>
                                               <el-table-column prop="schoolPropertyName" label="公/私" ></el-table-column>
                                               <el-table-column prop="featureLabel" label="特色标签" ></el-table-column>
                                               <el-table-column prop="enrollmentScore" label="入学积分" ></el-table-column>
                                               <el-table-column   label="招生简章" >
                                                   <template slot-scope="scope">
                                                       <el-button type="text" size="mini" @click="seeEstateSchool(scope.row.schoolID, scope.row.schoolName)">查看</el-button>
                                                   </template>
                                               </el-table-column>
                                               <el-table-column prop="schoolAddress" label="学校地址" ></el-table-column>
                                               <el-table-column   label="操作" width="180">
                                                   <template slot-scope="scope">
                                                       <el-button type="text" size="mini"
                                                                  :disabled=!verifyPermissions['hdc.estate.manager.info-school.edit']
                                                                  @click="deleteEstateSchool(scope.row.schoolID)">删除</el-button>
                                                   </template>
                                               </el-table-column>
                                           </el-table>
                                       </div>
                                </el-tab-pane>
                                <el-tab-pane label="地铁线路" name="dtxl">
                                    <el-row>
                                        <el-col :span="24" :push="20">
                                            <el-button type="danger" v-if="!isEstateFromDTXLDisabled" size="mini" @click="saveEstateDTXL(estateFrom)" :disabled="isDTXLDisabled">保存</el-button>
                                            <el-button @click="cancelEditEstate(3)" v-if="!isEstateFromDTXLDisabled" size="mini">取消</el-button>
                                            <el-button v-show="verifyPermissions['hdc.estate.manager.info-subway.edit']" type="danger" size="mini" @click="editEstate(3)" v-else>编辑</el-button>
                                        </el-col>
                                    </el-row>
                                    <el-form :model="item" :disabled="isEstateFromDTXLDisabled" :inline="true" v-for="(item,index) in estateFrom.estateStations" :key="index">
                                        <el-row type="flex">
                                            <el-col>
                                                <el-form-item label="线路:">
                                                    <el-select v-model="item.lineID" clearable placeholder="请选择"
                                                               @change="searchStationType(item)">
                                                        <el-option
                                                                v-for="line in lineOptions"
                                                                :key="line.lineID"
                                                                :label="line.lineName"
                                                                :value="line.lineID">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                                <el-form-item label="站点:">
                                                    <el-select v-if="item.stationOptions.length > 0" v-model="item.stationID" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="station in item.stationOptions"
                                                                :key="station.stationID"
                                                                :label="station.stationName"
                                                                :value="station.stationID">
                                                        </el-option>
                                                    </el-select>
                                                    <el-select v-else v-model="item.stationID" clearable placeholder="请选择">
                                                        <el-option
                                                                v-for="station in stationOptions"
                                                                :key="station.stationID"
                                                                :label="station.stationName"
                                                                :value="station.stationID">
                                                        </el-option>
                                                    </el-select>
                                                </el-form-item>
                                                <el-button v-if="index == 0" @click="addEstateStationItem()" size="mini" type="danger" icon="el-icon-plus" circle></el-button>
                                                <el-button v-if="index > 0" @click.prevent="removeEstateStationItem(item)" size="mini" type="danger" icon="el-icon-delete" circle></el-button>
                                            </el-col>
                                        </el-row>
                                    </el-form>
                                </el-tab-pane>
                                <el-tab-pane label="楼盘图片" name="lptp">
                                    <el-row type="flex" :gutter="20">
                                        <el-col :span="16">
                                                <el-radio-group v-model="radioEstateImage"
                                                                size="mini"
                                                                :disabled="isEstateFromLPTPDisabled==false"
                                                                @change="radioEstateImageChange(radioEstateImage)">
                                                    <el-radio-button label="小区图"></el-radio-button>
                                                    <el-radio-button label="大厦图"></el-radio-button>
                                                    <el-radio-button label="户型图"></el-radio-button>
                                                    <el-radio-button label="平层图"></el-radio-button>
                                                </el-radio-group>
                                        </el-col>
                                        <el-col :span="8" :push="3">
                                            <el-button v-show="verifyPermissions['hdc.estate.manager.images.edit']"
                                                       type="danger"
                                                       size="mini"
                                                       @click="downLoadZip">下载</el-button>
                                            <div style="display: inline-block;">
                                                <el-upload
                                                        :disabled="isAddLPTPDisabled"
                                                        v-show="verifyPermissions['hdc.estate.manager.images.edit']"
                                                        action
                                                        class="upload-file"
                                                        multiple
                                                        ref="uploadImage"
                                                        accept="image/jpeg,image/jpg,image/png"
                                                        :http-request="uploadImageType == 1 ? httpImageRequest : httpEstateImageRequest"
                                                        :before-upload="beforeImgUpload"
                                                        :file-list="imageFileList"
                                                        :show-file-list="false">
                                                    <el-button v-loading.fullscreen.lock="isShowJinDuTiaoImage"
                                                               element-loading-text="图片上传中"
                                                               type="danger"
                                                               :disabled="isAddLPTPDisabled"
                                                               size="mini"
                                                               @click="addUploadImage">{{isShowJinDuTiaoImage==true?'上传中':'新增'}}</el-button>
                                                </el-upload>
                                            </div>
                                            <el-button v-show="verifyPermissions['hdc.estate.manager.images.edit']"
                                                       type="danger"
                                                       size="mini"
                                                       :disabled="isEditLPTPDisabled"
                                                       @click="editEstate(4)">编辑</el-button>
                                        </el-col>
                                    </el-row>
                                    <el-form :disabled="isEstateFromLPTPDisabled">
                                        <el-row class="indexListBoxRow">
                                            <el-col class="indexList_box"
                                                    v-for="(item,index) in estateImages"
                                                    :key="item.estateImgID"
                                                    :class="{ lastLine: (index + 1) % 5 == 0 }">
                                                <div>
                                                    <div style="position: relative">
                                                        <img class="up_shadow" v-if="item.isDefault" src="/static/img/cover.png"/>
                                                        <el-button type="text"
                                                                   @click.prevent="removeEstateImageItem(item)"
                                                                   class="up_delete"
                                                                   icon="el-icon-circle-close"></el-button>
                                                        <el-image style="width: 100%; height: 180px"
                                                                  :src="item.imgPath"
                                                                  :preview-src-list="srcList">
                                                        </el-image>
                                                    </div>
                                                    <el-form-item v-if="item.imgType == estateImgTypeID">
                                                        <span slot="label">
                                                        <span style="color: red;">(必填):</span>
                                                        </span>
                                                        <el-select v-if="item.imgType == estateImgTypeID"
                                                                   style="width: 75%;margin-top: 5px"
                                                                   v-model="item.imgSubType"
                                                                   clearable
                                                                   placeholder="请选择小区图类型">
                                                            <el-option
                                                                    v-for="item in estateImgTypeOptions"
                                                                    :key="item.itemID"
                                                                    :label="item.itemName"
                                                                    :value="item.itemID">
                                                            </el-option>
                                                        </el-select>
                                                    </el-form-item>
                                                    <el-form-item v-if="item.imgType == officeImgTypeID">
                                                        <span slot="label">
                                                        <span style="color: red;">(必填):</span>
                                                        </span>
                                                        <el-select v-if="item.imgType == officeImgTypeID"
                                                                   style="width: 75%;margin-top: 5px"
                                                                   v-model="item.imgSubType"
                                                                   clearable
                                                                   placeholder="请选择大厦图类型">
                                                            <el-option
                                                                    v-for="item in officeImgTypeOptions"
                                                                    :key="item.itemID"
                                                                    :label="item.itemName"
                                                                    :value="item.itemID">
                                                            </el-option>
                                                        </el-select>
                                                    </el-form-item>
                                                    <el-input
                                                            v-if="item.imgType == estateImgTypeID || item.imgType == officeImgTypeID"
                                                            style="width: 100%;margin-top: 5px"
                                                            type="textarea"
                                                            placeholder="请输入图片描述"
                                                            v-model="item.imgDesc"
                                                            maxlength="50"
                                                            show-word-limit>
                                                    </el-input>
                                                    <div style="display: flex;margin-top: 5px">
                                                        <el-select v-if="uploadImageType == 1"
                                                                   style="width: 50%"
                                                                   v-model="item.roomNumber"
                                                                   clearable placeholder="请选择室">
                                                            <el-option
                                                                    v-for="item in roomNumbers"
                                                                    :key="item.value"
                                                                    :label="item.label"
                                                                    :value="item.value">
                                                            </el-option>
                                                        </el-select>
                                                        <el-select
                                                                v-if="uploadImageType == 1"
                                                                style="width: 50%"
                                                                v-model="item.hallNumber"
                                                                clearable placeholder="请选择厅">
                                                            <el-option
                                                                    v-for="item in hallNumbers"
                                                                    :key="item.value"
                                                                    :label="item.label"
                                                                    :value="item.value">
                                                            </el-option>
                                                        </el-select>
                                                    </div>
                                                    <div style="display: flex;margin: 5px 0 5px 0">
                                                        <el-select v-if="uploadImageType == 1"
                                                                   style="width: 50%"
                                                                   v-model="item.toiletNumber"
                                                                   clearable placeholder="请选择卫">
                                                            <el-option
                                                                    v-for="item in toiletNumbers"
                                                                    :key="item.value"
                                                                    :label="item.label"
                                                                    :value="item.value">
                                                            </el-option>
                                                        </el-select>
                                                        <el-select v-if="uploadImageType == 1"
                                                                   style="width: 50%"
                                                                   v-model="item.balconyNumber"
                                                                   clearable placeholder="请选择阳台">
                                                            <el-option
                                                                    v-for="item in balconyNumbers"
                                                                    :key="item.value"
                                                                    :label="item.label"
                                                                    :value="item.value">
                                                            </el-option>
                                                        </el-select>
                                                    </div>
                                                    <el-form-item v-if="uploadImageType == 1">
                                                        <span slot="label">
                                                        户型名称<span style="color: red;">(必填):</span>
                                                        </span>
                                                        <el-input style="width: 100%" v-model="item.houseTypeName"></el-input>
                                                    </el-form-item>
                                                    <el-form-item v-if="uploadImageType == 1" label="分摊面积">
                                                        <el-input-number
                                                                style="width: 70%"
                                                                controls-position="right"
                                                                :precision="2"
                                                                :step="0.01"
                                                                :min="0.00"
                                                                v-model="item.shareArea">
                                                        </el-input-number>
                                                    </el-form-item>
                                                    <el-form-item v-if="uploadImageType == 1" label="建筑面积">
                                                        <el-input-number
                                                                style="width: 70%"
                                                                controls-position="right"
                                                                :precision="2"
                                                                :step="0.01"
                                                                :min="0.00"
                                                                v-model="item.buildingArea">
                                                        </el-input-number>
                                                    </el-form-item>
                                                    <el-form-item v-if="uploadImageType == 1" label="实用面积">
                                                        <el-input-number
                                                                style="width: 70%"
                                                                controls-position="right"
                                                                :precision="2"
                                                                :step="0.01"
                                                                :min="0.00"
                                                                v-model="item.actualArea">
                                                        </el-input-number>
                                                    </el-form-item>
                                                </div>
                                                <el-button v-if="item.imgType == estateImgTypeID || item.imgType == officeImgTypeID"
                                                           type="danger" round
                                                           @click.prevent="isDefaultEstateImage(item, estateImages)"
                                                           size="mini">设为封面</el-button>
                                            </el-col>
                                        </el-row>
                                    </el-form>
                                    <div style="text-align: center;margin-top: 50px">
                                        <el-button @click="cancelEditEstate(4)"
                                                   v-if="!cancelLPTPButton">取消</el-button>
                                        <el-button type="danger"
                                                   v-if="!isEstateFromLPTPDisabled"
                                                   @click="updateEstateImages(estateImages)"
                                                   :disabled="isLPTPDisabled">保存</el-button>
                                    </div>
                                </el-tab-pane>
                                <el-tab-pane label="楼书" name="ls">
                                    <el-upload
                                            v-show="verifyPermissions['hdc.estate.manager.brochure.edit']"
                                            action
                                            :http-request="httpRequest"
                                            :before-upload="beforeFileUpload"
                                            :show-file-list="false"
                                            accept="application/pdf">
                                        <el-button v-loading.fullscreen.lock="isShowJinDuTiao"
                                                   element-loading-text="文件上传中"
                                                   type="primary" size="mini">{{isShowJinDuTiao==true?'上传中':'上传文件'}}<i class="el-icon-upload el-icon--right"></i></el-button>
                                        <span style="font-size: 12px;color: #F56C6C">（说明：只能上传pdf文件，不超过30M）</span>
                                    </el-upload>
                                    <div style="margin-top: 15px">
                                        <el-table fit :data="tableEstateFileData" style="width: 100%">
                                            <el-table-column prop="EstateFileID" label="楼盘文书编号" width="180"></el-table-column>
                                            <el-table-column prop="fileTitle" label="文件名称" width="280">
                                                <template slot-scope="scope">
                                                    <el-button type="text" size="mini" @click="openFilePath(scope.row.filePath,scope.row.fileTitle)">
                                                        {{scope.row.fileTitle}}
                                                    </el-button>
                                                </template>
                                            </el-table-column>
                                            <el-table-column label="操作" width="100">
                                                <template slot-scope="scope">
                                                    <el-button v-show="verifyPermissions['hdc.estate.manager.brochure.edit']"
                                                               @click="deleteEstateFile(scope.row.EstateFileID)"
                                                               type="text"
                                                               size="mini">删除</el-button>
                                                </template>
                                            </el-table-column>
                                        </el-table>
                                    </div>
                                </el-tab-pane>
                                <el-tab-pane label="楼盘优势" name="lpys">
                                    <div style="margin-bottom: 10px">
                                        <el-button v-if="isAddOrUpdateEstateAdvantage"
                                                   type="danger" size="mini"
                                                   @click="addOrUpdateEstateAdvantage">保存</el-button>
                                        <el-button @click="cancelEditEstate(5)" v-if="isAddOrUpdateEstateAdvantage" size="mini">取消</el-button>
                                        <el-button v-show="verifyPermissions['hdc.estate.manager.into-advantage.edit']" type="danger" size="mini" @click="editEstate(5)" v-else>编辑</el-button>
                                        <el-button v-show="verifyPermissions['hdc.estate.manager.into-advantage.edit']" type="danger" size="mini" @click="exportPDFEstateAdvantage">导出PDF</el-button>
                                    </div>
                                    <script id="editor" type="text/plain" style="width:1024px;height:500px;"></script>
                                </el-tab-pane>
                                <el-tab-pane label="端口房源对应名称" name="dkfy">
                                    <el-row style="margin-bottom: 10px">
                                        <template v-if="false">
                                        <el-col :span="12" >
                                            <el-link type="primary" target="_blank" href="/hdc/estateframe/village/search">查询磐石小区</el-link>
                                        </el-col>
                                        </template>
                                        <el-col :span="12" :push="8">
                                            <el-button type="danger"
                                                       v-if="!isEstateFromDKFYDisabled"
                                                       size="mini"
                                                       @click="saveEstateDKFY()"
                                                       :disabled="isDKFYDisabled">保存</el-button>
                                            <el-button @click="cancelEditEstate(10)" v-if="!isEstateFromDKFYDisabled" size="mini">取消</el-button>
                                            <el-button v-show="verifyPermissions['hdc.estate.manager.port-property.edit']" type="danger" size="mini" @click="editEstate(10)" v-else>编辑</el-button>

                                        </el-col>
                                    </el-row>
                                    <el-row style="margin-bottom: 10px">

                                        <el-form :disabled="isEstateFromDKFYDisabled" :inline="true" label-position="top" label-width="80px" >
                                            <el-form-item v-for='(item,index) in portConfigurationlist' :key="index" :label="item.enumItemName">
                                                <el-input v-model="item.peerEstate"></el-input>
                                            </el-form-item>
                                        </el-form>
                                    </el-row>

                                </el-tab-pane>
                            </el-tabs>
                        </div>
                        <el-dialog :close-on-click-modal="false" :title="buildingForm.buildingName" :visible.sync="buildingInfoVisible">
                            <el-form :model="buildingForm" ref="buildingForm" :label-width="formLabelWidth" :rules="buildingCheck">
                                <el-form-item label="栋座产证名" style="width: 50%">
                                    <el-input v-model="buildingForm.certName" :disabled="true"></el-input>
                                </el-form-item>
                                <el-form-item label="楼梯类型">
                                    <el-select v-model="buildingForm.stairType" placeholder="请选择">
                                        <el-option
                                                v-for="item in stairTypes"
                                                :key="item.itemID"
                                                :label="item.itemName"
                                                :value="item.itemID">
                                        </el-option>
                                    </el-select>
                                </el-form-item>
                                <el-form-item label="建筑类型">
                                    <el-select v-model="buildingForm.architectureType" placeholder="请选择">
                                        <el-option
                                                v-for="item in architectureTypes"
                                                :key="item.itemID"
                                                :label="item.itemName"
                                                :value="item.itemID">
                                        </el-option>
                                    </el-select>
                                </el-form-item>

                                <el-form-item label="用水类型">

                                    <el-select v-model="buildingForm.waterType" clearable placeholder="请选择">
                                        <el-option label="民水" value="民水"></el-option>
                                        <el-option label="商水" value="商水"></el-option>
                                    </el-select>
                                </el-form-item>


                                <el-form-item label="用电类型">
                                    <el-select v-model="buildingForm.electricityType" clearable placeholder="请选择">
                                        <el-option label="民电" value="民电"></el-option>
                                        <el-option label="商电" value="商电"></el-option>
                                    </el-select>
                                </el-form-item>

                                <el-form-item label="经度" class="longitudes_latitudes" prop="longitudes">
                                    <el-input type="number" min="0" v-model="buildingForm.longitudes"></el-input>
                                </el-form-item>
                                <el-form-item label="纬度" class="longitudes_latitudes" prop="latitudes">
                                    <el-input type="number" min="0" v-model="buildingForm.latitudes"></el-input>
                                </el-form-item>
                                <el-form-item>
                                    <el-link type="primary" target="_blank" href="http://api.map.baidu.com/lbsapi/getpoint/index.html">获取百度坐标</el-link>
                                </el-form-item>
                                <el-form-item label="对口学校">
                                    <el-select
                                            v-model="buildingForm.schoolIds"
                                            multiple
                                            collapse-tags
                                            filterable
                                            remote
                                            reserve-keyword
                                            placeholder="请输入对口学校"
                                            :remote-method="remoteSchoolMethod"
                                            :loading="loading">
                                        <el-option
                                                v-for="buildingSchool in estateSchools"
                                                :key="buildingSchool.schoolID"
                                                :label="buildingSchool.schoolName"
                                                :value="buildingSchool.schoolID">
                                        </el-option>
                                    </el-select>
                                </el-form-item>
                            </el-form>
                            <div slot="footer" style="text-align: center">
                                <el-button @click="buildingInfoVisible = false">取消</el-button>
                                <el-button type="danger" @click="updateBuilding(buildingForm)">确定</el-button>
                            </div>
                        </el-dialog>

                        <el-dialog :close-on-click-modal="false" title="批量编辑" :visible.sync="buildingFloorBatchUpdateVisible">
                            <el-form :model="buildingFloorBatchUpdateForm" ref="buildingFloorBatchUpdateForm" :label-width="formLabelWidth" >



                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="产权年限">
                                            <el-select v-model="buildingFloorBatchUpdateForm.propertyRightYears" clearable placeholder="请选择">
                                                <el-option label=10 value=10></el-option>
                                                <el-option label=15 value=15></el-option>
                                                <el-option label=20 value=20></el-option>
                                                <el-option label=40 value=40></el-option>
                                                <el-option label=50 value=50></el-option>
                                                <el-option label=70 value=70></el-option>
                                            </el-select>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="层高:">
                                            <el-input type="number" min="0" v-model="buildingFloorBatchUpdateForm.floorHight">
                                                <template slot="append">米</template>
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="用水类型">
                                            <el-select v-model="buildingFloorBatchUpdateForm.waterType" placeholder="请选择">
                                                <el-option label="民水" value="民水"></el-option>
                                                <el-option label="商水" value="商水"></el-option>
                                            </el-select>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="用电类型">
                                            <el-select v-model="buildingFloorBatchUpdateForm.electricityType" placeholder="请选择">
                                                <el-option label="民电" value="民电"></el-option>
                                                <el-option label="商电" value="商电"></el-option>
                                            </el-select>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="管理费:">
                                            <el-input type="number" min="0" v-model="buildingFloorBatchUpdateForm.propertyManagementFeeDesc">
                                                <template slot="append">元/m²/月</template>
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="梯户数">
                                            <el-input onkeyup="value=value.replace(/\D|^0/g,'')"
                                                      v-model="buildingFloorBatchUpdateForm.elevatorNumber"
                                                      style="width: 110px;">
                                                <template slot="append">梯</template>
                                            </el-input>
                                            <el-input onkeyup="value=value.replace(/\D|^0/g,'')"
                                                      v-model="buildingFloorBatchUpdateForm.elevatorRoomNumber"
                                                      style="width: 110px;">
                                                <template slot="append">户</template>
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="空调开放时间">
                                            <el-input v-model="buildingFloorBatchUpdateForm.airConditioningOpenTime"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="空调加班费">
                                            <div style="display: flex">
                                                <el-select v-model="buildingFloorBatchUpdateForm.airFeeType" clearable placeholder="请选择" style="width: 40%;margin-right: 5px">
                                                    <el-option
                                                            v-for="item in airFeeTypeOptions"
                                                            :key="item.itemID"
                                                            :label="item.itemName"
                                                            :value="item.itemID">
                                                    </el-option>
                                                </el-select>
                                                <el-input type="number" min="0" v-model="buildingFloorBatchUpdateForm.airFeeDesc" style="width: 60%">
                                                    <template slot="append">元/度</template>
                                                </el-input>
                                            </div>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
















                            </el-form>
                            <div slot="footer" style="text-align: center">
                                <el-button @click="buildingFloorBatchUpdateVisible = false">取消</el-button>
                                <el-button type="danger" @click="batchGenerateBuildingFloorBase(buildingFloorBatchUpdateForm)">确定</el-button>
                            </div>
                        </el-dialog>
                        <el-dialog :close-on-click-modal="false" :title="buildingForm.buildingName" :visible.sync="buildingDetailInfoVisible" width="70%">
                            <el-button   type="primary" size="mini" @click="clickBatchGenerateBuildingFloorBase">批量编辑</el-button>
                            <el-table ref="tableBuildingDetailData" fit :data="tableBuildingDetailData" stripe style="width: 100%" size="mini">
                                <el-table-column type="selection" width="55"></el-table-column>
                                <el-table-column prop="floorName" label="楼层"></el-table-column>
                                <el-table-column prop="propertyUsageStr" label="物业用途"></el-table-column>
                                <el-table-column prop="floorDESC" label="描述"></el-table-column>
                                <el-table-column label="梯/户">
                                    <template slot-scope="scope">
                                        {{scope.row.elevatorNumber}} 梯 {{scope.row.elevatorRoomNumber}} 户
                                    </template>
                                </el-table-column>
                                <el-table-column prop="propertyManagementFeeDesc" label="管理费"></el-table-column>
                                <el-table-column prop="floorHight" label="层高"></el-table-column>
                                <el-table-column prop="propertyRightYears" label="产权年限"></el-table-column>
                                <el-table-column prop="waterType" label="用水类型"></el-table-column>
                                <el-table-column prop="electricityType" label="用电类型"></el-table-column>
                                <el-table-column prop="airConditioningOpenTime" label="空调开放时间"></el-table-column>
                                <el-table-column prop="airFeeDesc" label="空调加班费"></el-table-column>
                                <el-table-column fixed="right" label="操作" width="100">
                                    <template slot-scope="scope">
                                        <el-button type="text" size="mini" @click="editBuildingFloor(scope.row.floorID)">编辑</el-button>
<%--                                        <el-button type="text" size="mini" @click="deleteBuildingFloor(scope.row.buildingID,scope.row.floorID)">删除</el-button>--%>
                                    </template>
                                </el-table-column>
                            </el-table>
                        </el-dialog>
                        <el-dialog :close-on-click-modal="false" :title='buildingFloorForm.floorName + "层"' :visible.sync="buildingFloorInfoVisible">
                            <el-form :model="buildingFloorForm"
                                     ref="buildingFloorForm"
                                     :label-width="formLabelWidth">
                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="产权年限">
                                            <el-select v-model="buildingFloorForm.propertyRightYears" clearable placeholder="请选择">
                                                <el-option label=10 value=10></el-option>
                                                <el-option label=15 value=15></el-option>
                                                <el-option label=20 value=20></el-option>
                                                <el-option label=40 value=40></el-option>
                                                <el-option label=50 value=50></el-option>
                                                <el-option label=70 value=70></el-option>
                                            </el-select>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="层高:">
                                            <el-input type="number" min="0" v-model="buildingFloorForm.floorHight">
                                                <template slot="append">米</template>
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="用水类型">
                                            <el-select v-model="buildingFloorForm.waterType" placeholder="请选择">
                                                <el-option label="民水" value="民水"></el-option>
                                                <el-option label="商水" value="商水"></el-option>
                                            </el-select>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="用电类型">
                                            <el-select v-model="buildingFloorForm.electricityType" placeholder="请选择">
                                                <el-option label="民电" value="民电"></el-option>
                                                <el-option label="商电" value="商电"></el-option>
                                            </el-select>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="管理费:">
                                            <el-input type="number" min="0" v-model="buildingFloorForm.propertyManagementFeeDesc">
                                                <template slot="append">元/m²/月</template>
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="梯户数">
                                            <el-input onkeyup="value=value.replace(/\D|^0/g,'')"
                                                      v-model="buildingFloorForm.elevatorNumber"
                                                      style="width: 110px;">
                                                <template slot="append">梯</template>
                                            </el-input>
                                            <el-input onkeyup="value=value.replace(/\D|^0/g,'')"
                                                      v-model="buildingFloorForm.elevatorRoomNumber"
                                                      style="width: 110px;">
                                                <template slot="append">户</template>
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row type="flex">
                                    <el-col>
                                        <el-form-item label="空调开放时间">
                                            <el-input v-model="buildingFloorForm.airConditioningOpenTime"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col>
                                        <el-form-item label="空调加班费">
                                            <div style="display: flex">
                                                <el-select v-model="buildingFloorForm.airFeeType" clearable placeholder="请选择" style="width: 40%;margin-right: 5px">
                                                    <el-option
                                                            v-for="item in airFeeTypeOptions"
                                                            :key="item.itemID"
                                                            :label="item.itemName"
                                                            :value="item.itemID">
                                                    </el-option>
                                                </el-select>
                                                <el-input type="number" min="0" v-model="buildingFloorForm.airFeeDesc" style="width: 60%">
                                                    <template slot="append">元/度</template>
                                                </el-input>
                                            </div>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                            </el-form>
                            <div slot="footer" style="text-align: center">
                                <el-button @click="buildingFloorInfoVisible = false">取消</el-button>
                                <el-button type="danger" @click="updateBuildingFloor(buildingFloorForm)">确定</el-button>
                            </div>
                        </el-dialog>
                        <el-dialog @close="$refs['schoolForm'].resetFields()" :close-on-click-modal="false" title="绑定对口学校" :visible.sync="estateSchoolVisible">
                            <el-form :model="schoolForm" :label-width="formLabelWidth" ref="schoolForm">
                                <el-form-item label="学校信息" prop="schoolId">
                                    <el-select
                                            v-model="schoolForm.schoolID"
                                            multiple
                                            collapse-tags
                                            filterable
                                            remote
                                            reserve-keyword
                                            placeholder="请输入对口学校"
                                            :remote-method="remoteSchoolMethod"
                                            :loading="loading" style="width: 300px">
                                        <el-option
                                                v-for="school in estateSchools"
                                                :key="school.schoolID"
                                                :label="school.schoolName"
                                                :value="school.schoolID">
                                        </el-option>
                                    </el-select>
                                </el-form-item>
                            </el-form>
                            <div slot="footer" style="text-align: center">
                                <el-button @click="estateSchoolVisible = false">取消</el-button>
                                <el-button type="danger" @click="addEstateSchool(schoolForm.schoolID)">确定</el-button>
                            </div>
                        </el-dialog>
                    </div>
                </el-main>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>

<script>
    new Vue({
        el: '#estateDetail',
        data: function () {
            return {
                serchDetailLoading: true,
                isEditLPTPDisabled: false,
                isAddLPTPDisabled: false,
                imageFileList: [],
                radioEstateImage: '小区图',
                uploadImageType: '', //上传图片类型
                isAddOrUpdateEstateAdvantage: false,
                uploadImageVisible: false,
                isEstateFromGKXXDisabled: true,
                isEstateFromDKFYDisabled: true,
                sampleImgHeight: '',
                isEstateFromJCSSDisabled: true,
                isEstateFromDTXLDisabled: true,
                isEstateFromLPTPDisabled: true,
                cancelLPTPButton:true,
                isJJSSDisabled: false,
                isGKXXDisabled: false,
                isDKFYDisabled: false,
                isDTXLDisabled: false,
                isLPTPDisabled: false,
                loading: false,
                estateId: ${estateId},
                verifyPermissions: ${verifyPermissions},
                formLabelWidth: '100px',
                buildingInfoVisible: false,
                buildingDetailInfoVisible: false,
                buildingFloorInfoVisible: false,
                buildingFloorBatchUpdateVisible: false,
                estateSchoolVisible: false,
                currentPage: 1,  // 当前页码
                pageSize: 5,  // 每页显示的行数
                toCurrentPage: 1,  // 去往哪一页
                buildingPoTotal: 0,
                estateId: ${estateId},
                isImage: ${isImage},
                activeName: '',
                hideUploadBtn: 0,
                pickedIndex: 1,
                menus: [],
                estateImages: [],
                architectureTypes: [], // 建筑类型
                floorImgTypeID: '', // 楼盘图片 平层图id
                estateImgTypeID: '', // 楼盘图片 小区图id
                officeImgTypeID: '', // 商业地产 大厦图id
                propertyLevels: [],
                lineOptions: [],
                stationOptions: [],
                landUsageOptions: [],
                airFeeTypeOptions: [],
                airConditioningTypes: [],
                roomNumbers: [
                    {
                        value: 0,
                        label: '0室'
                    },
                    {
                        value: 1,
                        label: '1室'
                    },
                    {
                        value: 2,
                        label: '2室'
                    },
                    {
                        value: 3,
                        label: '3室'
                    },
                    {
                        value: 4,
                        label: '4室'
                    },
                    {
                        value: 5,
                        label: '5室'
                    },
                    {
                        value: 6,
                        label: '6室'
                    },
                    {
                        value: 7,
                        label: '7室'
                    },
                    {
                        value: 8,
                        label: '8室'
                    },
                    {
                        value: 9,
                        label: '9室'
                    }
                ],
                hallNumbers: [
                    {
                        value: 0,
                        label: '0厅'
                    },
                    {
                        value: 1,
                        label: '1厅'
                    },
                    {
                        value: 2,
                        label: '2厅'
                    },
                    {
                        value: 3,
                        label: '3厅'
                    },
                    {
                        value: 4,
                        label: '4厅'
                    },
                    {
                        value: 5,
                        label: '5厅'
                    },
                    {
                        value: 6,
                        label: '6厅'
                    },
                    {
                        value: 7,
                        label: '7厅'
                    },
                    {
                        value: 8,
                        label: '8厅'
                    },
                    {
                        value: 9,
                        label: '9厅'
                    }
                ],
                toiletNumbers: [
                    {
                        value: 0,
                        label: '0卫'
                    },
                    {
                        value: 1,
                        label: '1卫'
                    },
                    {
                        value: 2,
                        label: '2卫'
                    },
                    {
                        value: 3,
                        label: '3卫'
                    },
                    {
                        value: 4,
                        label: '4卫'
                    },
                    {
                        value: 5,
                        label: '5卫'
                    },
                    {
                        value: 6,
                        label: '6卫'
                    },
                    {
                        value: 7,
                        label: '7卫'
                    },
                    {
                        value: 8,
                        label: '8卫'
                    },
                    {
                        value: 9,
                        label: '9卫'
                    }
                ],
                balconyNumbers: [
                    {
                        value: 0,
                        label: '0阳台'
                    },
                    {
                        value: 1,
                        label: '1阳台'
                    },
                    {
                        value: 2,
                        label: '2阳台'
                    },
                    {
                        value: 3,
                        label: '3阳台'
                    },
                    {
                        value: 4,
                        label: '4阳台'
                    },
                    {
                        value: 5,
                        label: '5阳台'
                    },
                    {
                        value: 6,
                        label: '6阳台'
                    },
                    {
                        value: 7,
                        label: '7阳台'
                    },
                    {
                        value: 8,
                        label: '8阳台'
                    },
                    {
                        value: 9,
                        label: '9阳台'
                    }
                ],
                architecturalStructures: [],
                isRegisterCompanyOptions: [
                    {
                        value: false,
                        label: '否'
                    },
                    {
                        value: true,
                        label: '是'
                    }
                ],
                heatingTypes: [],
                estateImgTypeOptions: [],
                officeImgTypeOptions: [],
                networks: [],
                wallOuts: [],
                gasTypes: [],
                stairTypes: [],
                estateSchools: [],
                propertyRights: [],
                estateFrom: {
                    buildingNumber:'',
                    propertyNumber:'',
                    estateID: '',
                    estateName: '',
                    architectureType: '',
                    elevatorNumber: '',
                    propertyRight: '',
                    architecturalStructure: [],
                    estatePeerCompanyEstates: [],
                    buildingArea: '',
                    elevatorUnitNumber: '',
                    coverArea: '',
                    certAddress: '',
                    propertyRightYears: '',
                    parkingSpace: '',
                    parkingFee: '',
                    parkingFeeDesc:'',
                    developer: '',
                    greeningRate: '',
                    floorRate: '',
                    longitudes: '',
                    latitudes: '',
                    propertyCompany: '',
                    propertyCompanyTel: '',
                    propertyManagementFeeDesc: '',
                    heatingType: '',
                    waterType: '',
                    electricityType: '',
                    gasType: '',
                    estateFeature: '',
                    aroundDESC:'',
                    isEstateImgLock: '',
                    districtName: '',
                    gscopeName: '',
                    detailAddress: '',
                    estateCode: '',
                    defaultImg: {
                        imgPath: '',
                    },
                    estateNameFirstPY: '',
                    propertyNumber: '',
                    roomNoRule: '',
                    landNumber: '',
                    completedYear: '',
                    completedYearStr: '',
                    propertyUsagesStr: '',
                    avgPrice: '',
                    showInWeb: '',
                    isOnlyRent: '',
                    noPublic: '',
                    estateWebName: '',
                    landUsage: '',
                    stationIds: [],
                    estateStations: [],
                    estateDESC: '',
                    aroundFacilitie: '',
                    uplinkInfo: {
                        propertyLevel: '',
                        elevatorBrand: '',
                        network: '',
                        networkArray:[],
                        wallOut: '',
                        airFeeType: '',
                        airConditioningType: '',
                        airFeeDesc: '',
                        airConditioning: '',
                        isRegisterCompany: '',
                        businessFloorAll: '',
                        floorHight: '',
                        floorArea: '',
                    }
                },
                estateFileFrom: {
                    estateFileID: '',
                    estateID: '',
                    fileDesc: '',
                    filePath: '',
                    fileTitle: ''
                },
                houseTypeImgFrom: {
                    houseTypeImgID: '',
                    estateID: '',
                    houseTypeName: '',
                    imgPath: '',
                    roomNumber: '',
                    hallNumber: '',
                    toiletNumber: '',
                    balconyNumber: '',
                    shareArea: '',
                    buildingArea: '',
                    actualArea: ''
                },
                estateImgFrom: {
                    estateImgID: '',
                    estateID: '',
                    imgTitle: '',
                    imgPath: '',
                    imgSubType: '',
                    imgDesc: '',
                    imgType: 25
                },
                schoolForm: {
                    schoolID: '',
                    schoolName: '',
                },
                buildingForm: {
                    architecturalStructure: '',
                    architectureType: '',
                    basementFloor: '',
                    buildingArea: '',
                    buildingID: '',
                    buildingName: '',
                    buildingNameFirstPY: '',
                    buildingNameFullPY: '',
                    buildingPeerCompanyEstates: '',
                    buildingSchools: [],
                    buildingSchoolIds: [],
                    buildingType: '',
                    certName: '',
                    certNameFirstPY: '',
                    completeYear: '',
                    dataSource: '',
                    denyAdd: '',
                    denyDelete: '',
                    denyUpdate: '',
                    denyUpdateFloor: '',
                    electricityType: '',
                    elevatorNumber: '',
                    elevatorRoomNumber: '',
                    estateBusinessType: '',
                    estateID: '',
                    floorHeightType: '',
                    heatingType: '',
                    isDelete: '',
                    isInheritUpdate: '',
                    isPublicHouse: '',
                    isRecycleBin: '',
                    latitudes: '',
                    longitudes: '',
                    ownHouseType: '',
                    propertyManagementFee: '',
                    propertyManagementFeeDesc: '',
                    propertyRightYears: '',
                    propertyUsages: '',
                    roomNoRule: '',
                    roomNumber: '',
                    schoolIds: '',
                    sequence: '',
                    stairType: '',
                    startFloor: '',
                    totalFloors: '',
                    unitNumber: '',
                    uplinkInfo: '',
                    waterType: ''
                },
                buildingFloorForm: {
                    floorID: '',
                    buildingID: '',
                    floorName: '',
                    noPublic: '',
                    isOnlyRent: '',
                    propertyUsage: '',
                    roomNoRule: '',
                    floorArea: '',
                    airFeeType: '',
                    floorDESC: '',
                    propertyRightYears: '',
                    estateBusinessType: '',
                    floorHight: '',
                    mappingFloorID: '',
                    waterType: '',
                    electricityType: '',
                    propertyManagementFeeDesc: '',
                    elevatorNumber: '',
                    elevatorRoomNumber: '',
                    airConditioningOpenTime: '',
                    airFeeDesc: ''
                },
                buildingFloorBatchUpdateForm: {
                    floorID: '',
                    buildingID: '',
                    floorName: '',
                    noPublic: '',
                    isOnlyRent: '',
                    propertyUsage: '',
                    roomNoRule: '',
                    floorArea: '',
                    airFeeType: '',
                    floorDESC: '',
                    propertyRightYears: '',
                    estateBusinessType: '',
                    floorHight: '',
                    mappingFloorID: '',
                    waterType: '',
                    electricityType: '',
                    propertyManagementFeeDesc: '',
                    elevatorNumber: '',
                    elevatorRoomNumber: '',
                    airConditioningOpenTime: '',
                    airFeeDesc: ''
                },
                tableEstateFileData: [],
                tableBuildingData: [],
                tableBuildingDetailData: [],
                schoolData: [],
                schoolDataGroup: {},
                srcList: [],
                estateImageCheck: {
                    imgSubType: [
                        {required: true, message: '小区图类型为必填项', trigger: 'change'}
                    ],
                    houseTypeName: [
                        {required: true, message: '户型名为必填项', trigger: 'blur'}
                    ]
                },
                buildingCheck: {
                    latitudes: [
                        {
                            pattern:  new RegExp(/^[+]?((0|[1-8]?[0-9]?)(([.][0-9]{1,6})?)|90(([.][0]{1,6})?))$/,'g'),
                            message: "请输入正确的纬度",
                            trigger: "blur"
                        }
                    ],
                    longitudes: [
                        {
                            pattern: new RegExp(/^[+]?(((\d|[1-9]\d|1[0-7]\d|0{1,3})\.\d{0,6})|(\d|[1-9]\d|1[0-7]\d|0{1,3})|180\.0{0,6}|180)$/,'g'),
                            message: "请输入正确的经度",
                            trigger: "blur"
                        }
                    ]
                },
                gkxxCheck: {
                    latitudes: [
                        {
                            pattern: new RegExp(/^[+]?((0|[1-8]?[0-9]?)(([.][0-9]{1,6})?)|90(([.][0]{1,6})?))$/, 'g'),
                            message: "请输入正确的纬度",
                            trigger: "blur"
                        }
                    ],
                    longitudes: [
                        {
                            pattern: new RegExp(/^[+]?(((\d|[1-9]\d|1[0-7]\d|0{1,3})\.\d{0,6})|(\d|[1-9]\d|1[0-7]\d|0{1,3})|180\.0{0,6}|180)$/, 'g'),
                            message: "请输入正确的经度",
                            trigger: "blur"
                        }
                    ],
                    architectureType: [
                        {required: true, message: '建筑类型为必填项', trigger: 'change'}
                    ],
                    propertyRightYears: [
                        {required: true, message: '产权年限为必填项', trigger: 'change'}
                    ],
                    propertyRight: [
                        {required: true, message: '产权性质为必填项', trigger: 'change'}
                    ],
                    greeningRate: [
                        {required: true, message: '绿化率为必填项', trigger: 'blur'}
                    ],
                    floorRate: [
                        {required: true, message: '容积率为必填项', trigger: 'blur'}
                    ],
                    propertyCompany: [
                        {required: true, message: '物业公司为必填项', trigger: 'blur'}
                    ],
                    propertyManagementFeeDesc: [
                        {required: true, message: '管理费为必填项', trigger: 'blur'}
                    ],
                    waterType: [
                        {required: true, message: '用水类型为必填项', trigger: 'change'}
                    ],
                    electricityType: [
                        {required: true, message: '用电类型为必填项', trigger: 'change'}
                    ],
                    buildingNumber: [
                        {  message: '最小值1，最大值99999', trigger: 'blur', pattern: /(^[1-9]\d{0,4}$)/ }
                    ],
                    propertyNumber: [
                        {  message: '最小值1，最大值99999', trigger: 'blur', pattern: /(^[1-9]\d{0,4}$)/ }
                    ]
                },

                estateBaseRules: {
                    landUsage: [
                        {required: true, message: '土地用途为必填项', trigger: 'change'}
                    ]
                },

                badwords:'${sensitive}',
                badwordsList:[],
                isShowJinDuTiao:false,
                isShowJinDuTiaoImage:false,
                portConfigurationlist:[]
            }
        },

        mounted() {
            this.badwordsList =this.badwords==''?[]: this.badwords.split(",")
            this.getEstateById();
            // 楼盘图片小区图id
            searchEnumByEnumName('EstateImgType').then(res=>{
                this.estateImgTypeID = res[0].enumID;
                this.searchEstateImgApi(this.estateImgTypeID);
            });
            // 大厦图
            searchEnumByEnumName('OfficeImgType').then(res=>{
                this.officeImgTypeID = res[0].enumID;
            });
            // 楼盘图片平层图id
            searchEnumByEnumName('FloorImgType').then(res=>{
                this.floorImgTypeID = res[0].enumID;
            });
            if (this.isImage == 0) {
                this.activeName = 'gkxx';
                // ArchitectureType	建筑类型
                searchEnumItemByEnumName('ArchitectureType').then(res=>{
                    this.architectureTypes =res
                });
                // ArchitecturalStructure	建筑结构
                searchEnumItemByEnumName('ArchitecturalStructure').then(res=>{
                    this.architecturalStructures =res
                });
                // StairType	楼梯类型
                searchEnumItemByEnumName('StairType').then(res=>{
                    this.stairTypes =res
                });
                // HeatingType	供暖类型
                searchEnumItemByEnumName('HeatingType').then(res=>{
                    this.heatingTypes =res
                });
                // GasType	燃气
                searchEnumItemByEnumName('GasType').then(res=>{
                    this.gasTypes =res
                });
                // PropertyRight 产权性质
                searchEnumItemByEnumName('PropertyRight').then(res=>{
                    this.propertyRights =res
                });
                searchEnumItemByEnumName('ArchitectureType').then(res=>{
                    this.architectureTypes =res
                });
                getNavigationForAPlus().then(res=>{
                    this.menus =res
                });

            } else {
                this.activeName = 'lptp';
                this.radioEstateImage = '小区图';
                searchEnumItemByEnumName('EstateImgType').then(res=>{
                    this.estateImgTypeOptions =res
                });
                searchEnumItemByEnumName('OfficeImgType').then(res=>{
                    this.officeImgTypeOptions =res
                });
            }
            this.sampleImgHeight = this.$refs.middleDiv.clientHeight+20+'px';
        },

        methods: {
            handleInput(index) {
                console.log(this.badwordsList)

            },
            cancelEditEstate(type) {
                switch (type) {
                    case 1:
                        this.isEstateFromGKXXDisabled = true
                        break;
                    case 2:
                        this.isEstateFromJCSSDisabled = true
                        break;
                    case 3:
                        this.isEstateFromDTXLDisabled = true
                        break;
                    case 4:
                        this.cancelLPTPButton = true
                        this.isAddLPTPDisabled = false
                        this.isEstateFromLPTPDisabled = true
                        break
                    case 5:
                        this.isAddOrUpdateEstateAdvantage = false
                        let ue = UE.getEditor('editor');
                        //设置当前编辑区域不可编辑
                        ue.setDisabled();
                        break;
                    case 10:
                        this.isEstateFromDKFYDisabled = true
                        break;
                }
            },
            editEstate(type) {
                switch (type) {
                    case 1:
                        this.isEstateFromGKXXDisabled = false
                        break;
                    case 2:
                        this.isEstateFromJCSSDisabled = false
                        break;
                    case 3:
                        this.isEstateFromDTXLDisabled = false
                        break;
                    case 4:
                        this.isAddLPTPDisabled = true
                        this.cancelLPTPButton = false
                        this.isEstateFromLPTPDisabled = false
                        break
                    case 5:
                        UE.getEditor('editor').setEnabled();
                        this.isAddOrUpdateEstateAdvantage = true;
                        break;
                    case 10:
                        this.isEstateFromDKFYDisabled = false
                        break;
                }
            },
            saveEstateDKFY() {
                console.log(this.portConfigurationlist, this.estateFrom)
                this.isDKFYDisabled = false;
                this.isEstateFromDKFYDisabled = true;


                let temp=this.portConfigurationlist.map(obj => {
                    obj.estateID = this.estateFrom.estateID;
                    return obj;
                })
                let datas = {
                    estateID: this.estateFrom.estateID,
                    estatePeerCompanyEstates: temp
                }
                const url = '/estatemanage/editPeerCompanyEstateById';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {

                            this.$message({
                                message: '保存成功!',
                                type: 'success',
                                duration: 800,
                                onClose: () => {
                                    this.getEstateById();
                                }
                            });
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    }
                );
            },
            saveEstateGKXX(model) {
                //this.badwordsList.push('唯一')
                let str = ''
                let filteredInput1 =this.estateFrom.estateDESC==null?this.estateFrom.estateDESC: this.estateFrom.estateDESC.replace('满五唯一')
                let filteredInput2 =this.estateFrom.aroundDESC==null?this.estateFrom.aroundDESC: this.estateFrom.aroundDESC.replace('满五唯一')
                for (let i = 0; i < this.badwordsList.length; i++) {
                    const sensitiveWord = this.badwordsList[i]
                    if (filteredInput1!=null&& filteredInput1.includes(sensitiveWord)) {
                        str += sensitiveWord + ' '
                        console.log(str,sensitiveWord, this.badwordsList)
                    }
                    else if (filteredInput2!=null&& filteredInput2.includes(sensitiveWord)) {
                        str += sensitiveWord + ' '
                        console.log(str,sensitiveWord, this.badwordsList)
                    }
                }
                if(str!=='') {
                    this.$message.error('楼盘概况和周边配套不能使用敏感词：' + str);
                    return
                }

                this.$refs.estateGkxxFromRef.validate((valid) => {
                    if (valid) {
                        this.isGKXXDisabled = true;
                        let datas = {
                            model
                        }
                        this.isGKXXDisabled = false;
                        this.isEstateFromGKXXDisabled = true;
                        const url = '/estatemanage/editEstate';
                        axios.post(url, datas).then(
                            response => {
                                let data = response.data;
                                if (data.resultNo == 0) {

                                    this.$message({
                                        message: '保存成功!',
                                        type: 'success',
                                        duration: 800,
                                        onClose:()=> {
                                            this.getEstateById();
                                        }
                                    });
                                } else {
                                    this.$message.error(data.message);
                                }
                            }
                        ).catch(
                            response => {
                                this.$message.error('请求失败');
                            }
                        );
                    } else {
                        console.log('error submit!!');
                        return false;
                    }
                });
            },
            saveEstateJJSS(model) {
                this.$refs.estateBaseFromRef.validate((valid) => {
                    if (valid) {
                        this.isJJSSDisabled = true;
                        let datas = {
                            model
                        }
                        this.isJJSSDisabled = false;
                        this.isEstateFromJCSSDisabled = true;
                        const url = '/estatemanage/editEstate';
                        axios.post(url, datas).then(
                            response => {
                                let data = response.data;
                                if (data.resultNo == 0) {

                                    this.$message({
                                        message: '保存成功!',
                                        type: 'success',
                                        duration: 800,
                                        onClose:()=> {
                                            this.getEstateById();
                                        }
                                    });
                                } else {
                                    this.$message.error(data.message);
                                }
                            }
                        ).catch(
                            response => {
                                this.$message.error('请求失败');
                            }
                        )
                    } else {
                        console.log('error submit!!');
                        return false;
                    }
                })
            },
            saveEstateDTXL(model) {
                this.isDTXLDisabled = true;
                // being 处理地铁线路数据
                model.estateStations.forEach((k,index) => {
                    model.stationIds.push(k.stationID)
                })
                // end
                let datas = {
                    model
                }
                this.isDTXLDisabled = false;
                this.isEstateFromDTXLDisabled = true;
                const url = '/estatemanage/editEstate';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.$message({
                                message: '保存成功!',
                                type: 'success',
                                duration: 800,
                                onClose:()=> {
                                    this.getEstateById();
                                }
                            });
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    }
                );
            },
            downLoadZip() {
                window.open('/estatemanage/download?estateId='+this.estateId+'&&imageType='+this.uploadImageType);
            },
            getEstateById() {
                let datas = {
                    estateId: this.estateId,
                }
                const url = '/estatemanage/getEstateById';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            //处理null
                            if(data.result.uplinkInfo == null) {
                                data.result.uplinkInfo = {
                                    propertyLevel: '',
                                    elevatorBrand: '',
                                    network: '',
                                    networkArray:[],
                                    wallOut: '',
                                    airConditioningType: '',
                                    airFeeDesc: '',
                                    airConditioning: '',
                                    isRegisterCompany: '',
                                    businessFloorAll: '',
                                    floorHight: '',
                                    floorArea: ''
                                }
                            };
                            //处理null
                            if (data.result.defaultImg == null) {
                                data.result.defaultImg = {
                                    imgPath: '/static/img/default.png'
                                }
                            };
                            //处理null
                            if (data.result.stationIds == null) {
                                data.result.stationIds = []
                            };
                            // 查询地铁线路信息为空默认展示一条记录
                            if (data.result.estateStations.length == 0) {
                                data.result.estateStations.push({
                                    estateID: this.estateId,
                                    lineID: '',
                                    lineName: '',
                                    stationID: '',
                                    stationName: '',
                                    stationOptions: []
                                })
                            }

                            if(data.result.uplinkInfo.network!=null&&data.result.uplinkInfo.network!='') {
                                data.result.uplinkInfo.networkArray = data.result.uplinkInfo.network.split(',')
                            }
                            console.log('aaaaaaaaaaaaaa',data.result.uplinkInfo)

                            this.estateFrom = data.result;
                            this.estateFrom.heatingType = this.estateFrom.heatingType == 0 ? '' : this.estateFrom.heatingType;
                        } else {
                            this.$message.error(data.message);
                        }
                        this.serchDetailLoading = false;
                    }
                ).catch(
                    response => {
                        this.serchDetailLoading = false;
                        this.$message.error('请求失败');
                    },
                );
            },
            addEstateStationItem() {
                if (this.estateFrom.estateStations.length > 9) {
                    return this.$message.error('最多只能添加10个地铁线路！');
                }
                this.estateFrom.estateStations.push({
                    estateID: this.estateId,
                    lineID: '',
                    lineName: '',
                    stationID: '',
                    stationName: '',
                    stationOptions: []
                });
            },
            removeEstateStationItem(item) {
                let index = this.estateFrom.estateStations.indexOf(item)
                if (index !== -1) {
                    this.estateFrom.estateStations.splice(index, 1)
                }
            },

            // 根据楼盘id + imgType(类型是动态的id获取，平层图、小区图、 大厦图)
            searchEstateImgApi(imgType) {
                this.uploadImageType = imgType;
                let datas = {
                    estateId: this.estateId,
                    imgType: imgType
                }
                const url = '/estatemanage/getEstateImg';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                           this.estateImages = data.result;
                           if(data.result.length > 0) {
                               this.srcList = [];
                               data.result.forEach((item,index) =>{
                                   this.srcList.push(item.imgPath);
                               })
                           }
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            searchHouseTypeImgApi() {
                this.uploadImageType = 1;
                let datas = {
                    estateId: this.estateId,
                }
                const url = '/estatemanage/getHouseTypeImg';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.estateImages = data.result;
                            if(data.result.length > 0) {
                                this.srcList = [];
                                data.result.forEach((item,index) =>{
                                    this.srcList.push(item.imgPath);
                                })
                            }
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            httpImageRequest(param) {
                this.uploadImage(param)
            },
            httpEstateImageRequest(param) {
                this.uploadEstateImage(param)
            },
            httpRequest(param) {
                this.uploadFile(param)
            },

            uploadImage(data) {
                let params = new FormData()
                params.append('file', data.file)
                axios.post('/common/uploadImg', params, {headers: {'Content-Type': 'multipart/form-data'}}).then(
                    response => {
                        this.isShowJinDuTiaoImage = false;
                        let data = response.data;
                        if (data.resultNo == 0) {
                            let imgPath = data.result.fileUrl;
                            this.estateImages.push({...this.houseTypeImgFrom, imgPath});
                            this.srcList.push(imgPath);
                            this.isEstateFromLPTPDisabled = false;
                            this.isEditLPTPDisabled = true;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.isShowJinDuTiaoImage = false;
                        this.$message.error('请求失败');
                    }
                )
            },
            uploadEstateImage(data) {
                let params = new FormData()
                params.append('file', data.file)
                axios.post('/common/uploadImg', params, {headers: {'Content-Type': 'multipart/form-data'}}).then(
                    response => {
                        this.isShowJinDuTiaoImage = false;
                        let data = response.data;
                        if (data.resultNo == 0) {
                            let imgPath = data.result.fileUrl;
                            this.estateImages.push({...this.estateImgFrom, imgPath});
                            this.srcList.push(imgPath);
                            this.isEstateFromLPTPDisabled = false;
                            this.isEditLPTPDisabled = true;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.isShowJinDuTiaoImage = false;
                        this.$message.error('请求失败');
                    }
                )
            },
            // 上传文件异步方法
            uploadFile(data) {
                let params = new FormData()
                params.append('file', data.file)
                this.estateFileFrom.fileTitle = data.file.name;
                axios.post('/common/uploadFile', params, {headers: {'Content-Type': 'multipart/form-data'}}).then(
                    response => {
                        this.isShowJinDuTiao = false;
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.estateFileFrom.estateID = this.estateId;
                            this.estateFileFrom.filePath = data.result.fileUrl;
                            this.addEstateFile(this.estateFileFrom);
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.isShowJinDuTiao = false;
                        this.$message.error('请求失败');
                    },
                )
            },
            radioEstateImageChange: function (radioEstateImage) {
                if (radioEstateImage == '小区图') {
                    this.isEstateFromLPTPDisabled = true;
                    this.searchEstateImgApi(this.estateImgTypeID);
                } else if(radioEstateImage == '户型图') {
                    this.isEstateFromLPTPDisabled = true;
                    this.searchHouseTypeImgApi();
                } else if(radioEstateImage == '平层图') {
                    this.isEstateFromLPTPDisabled = true;
                    this.searchEstateImgApi(this.floorImgTypeID);
                } else if(radioEstateImage == '大厦图') {
                    this.isEstateFromLPTPDisabled = true;
                    this.searchEstateImgApi(this.officeImgTypeID);
                }
            },
            addUploadImage() {
                if (this.uploadImageType == 1) {
                    this.houseTypeImgFrom = {
                            houseTypeImgID: 0,
                            estateID: this.estateId,
                            houseTypeName: '',
                            imgPath: '',
                            roomNumber: 0,
                            hallNumber: 0,
                            toiletNumber: 0,
                            balconyNumber: 0,
                            shareArea: '',
                            buildingArea: '',
                            actualArea: ''
                    }
                } else {
                    this.estateImgFrom =  {
                            estateImgID: 0,
                            estateID: this.estateId,
                            imgTitle: '',
                            imgPath: '',
                            imgSubType: '',
                            imgDesc: '',
                            imgType: this.uploadImageType,
                            isDefault: false
                    }
                }
            },

            updateEstateImages(estateImgs) {
                let datas = {};
                if (this.uploadImageType == 1) {
                    if (estateImgs.length > 0) {
                        for (let i=0; i< estateImgs.length; i++) {
                            // 户型图
                            if (!estateImgs[i].roomNumber || estateImgs[i].roomNumber == '0') {
                                this.$message.error("请选择几室不能为空！");
                                return false;
                            }
                            if (!estateImgs[i].houseTypeName) {
                                this.$message.error("户型名称不能为空！");
                                return false;
                            }
                            for (let j=i+1; j< estateImgs.length; j++) {
                                if (estateImgs[i].houseTypeName == estateImgs[j].houseTypeName) {
                                    this.$message.error("存在相同的户型名，请检查！");
                                    return false;
                                }
                            }
                        }
                    }
                    // 户型
                    datas = {
                        estateId: this.estateId,
                        houseTypeImgs: estateImgs
                    }
                } else {
                    if (estateImgs.length > 0) {
                        if (this.uploadImageType == this.estateImgTypeID) {
                            for (let i=0; i < estateImgs.length; i++) {
                                if (!estateImgs[i].imgSubType) {
                                    this.$message.error("小区图类型不能为空！");
                                    return false;
                                }
                            }
                        }
                        if (this.uploadImageType == this.officeImgTypeID) {
                            for (let i=0; i < estateImgs.length; i++) {
                                if (!estateImgs[i].imgSubType) {
                                    this.$message.error("大厦图类型不能为空！");
                                    return false;
                                }
                            }
                        }
                    }
                    // 小区图或大厦图
                    datas = {
                        estateId: this.estateId,
                        imageType: this.uploadImageType,
                        estateImgs: estateImgs
                    }
                }
                this.$confirm('确定要修改当前信息吗?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    this.isEstateFromLPTPDisabled = true;
                    this.cancelLPTPButton = true;
                    this.isEditLPTPDisabled = false;
                    this.isAddLPTPDisabled = false;
                    const url = this.uploadImageType == 1 ? '/estatemanage/addHouseTypeImg' : '/estatemanage/addEstateImg';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0) {
                                this.$message.success('保存成功!');
                            } else {
                                this.$message.error(data.message);
                            }
                            this.uploadImageType == 1 ? this.searchHouseTypeImgApi() : this.searchEstateImgApi(this.uploadImageType)
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        }
                    )
                })
            },

            // 保存上次楼书文件接口
            addEstateFile(formName) {
                let datas = {
                    estateFilePo:{
                        estateID: formName.estateID,
                        filePath: formName.filePath,
                        fileTitle: formName.fileTitle
                    }
                }
                const url = '/estatemanage/addEstateFile';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.$message({
                                message: '上传成功',
                                type: 'success',
                                duration: 800,
                                onClose:()=> {
                                    this.searchLsApi();
                                }
                            });
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },

            deleteEstateFile(estateFileID) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        estateFileID: estateFileID
                    }
                    const url = '/estatemanage/deleteEstateFile';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result) {
                                this.$message({
                                    message: '删除成功',
                                    type: 'success',
                                    duration: 800,
                                    onClose:()=> {
                                        this.searchLsApi();
                                    }
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        }
                    );
                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },

            updateBuilding:function (formName) {
                this.$refs.buildingForm.validate((valid) => {
                    if (valid) {
                        let datas = {
                            model: {
                                architecturalStructure: formName.architecturalStructure,
                                architectureType: formName.architectureType,
                                basementFloor: formName.basementFloor,
                                buildingArea: formName.buildingArea,
                                buildingID: formName.buildingID,
                                buildingName: formName.buildingName,
                                buildingNameFirstPY: formName.buildingNameFirstPY,
                                buildingNameFullPY: formName.buildingNameFullPY,
                                buildingPeerCompanyEstates: formName.buildingPeerCompanyEstates,
                                buildingSchools: formName.buildingSchools,
                                buildingType: formName.buildingType,
                                certName: formName.certName,
                                certNameFirstPY: formName.certNameFirstPY,
                                completeYear: formName.completeYear,
                                dataSource: formName.dataSource,
                                denyAdd: formName.denyAdd,
                                denyDelete: formName.denyDelete,
                                denyUpdate: formName.denyUpdate,
                                denyUpdateFloor: formName.denyUpdateFloor,
                                electricityType: formName.electricityType,
                                elevatorNumber: formName.elevatorNumber,
                                elevatorRoomNumber: formName.elevatorRoomNumber,
                                estateBusinessType: formName.estateBusinessType,
                                estateID: formName.estateID,
                                floorHeightType: formName.floorHeightType,
                                heatingType: formName.heatingType,
                                isDelete: formName.isDelete,
                                isInheritUpdate: formName.isInheritUpdate,
                                isPublicHouse: formName.isPublicHouse,
                                isRecycleBin: formName.isRecycleBin,
                                latitudes: formName.latitudes,
                                longitudes: formName.longitudes,
                                ownHouseType: formName.ownHouseType,
                                propertyManagementFee: formName.propertyManagementFee,
                                propertyManagementFeeDesc: formName.propertyManagementFeeDesc,
                                propertyRightYears: formName.propertyRightYears,
                                propertyUsages: formName.propertyUsages,
                                roomNoRule: formName.roomNoRule,
                                roomNumber: formName.roomNumber,
                                schoolIds: formName.schoolIds,
                                sequence: formName.sequence,
                                stairType: formName.stairType,
                                startFloor: formName.startFloor,
                                totalFloors: formName.totalFloors,
                                unitNumber: formName.unitNumber,
                                uplinkInfo: formName.uplinkInfo,
                                waterType: formName.waterType
                            }
                        }
                        this.$confirm('确定要修改当前信息吗?', '提示', {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }).then(() => {
                            this.buildingInfoVisible = false;
                            const url = '/estatemanage/editBuilding';
                            axios.post(url, datas).then(
                                response => {
                                    const result = response.data.result;
                                    if (result == 1) {
                                        this.$message({
                                            type: 'success',
                                            message: '修改成功!',
                                            duration: 800,
                                            onClose:()=> {
                                                this.searchBuildingApi();
                                            }
                                        });
                                    } else {
                                        this.$message({
                                            type: 'error',
                                            message: response.data.message
                                        });
                                    }
                                }
                            ).catch(
                                response => {
                                    this.$message.error('请求失败');
                                },
                            )
                        })
                    } else {
                        console.log('error submit!!');
                        return false;
                    }
                })

            },
            editBuildingFloor:function (floorId) {
                this.buildingFloorInfoVisible = true;
                let datas = {
                    floorId: floorId
                }
                const url = '/floor/detail';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.buildingFloorForm = data.result;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            updateBuildingFloor:function (formName) {
                let datas = {
                    model: {
                        floorID: formName.floorID,
                        buildingID: formName.buildingID,
                        floorName: formName.floorName,
                        propertyRightYears: formName.propertyRightYears,
                        estateBusinessType: formName.estateBusinessType,
                        floorHight: formName.floorHight,
                        mappingFloorID: formName.mappingFloorID,
                        waterType: formName.waterType,
                        electricityType: formName.electricityType,
                        propertyManagementFeeDesc: formName.propertyManagementFeeDesc,
                        elevatorNumber: formName.elevatorNumber,
                        elevatorRoomNumber: formName.elevatorRoomNumber,
                        airConditioningOpenTime: formName.airConditioningOpenTime,
                        airFeeDesc: formName.airFeeDesc,
                        noPublic: formName.noPublic,
                        isOnlyRent: formName.isOnlyRent,
                        propertyUsage: formName.propertyUsage,
                        roomNoRule: formName.roomNoRule,
                        floorArea: formName.floorArea,
                        floorDESC: formName.floorDESC,
                        airFeeType: formName.airFeeType
                    }
                }
                this.$confirm('确定要修改当前信息吗?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    this.buildingFloorInfoVisible = false;
                    const url = '/floor/detail/edit';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == 1) {
                                this.$message({
                                    type: 'success',
                                    message: '修改成功!',
                                    duration: 800,
                                    onClose:()=> {
                                        this.searchBuildingFloor(formName.buildingID, this.buildingForm.buildingName);
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        }
                    )
                })
            },

            clickBatchGenerateBuildingFloorBase:function (formName) {
                let selection=this.$refs.tableBuildingDetailData.selection
                if (selection.length < 1) {
                    this.$message({
                        type: 'error',
                        message: '请选择数据(最少勾选一条数据)!'
                    });
                    return;
                }
                this.buildingFloorBatchUpdateVisible=true
            },

            batchGenerateBuildingFloorBase:function (formName) {
                let selection=this.$refs.tableBuildingDetailData.selection
                if (selection.length < 1) {
                    this.$message({
                        type: 'error',
                        message: '请选择数据(最少勾选一条数据)!'
                    });
                    return;
                }

                let updateFloorIds= selection.map(function(item){
                    return item.floorID
                })
                let buildingID=selection[0].buildingID
                console.log(selection,updateFloorIds,buildingID)

                let datas = {
                    model: {
                        buildingID: buildingID,
                        updateFloorIds: updateFloorIds,
                        elevatorNumber: formName.elevatorNumber,
                        elevatorRoomNumber: formName.elevatorRoomNumber,
                        propertyManagementFeeDesc: formName.propertyManagementFeeDesc,
                        floorHight: formName.floorHight,
                        propertyRightYears: formName.propertyRightYears,
                        waterType: formName.waterType,
                        electricityType: formName.electricityType,
                        airConditioningOpenTime: formName.airConditioningOpenTime,
                        airFeeDesc: formName.airFeeDesc,
                        airFeeType: formName.airFeeType,
                    }
                }
                this.$confirm('确定要修改当前信息吗?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    this.buildingFloorInfoVisible = false;
                    const url = '/floor/detail/batch/generatebase';
                    axios.post(url, datas.model).then(
                        response => {
                            const result = response.data.result;
                            if (result == 1) {
                                this.$message({
                                    type: 'success',
                                    message: '修改成功!',
                                    duration: 800,
                                    onClose:()=> {
                                        this.searchBuildingFloor(buildingID, this.buildingForm.buildingName);
                                        this.buildingFloorBatchUpdateVisible=false
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        }
                    )
                })
            },
            deleteBuildingFloor: function (buildingId, floorId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        buildingID: buildingId,
                        floorIds: [floorId]
                    }
                    const url = '/estateframe/building/floor/delete';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == 1) {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=> {
                                        this.buildingDetailInfoVisible = false;
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        }
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            editBuildingInfo: function (buildingId) {
                this.buildingInfoVisible = true;
                let datas = {
                    buildingId: buildingId
                }
                const url = '/estatemanage/getBuildingById';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.buildingForm = data.result;
                            this.buildingForm.stairType = this.buildingForm.stairType == 0 ? '' : this.buildingForm.stairType;
                            let buildingSchools = data.result.buildingSchools;
                            if (buildingSchools.length > 0) {
                                this.estateSchools = buildingSchools;
                            }
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            searchBuildingFloor: function (buildingId, buildingName) {
                this.buildingDetailInfoVisible = true;
                let datas = {
                    buildingId: buildingId
                }
                const url = '/estatemanage/getBuildingFloorByBuildingId';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.tableBuildingDetailData = data.result;
                            this.buildingForm.buildingName = buildingName;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            seeEstateSchool: function (schoolId, schoolName) {
                let datas = {
                    schoolID: schoolId
                }
                // 发ajax请求，用以获取数据
                const url = '/school/searchSchoolAdmissions';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            const result = response.data.result;
                            if (result.length ==0 ) {
                                return this.$message({
                                    message: '该学校没招生简章信息，请完善！',
                                    type: 'warning'
                                });
                            }
                            window.open("/school/estateJumpSchool?schoolID=" + schoolId+"&schoolName="+schoolName);
                        }else{
                            this.$message.error('接口请求失败');
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('接口请求失败');
                    },
                );
            },
            deleteEstateSchool: function (schoolId) {
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let datas = {
                        estateId:  this.estateId,
                        schoolIds: [schoolId]
                    }
                    const url = '/estatemanage/deleteEstateSchool';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result == 1) {
                                this.$message({
                                    type: 'success',
                                    message: '删除成功!',
                                    duration: 800,
                                    onClose:()=> {
                                        this.searchEstateSchoolApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        }
                    );

                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            handleClick(tab, event) {
                this.activeName = tab.name;
                switch (this.activeName) {
                    case 'dzxx':
                        this.searchBuildingApi();
                        // AirFeeType 空调计费方式
                        searchEnumItemByEnumName('AirFeeType').then(res=>{
                            this.airFeeTypeOptions =res
                        });
                        break;
                    case 'jcss':
                        // PropertyLevel	物业等级
                        searchEnumItemByEnumName('PropertyLevel').then(res=>{
                            this.propertyLevels =res
                        });
                        // AirConditioningType	空调类型
                        searchEnumItemByEnumName('AirConditioningType').then(res=>{
                            this.airConditioningTypes =res
                        });
                        // LandUsage 土地用途
                        searchEnumItemByEnumName('LandUsage').then(res=>{
                            this.landUsageOptions =res
                        });
                        // AirFeeType 空调计费方式
                        searchEnumItemByEnumName('AirFeeType').then(res=>{
                            this.airFeeTypeOptions =res
                        });
                        // Network	网络
                        searchEnumItemByEnumName('Network').then(res=>{
                            this.networks =res
                        });
                        // WallOut	外墙:
                        searchEnumItemByEnumName('WallOut').then(res=>{
                            this.wallOuts =res
                        });
                        break;
                    case 'school':
                        this.searchEstateSchoolApi();
                        break;
                    case 'ls':
                        this.searchLsApi();
                        break;
                    case 'lptp':
                        this.searchEstateImgApi(this.estateImgTypeID);
                        this.radioEstateImage = '小区图';
                        searchEnumItemByEnumName('EstateImgType').then(res=>{
                            this.estateImgTypeOptions =res
                        });
                        searchEnumItemByEnumName('OfficeImgType').then(res=>{
                            this.officeImgTypeOptions =res
                        });
                        break;
                    case 'gkxx':
                        searchEnumItemByEnumName('ArchitectureType').then(res=>{
                            this.architectureTypes =res
                        });
                        // PropertyRight 产权性质
                        searchEnumItemByEnumName('PropertyRight').then(res=>{
                            this.propertyRights =res
                        });
                        // StairType	楼梯类型
                        searchEnumItemByEnumName('StairType').then(res=>{
                            this.stairTypes =res
                        });
                        // HeatingType	供暖类型
                        searchEnumItemByEnumName('HeatingType').then(res=>{
                            this.heatingTypes =res
                        });
                        searchEnumItemByEnumName('ArchitectureType').then(res=>{
                            this.architectureTypes =res
                        });
                        getNavigationForAPlus().then(res=>{
                            this.menus =res
                        });
                        break;
                    case 'dtxl':
                        this.searchLineType();
                        break;
                    case 'lpys':
                        this.initUEditor();
                        this.getEstateAdvantage();
                        break;
                    case 'dkfy':
                        this.searchDKFY();
                        break;
                }
            },
            searchBuildingApi() {
                let datas = {
                    estateID: this.estateId,
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,

                }
                const url = '/estatemanage/searchBuilding';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.tableBuildingData = data.result.list;
                            this.buildingPoTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    }
                );
            },
            searchDKFY(){
                axios.post("/dictionarymanage/enumitem/list", {enumName: "PeerCompanyEstate", isShow: true}).then(
                    response1 => {
                        const datalj = response1.data.data.find(obj => obj.enumItemName == '链家');
                        axios.post("/dictionarymanage/enumitem/list", {enumName: "PortConfiguration", isShow: true}).then(
                            response => {
                                const data = response.data;

                                let portConfigurationlist=data.data
                                if(datalj){
                                    datalj.enumItemName = '行家对应楼盘'
                                    portConfigurationlist.push(datalj)
                                }

                                for (let i in portConfigurationlist){
                                    for (let j in this.estateFrom.estatePeerCompanyEstates) {
                                        if (portConfigurationlist[i].enumItemID == this.estateFrom.estatePeerCompanyEstates[j].enumItemID) {
                                            portConfigurationlist[i].peerEstate = this.estateFrom.estatePeerCompanyEstates[j].peerEstate
                                            break;
                                        }
                                    }
                                }
                                this.portConfigurationlist=portConfigurationlist
                                console.log(3333,datalj,this.portConfigurationlist,this.estateFrom.estatePeerCompanyEstates)
                                //this.$set(this, 'portConfigurationlist', data.data)
                            }
                        ).catch(
                            response => {
                                this.$message.error('请求失败');
                            }
                        );
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    }
                );
            },
            searchEstateSchoolApi() {
                let datas = {
                    estateId: this.estateId ,
                }
                const url = '/estatemanage/getEstateSchoolByEstateId';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.schoolData = data.result;
                            this.schoolDataGroup={}
                            this.schoolData.forEach((t) => {
                                const schoolTypeName = t.schoolTypeName;
                                if(schoolTypeName=="幼儿园"){
                                    if (!this.schoolDataGroup[schoolTypeName]) {
                                        this.schoolDataGroup[schoolTypeName] = [];
                                    }
                                    this.schoolDataGroup[schoolTypeName].push(t);
                                }
                            });

                            this.schoolData.forEach((t) => {
                                const schoolTypeName = t.schoolTypeName;
                                if(schoolTypeName=="小学"){
                                    if (!this.schoolDataGroup[schoolTypeName]) {
                                        this.schoolDataGroup[schoolTypeName] = [];
                                    }
                                    this.schoolDataGroup[schoolTypeName].push(t);
                                }
                            });

                            this.schoolData.forEach((t) => {
                                const schoolTypeName = t.schoolTypeName;
                                if(schoolTypeName=="初中"){
                                    if (!this.schoolDataGroup[schoolTypeName]) {
                                        this.schoolDataGroup[schoolTypeName] = [];
                                    }
                                    this.schoolDataGroup[schoolTypeName].push(t);
                                }
                            });

                            this.schoolData.forEach((t) => {
                                const schoolTypeName = t.schoolTypeName;
                                if(schoolTypeName=="中小学"){
                                    if (!this.schoolDataGroup[schoolTypeName]) {
                                        this.schoolDataGroup[schoolTypeName] = [];
                                    }
                                    this.schoolDataGroup[schoolTypeName].push(t);
                                }
                            });

                            this.schoolData.forEach((t) => {
                                const schoolTypeName = t.schoolTypeName;
                                if(schoolTypeName=="高中"){
                                    if (!this.schoolDataGroup[schoolTypeName]) {
                                        this.schoolDataGroup[schoolTypeName] = [];
                                    }
                                    this.schoolDataGroup[schoolTypeName].push(t);
                                }
                            });

                            this.schoolData.forEach((t) => {
                                const schoolTypeName = t.schoolTypeName;
                                if(schoolTypeName=="大学"){
                                    if (!this.schoolDataGroup[schoolTypeName]) {
                                        this.schoolDataGroup[schoolTypeName] = [];
                                    }
                                    this.schoolDataGroup[schoolTypeName].push(t);
                                }
                            });

                            this.schoolData.forEach((t) => {
                                let schoolTypeName = t.schoolTypeName;
                                if(schoolTypeName!="大学"&&schoolTypeName!="高中"&&schoolTypeName!="中小学"&&schoolTypeName!="初中"&&schoolTypeName!="小学"&&schoolTypeName!="幼儿园"){
                                    schoolTypeName='其它'
                                    if (!this.schoolDataGroup[schoolTypeName]) {
                                        this.schoolDataGroup[schoolTypeName] = [];
                                    }
                                    this.schoolDataGroup[schoolTypeName].push(t);
                                }
                            });


                            for(let item in this.schoolDataGroup){
                                console.log(item,this.schoolDataGroup[item])
                            }

                            console.log('schoolData',this.schoolData)
                            console.log('schoolDataGroup',this.schoolDataGroup)
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    }
                );
            },
            searchLsApi() {
                let datas = {
                    estateID: this.estateId ,
                }
                const url = '/estatemanage/getEstateFileByEstateId';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.tableEstateFileData = data.result;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    }
                );
            },
            // 地铁路线
            searchLineType() {
                let datas = {
                }
                // 发ajax请求，用以获取数据
                const url = '/dictionarymanage/line/searchLine';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.lineOptions = data.result;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    }
                );
            },
            // 地铁站点
            searchStationType(item) {
                if (item.lineID == '') {
                    this.stationOptions = [];
                    item.stationOptions = [];
                    return
                }
                let datas = {
                    pageIndex: this.currentPage,
                    pageSize: 100,
                    lineId: item.lineID
                }
                const url = '/dictionarymanage/station/searchStation';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.stationOptions = [];
                            this.stationOptions = data.result.list;
                            item.stationOptions = [];
                            item.stationOptions = data.result.list;
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },

            addEstateSchool: function(schoolId) {
                if (schoolId.length == 0) {
                    return this.$message.error('学校信息不允许为空！');
                }
                let datas = {
                    estateId: this.estateId,
                    schoolIds: schoolId
                }
                this.$confirm('确定要新增当前信息吗?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    this.estateSchoolVisible = false;
                    const url = '/estatemanage/addEstateSchool';
                    axios.post(url, datas).then(
                        response => {
                            const result = response.data.result;
                            if (result) {
                                this.$message({
                                    type: 'success',
                                    message: '新增成功!',
                                    duration: 800,
                                    onClose:()=> {
                                        this.searchEstateSchoolApi();
                                    }
                                });
                            } else {
                                this.$message({
                                    type: 'error',
                                    message: response.data.message
                                });
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    )
                })
            },
            addOperationLog(fileTitle) {
                const url = '/common/addOperationLog';
                data = {
                    "moduleType": "EstateManager",
                    "operationItem": "EstateFile",
                    "operationType": "View",
                    "operationContent": "[楼盘名称]：" + this.estateFrom.estateName + "，[楼书名称]：" + fileTitle
                }
                axios.post(url, data).then(
                    response => {
                        const data = response.data;
                        if (data.result == true) {
                            console.log("addOperationLog succuss")
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            //学校信息 下拉使用，只显示20条
            remoteSchoolMethod(query) {
                if (query !== '') {
                    let datas = {
                        schoolNameMatch: query,
                        pageIndex: 1,
                        pageSize: 20
                    }
                    const url = '/estatemanage/searchSchool';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0) {
                                this.estateSchools = data.result.list;
                            } else {
                                this.$message.error(data.message);
                            }
                        }

                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );
                } else {
                    this.estateSchools = [];
                }
            },
            handleSizeBuildingChange: function (size) {
                this.pageSize = size
                console.log(this.pageSize) // 每页下拉显示数据
                this.searchBuildingApi();
            },
            handleCurrentBuildingChange: function (currentPage) {
                this.toCurrentPage = currentPage;
                this.currentPage = currentPage;
                console.log(this.currentPage) // 点击第几页
                this.searchBuildingApi();
            },
            hoverEven(data) {
                this.pickedIndex = data;
            },
            userLogout() {
                userLogout();
            },
            jumpUrl(navigationName, domainName, menuUrl) {
                if(navigationName != '楼盘字典') {
                    // 跳转
                    window.location.href = domainName+menuUrl
                } else {
                    // 跳转
                    window.location.href = menuUrl
                }
            },
            openFilePath(filePath,fileTitle) {
                console.log("openFilePath")
                this.addOperationLog(fileTitle);
                window.open(filePath);
            },
            beforeImgUpload(file) {
                const isLt5M = file.size / 1024 / 1024 <= 5
                if (!isLt5M) {
                    this.$message.error('上传图片文件大小不能超过 5MB!');
                }
                if(isLt5M){
                    this.isShowJinDuTiaoImage=true
                }
                return isLt5M
            },
            beforeFileUpload(file) {
                const isData = this.tableEstateFileData.length == 0
                if (!isData) {
                    this.$message.error('楼书只能上传一个文件!');
                }
                const isPDF = file.type === 'application/pdf';
                if (!isPDF) {
                    this.$message.error('上传文件只能是 PDF 格式!');
                }
                const isLt6M = file.size / 1024 / 1024 <= 30
                if (!isLt6M) {
                    this.$message.error('上传文件大小不能超过 30MB!');
                }
                if(isLt6M && isPDF && isData){
                    this.isShowJinDuTiao = true;
                }
                return isLt6M && isPDF && isData
            },
            removeEstateImageItem(item) {
                let index = this.estateImages.indexOf(item)
                if (index !== -1) {
                    this.estateImages.splice(index, 1)
                }
            },
            isDefaultEstateImage (item, estateImages) {
                estateImages.forEach((es,index) => {
                    es.isDefault = false
                })
                item.isDefault = true;
            },

            // 楼盘优势功能
            initUEditor() {
                let ue = UE.getEditor('editor',{
                    autoFloatEnabled: false, //是否保持toolbar位置不动
                    elementPathEnabled: false, //是否启用元素路径，默认是true显示
                    initialFrameWidth: 800,
                    toolbars:[[
                        'source', //源代码
                        'undo', //撤销
                        'redo', //重做
                        'indent', //首行缩进
                        'underline', //下划线
                        'formatmatch', //格式刷
                        'selectall', //全选
                        'preview', //预览
                        'horizontal', //分隔线
                        'removeformat', //清除格式
                        'fontsize', //字号
                        'paragraph', //段落格式
                        'justifyleft', //居左对齐
                        'justifyright', //居右对齐
                        'justifycenter', //居中对齐
                        'justifyjustify', //两端对齐
                        'forecolor', //字体颜色
                        'backcolor', //背景色
                        'insertorderedlist', //有序列表
                        'imageleft', //左浮动
                        'imageright', //右浮动
                        'imagecenter', //居中
                        'lineheight', //行间距
                        'inserttable', //插入表格
                        'mergeright', //右合并单元格
                        'mergedown', //下合并单元格
                        'deleterow', //删除行
                        'deletecol', //删除列
                        'splittorows', //拆分成行
                        'splittocols', //拆分成列
                        'splittocells', //完全拆分单元格
                        'deletecaption', //删除表格标题
                        'inserttitle', //插入标题
                        'mergecells', //合并多个单元格
                        'deletetable', //删除表格
                        'insertparagraphbeforetable', //"表格前插入行"
                        'edittable', //表格属性
                        'edittd', //单元格属性
                        'link', //超链接
                        'simpleupload', //图片上传
                        'anchor'
                    ]]
                });
            },
            getEstateAdvantage() {
                let datas = {
                    estateId: this.estateId
                }
                const url = '/estatemanage/getEstateAdvantage';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            let ue = UE.getEditor('editor');
                            ue.ready(function() {
                                ue.execCommand('cleardoc');
                                ue.execCommand('insertHtml', data.result)
                            });
                            //设置当前编辑区域不可编辑
                            ue.setDisabled();
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    console.log("getEstateAdvantage 请求err")
                );
            },
            exportPDFEstateAdvantage() {
                window.open('/estatemanage/downLoadPdf?estateId='+this.estateId+'&&estateName='+this.estateFrom.estateName);
            },
            addOrUpdateEstateAdvantage() {
                if(UE.getEditor('editor').getContent() == ''){
                    this.$message({
                        message: '请输入楼盘优势内容',
                        type: 'warning'
                    });
                    return;
                }
                let datas = {
                    estateId: this.estateId,
                    estateAdvantage: UE.getEditor('editor').getContent()
                }
                this.isAddOrUpdateEstateAdvantage = false;
                const url = '/estatemanage/addOrUpdateEstateAdvantage';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.$message.success('保存成功!');
                        } else {
                            this.$message.error(data.message);
                        }
                        this.getEstateAdvantage();
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    }
                );
            },
            // 禁增 禁删数据初始化
            denyAddFormat(row) {
                return row.denyAdd == true ? "是" : "否";
            },
            denyDeleteFormat(row) {
                return row.denyDelete == true ? "是" : "否";
            },
        },
    })
</script>

</html>