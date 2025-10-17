http://localhost:8089/swagger-ui.html

全局约束
hdc-common 公用类
        auth 用户信息
        config 配置信息
        rsa 加密相关
        utils 帮助类
hdc-entity
        constants 静态变量
        dto.request 请求实体
        dto.response 响应实体
        po db交互对象（BO先不用）约定 首字母小写
        vo 页面交互对象
hdc-service
        服务端
hdc-site-wap
hdc-site-web
        展示端
hdc-sqlserver
        DB,封装部分功能，如sql语句打印等。

hdc
用户登录 /AuthorizedUser/Login 返回token 存入cookie
hdc-common
AuthUserUtils.getCurrentUserInfo 获取当前用户信息




