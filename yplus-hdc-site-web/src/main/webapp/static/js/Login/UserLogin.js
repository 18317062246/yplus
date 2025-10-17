/// <reference path="../../lib/jquery.min.js" />
$(function () {

    function userLogin () {
        let args={ userNo: $(".UserName").val(), passWord: $(".PassWord").val() };
        $.ajax({
            type: "POST",
            url: "/User/Login",
            dataType: "json",
            contentType : "application/json;charset=utf-8",
            data: JSON.stringify(args),
            success: function (res) {
                if (res.resultNo == 0) {
                    location.href = "/estatemanage/index";
                } else {
                    document.getElementById("ErrorText").innerHTML = res.message;
                    $('#ErrorText').show()
                }
            },
            error: function () {
                document.getElementById("ErrorText").innerHTML = "服务器异常";
                $('#ErrorText').show()
            }
        });
    }

    $("#loginBtn").click(function () {
        if ($(".UserName").val() == "") {
            document.getElementById("ErrorText").innerHTML = "请输入用户名";
            $('#ErrorText').show()
        } else if ($(".PassWord").val() == "") {
            document.getElementById("ErrorText").innerHTML = "请输入密码";
            $('#ErrorText').show()
        } else {
            userLogin();
        }
    });

    $(document).keydown(function (event) {
        if (event.keyCode == 13) {
            userLogin();
        }
    });
});