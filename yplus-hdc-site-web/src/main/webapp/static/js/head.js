$(document).ready(function() {
    $.ajax({
        type: "Get",
        url: "/common/getHead",
        success: function (res) {
            if (res.resultNo == 0) {
                 $(".menu_username").html(res.result.userName);
            }
        }
    });
});

// http request 拦截器
axios.interceptors.request.use(
    (config) => {
        config.headers['X-Requested-With'] = 'XMLHttpRequest' ;
        return config;
    },
    (err) => {
        return Promise.reject(err);
    }
);
