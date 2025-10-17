<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div>
    <!-- 下方表格 -->
    <div class="app-main-middle">

        <el-descriptions :column="1" size="mini" border>
            <el-descriptions-item v-for="item in enumList" :label="item.enumDescription" :key="item.enumID" >
                <div class="tag-group">
                    <el-tag style="margin-right: 10px" v-for="enumItem in enumItemList" :key="enumItem.itemID"
                            type="info" effect="plain" v-if="enumItem.enumID==item.enumID">
                        {{ enumItem.itemName }}
                    </el-tag>
                    <div style="float: right">
                        <el-button v-show="verifyPermissions['hdc.sys-dictionary.estate.edit']" size="mini" type="danger" @click="addBaseInfoInfoVisible(item)">新增</el-button>
                        <el-button v-show="verifyPermissions['hdc.sys-dictionary.estate.edit']" size="mini" type="danger" @click="editBaseInfoInfo(item.enumID)">编辑</el-button>
                    </div>
                </div>
            </el-descriptions-item>
        </el-descriptions>

        <el-dialog @close="editBaseInfoClose" :close-on-click-modal="false" :title='"编辑"+ baseInfoForms[0].enumDescription' :visible.sync="editBaseInfoFormVisible">
            <el-form :model="baseInfoForm" ref="editBaseInfoRef" :rules="baseInfoCheck" v-for="baseInfoForm in baseInfoForms" :key="baseInfoForm.itemID">
                <el-row type="flex">
                    <el-col :span="10">
                        <el-form-item label="显示排序" :label-width="formLabelWidth" prop="sequence">
                            <el-input onkeyup="value=value.replace(/\D|^0/g,'')" v-model="baseInfoForm.sequence" style="width: 50%"></el-input>
                        </el-form-item>
                    </el-col>
                    <el-col :span="12">
                        <el-form-item label="新增字段名" :label-width="formLabelWidth" prop="itemName">
                            <el-input v-model="baseInfoForm.itemName"></el-input>
                        </el-form-item>
                    </el-col>
                    <el-col :span="4" :push="1">
                        <el-button @click.prevent="removeBaseInfoFormItem(baseInfoForm)" size="mini" type="danger" icon="el-icon-delete" circle></el-button>
                    </el-col>
                </el-row>
            </el-form>
            <div slot="footer" style="text-align: center">
                <el-button @click="editBaseInfoCancel()">取消</el-button>
                <el-button type="danger" @click="saveOrUpdateBaseInfoApi(baseInfoForms,false)">确定</el-button>
            </div>
        </el-dialog>
        <el-dialog @close="addBaseInfoClose" :close-on-click-modal="false" :title='"新增"+ baseInfoForms[0].enumDescription' :visible.sync="addBaseInfoFormVisible">
            <el-form :model="baseInfoForm" ref="addBaseInfoRef" :rules="baseInfoCheck" v-for="(baseInfoForm,index) in baseInfoForms" :key="index">
                <el-row type="flex">
                    <el-col :span="10">
                        <el-form-item label="显示排序" :label-width="formLabelWidth" prop="sequence">
                            <el-input onkeyup="value=value.replace(/\D|^0/g,'')" v-model="baseInfoForm.sequence" style="width: 50%"></el-input>
                        </el-form-item>
                    </el-col>
                    <el-col :span="12">
                        <el-form-item label="新增字段名" :label-width="formLabelWidth" prop="itemName">
                            <el-input v-model="baseInfoForm.itemName"></el-input>
                        </el-form-item>
                    </el-col>
                    <el-col :span="4" :push="1">
                        <el-button v-if="index == 0" @click="addBaseInfoFormItem(baseInfoForm)" size="mini" type="danger" icon="el-icon-plus" circle></el-button>
                        <el-button v-if="index > 0" @click.prevent="removeBaseInfoFormItem(baseInfoForm)" size="mini" type="danger" icon="el-icon-delete" circle></el-button>
                    </el-col>
                </el-row>
            </el-form>
            <div slot="footer" style="text-align: center">
                <el-button @click="addBaseInfoFormVisible = false">取消</el-button>
                <el-button type="danger" @click="saveOrUpdateBaseInfoApi(baseInfoForms,true)">确定</el-button>
            </div>
        </el-dialog>

    </div>
</div>