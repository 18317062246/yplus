<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<el-header style="height: 40px; background-color: #FFFFFF;padding: 0px">
    <div style="display: flex;width: 100%">
        <div style="display: flex;align-items: center;width: 85%;margin-left: 20px">
            <img src="/static/img/maxPic.png" style="width: 40px">
        </div>
        <div style="display: flex;align-items: center;justify-content: space-around;width: 15%">
            <el-avatar icon="el-icon-user-solid" size="small" style="font-size: 18px !important"></el-avatar>
            <span class="menu_username"></span>
            <el-divider direction="vertical"></el-divider>
            <el-button style="font-size: 12px;" type="text" @click="userLogout">退出</el-button>
        </div>
    </div>
</el-header>