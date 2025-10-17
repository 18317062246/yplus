var layverify={
    displaynone2:function (obj) {
        $(obj).css("display","none");
        $(obj).find('input').each(function (index,item) {
            var layVerify=$(item).attr("lay-verify");
            console.log("bbb",layVerify)
            if(layVerify!=null){
                if(layVerify!=='requiredclose'){
                    $(item).attr("lay-verify",layVerify+"close");
                }

            }

        })

        $(obj).find('select').each(function (index,item) {
            var layVerify=$(item).attr("lay-verify");
            console.log("bbb",layVerify)
            if(layVerify!=null){
                if(layVerify!=='requiredclose'){
                    $(item).attr("lay-verify",layVerify+"close");
                }

            }

        })
    },

    displayblock2:function (obj) {

        $(obj).find('input').each(function (index,item) {
            var layVerify=$(item).attr("lay-verify");
            console.log("ccc",layVerify)
            if(layVerify!=null){
                $(item).attr("lay-verify",layVerify.replace("close", ""));
            }

        })

        $(obj).find('select').each(function (index,item) {
            var layVerify=$(item).attr("lay-verify");
            console.log("ccc",layVerify)
            if(layVerify!=null){
                $(item).attr("lay-verify",layVerify.replace("close", ""));
            }
        })
        $(obj).css("display","block");
    },

    displaynone:function (obj) {
        $(obj).css("display","none");
        $(obj +" :input").attr("lay-verify","");
        $(obj).attr("lay-verify","");
    },

    displayblock:function (obj) {
        $(obj).css("display","block");
    },

    displayclear:function (obj) {
        $(obj).css("display","");
    },

    addVerifyNumber:function (obj) {
        $(obj).attr("lay-verify","number");
    },

    addVerifyRequired:function (obj) {
        $(obj).attr("lay-verify","required");
    },

    addNumberAndCapitalCharacterVerifyRequired:function (obj) {
        $(obj).attr("lay-verify","NumberAndCapitalCharacter");
    }
}