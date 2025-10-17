<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <script type="text/javascript" charset="utf-8" src="/static/ueditor/ueditor.config.js"></script>
    <script type="text/javascript" charset="utf-8" src="/static/ueditor/ueditor.all.js"></script>
    <script type="text/javascript" charset="utf-8" src="/static/ueditor/lang/zh-cn/zh-cn.js"></script>
    <title>学校管理</title>
    <jsp:include page="../include/headNew.jsp"/>
    <style>
        .el-select .el-input {
            width: 130px;
        }
        #adclass .el-form-item{
            margin-top: 10px;
            margin-bottom:0;!important;
        }
    </style>
</head>
<body>
<div id="app">
    <el-container>
        <el-header style="height: 30px;">
            <img src="/static/img/maxPic.png" style="width: 40px">
        </el-header>
        <el-container class="el-container">
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <el-main class="app-main">
                    <div>
                        <div class="app-main-top">
                            <span class="header-search-left">
                                <c:if test="${type == 'view'}">预览</c:if><c:if test="${type == 'add'}">新增</c:if><c:if test="${type == 'edit'}">编辑</c:if><b>${school.result.schoolName}</b>学校招生简章
                            </span>
                        </div>
                        <!-- 各种表单选择框 -->
                        <div class="app-main-head">
                            <span style="color: red; font-size: 12px;">*</span>
                            <span style="font-size: 12px;">选择年份</span>
                            <div style="display: inline-block;">
                                <div class="container">
                                    <div class="block">
                                        <el-date-picker
                                                v-model="guideYear"
                                                type="year"
                                                placeholder="选择年"
                                                size="mini"
                                                value-format="yyyy"
                                                <c:if test="${type == 'view'}">
                                                :disabled=unlock
                                                </c:if>
                                        >
                                        </el-date-picker>
                                    </div>
                                </div>
                            </div>

                        </div>
                        <!-- 下方表格 -->
                        <div class="app-main-middle">
                            <span style="color: red; font-size: 12px;">*</span>
                            <span style="font-size: 12px;">
                                <c:if test="${type == 'view'}">预览</c:if><c:if test="${type == 'add'}">新增</c:if><c:if test="${type == 'edit'}">编辑</c:if>内容</span>
                            <script id="editor" type="text/plain" style="width:1024px;height:500px;"></script>
                        </div>
                        <el-button :disabled="schoolAdmissionsEditBtn" type="danger" @click="edit_zsjz_btn" size="mini" v-if="type =='edit' && !unlock">保存</el-button>
<%--                        <el-button type="danger" @click="unlocks" size="mini" v-if="unlock">编辑</el-button>--%>
                        <el-button type="danger" @click="close_btn" size="mini" v-if="unlock">关闭</el-button>

                        <el-button :disabled="schoolAdmissionsSaveBtn" type="danger" @click="add_zsjz_btn" size="mini" v-if="type == 'add'">保存</el-button>
                    </div>
                </el-main>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>

<script>
    new Vue({
        el: '#app',
        data() {
            return {
                schoolAdmissionsEditBtn: false,
                schoolAdmissionsSaveBtn: false,
                admissionsID:'${data.admissionsID}',
                guideYear:'${data.guideYear}',
                type:'${type}',
                unlock:${type == 'view'},
                schoolID:'${school.result.schoolID}',
                pickedIndex: 4,
                menus: [],
            }
        },
        mounted() {
            this.initUeditor()
            getNavigationForAPlus().then(res=>{
                this.menus =res
            });
        },

        methods: {
            initUeditor(){
                let ue = UE.getEditor('editor',{
                    autoFloatEnabled:false,//是否保持toolbar位置不懂
                    elementPathEnabled : false,　　//是否启用元素路径，默认是true显示
                    initialFrameWidth:900,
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
                        'insertvideo',//视频上传
                        'anchor'
                    ]]
                });
                let t = setInterval(function() {
                    UE.getEditor('editor').execCommand('insertHtml', ${data.description})
                    if('${type}' == 'view'){
                        UE.getEditor('editor').setDisabled('fullscreen');
                    }
                    clearInterval(t);
                }, 1000);

            },

            unlocks(){
                UE.getEditor('editor').setEnabled();
                this.unlock = false;
                this.type = 'edit';
            },

            close_btn(){
                window.close();
            },

            add_zsjz_btn() {
                if(this.guideYear == ''){
                    this.$message({
                        message: '请选择简章年份',
                        type: 'warning'
                    });
                    return;
                }
                if(UE.getEditor('editor').getContent() == ''){
                    this.$message({
                        message: '请输入简章内容',
                        type: 'warning'
                    });
                    return;
                }
                let data = {
                    model: {
                        description: UE.getEditor('editor').getContent(),
                        guideYear: this.guideYear,
                        schoolID: this.schoolID
                    }
                }
                this.schoolAdmissionsSaveBtn = true;
                const url = '/school/addSchoolAdmissions';
                axios.post(url, data).then(
                    response => {
                        this.$message({
                            message: '添加成功',
                            type: 'success'
                        });
                        setTimeout(this.closeWindow,1500);
                    }
                ).catch(
                    response => {
                        this.$message({
                            message: '请求失败',
                            type: 'success'
                        });
                    },
                );
            },
            hoverEven(data) {
                this.pickedIndex = data;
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
            edit_zsjz_btn(){
                if(!this.guideYear){
                    this.$message({
                        message: '请选择简章年份',
                        type: 'warning'
                    });
                    return;
                }
                if(UE.getEditor('editor').getContent() == ''){
                    this.$message({
                        message: '请输入简章内容',
                        type: 'warning'
                    });
                    return;
                }
                let datas={
                    model: {
                        admissionsID : this.admissionsID,
                        description : UE.getEditor('editor').getContent(),
                        guideYear : this.guideYear
                    }
                };
                this.$confirm('确定要修改当前信息吗？')
                    .then(_ => {
                        this.schoolAdmissionsEditBtn = true;
                        const url = '/school/updateSchoolAdmissions';
                        axios.post(url, datas).then(
                            response => {
                                this.$message({
                                    message: '编辑成功！',
                                    type: 'success'
                                });
                                setTimeout(this.closeWindow,1500);
                            }
                        ).catch(
                            response => {
                                this.$message.error("请求失败")
                            },
                        );
                    })
                    .catch(_ => {});
            },
            closeWindow(){
                window.location.href = "/school/index"
            }
        },
    })
</script>

</html>