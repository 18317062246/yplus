<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>用户登录</title>
    <link rel="stylesheet" href="/static/css/login.css">
    <script src="/static/lib/jquery.min.js"></script>
    <script src="/static/lib/layui-v2.6.8/layui.js"></script>
    <script src="/static/js/Login/UserLogin.js"></script>
</head>
<body>
<div id="shangpu">
    <div class="login-content">
        <div class="login">
            <div class="login-ifno">
                <img src="/static/img/max.png" alt="" class="info-log">
                <img src="/static/img/login-text.png" alt="" class="info-img">
            </div>
            <div class="login-body">
                <div class="login-box">
                    <div class="el-tabs">
                        <div class="el-tabs__header">
                            <div class="el-tabs__nav-wrap">
                                <div class="el-tabs__nav-scroll">
                                    <div class="tablist">
                                        <div class="el-tabs__active-bar">

                                        </div>
                                        <div id="tab-first" class="el-tabs__item">
                                            用户名登录
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="el-tabs__content">
                            <div class="el-tab-pane">
                                <form class="el-form">
                                    <div class="el-form-item">
                                        <label>用户名</label>
                                        <div class="el-form-item__content">
                                            <input class="el-autocomplete UserName" placeholder="请输入账号" type="text">
                                        </div>
                                    </div>
                                    <div class="el-form-item mt-1">
                                        <label>密码</label>
                                        <div class="el-form-item__label">
                                            <input class="el-autocomplete PassWord" placeholder="请输入账号密码" type="password">
                                        </div>
                                        <span class="error" id="ErrorText">登录失败！</span>
                                    </div>
                                    <button type="button" class="el-button" id="loginBtn">登录</button>
                                </form>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="footer">
                    <div class="tolink-tag">
                        <a href="javascript:;">中原官网</a>
                        <span></span>
                        <a href="javascript:;">移动A+</a>
                        <span></span>
                        <a href="javascript:;">深圳中原</a>
                        <span></span>
                        <a href="javascript:;">客服邮箱</a>
                    </div>
                    <div>
                        Copyright © 2022 中原集团 版权所有
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>