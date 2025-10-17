package com.centaline.hdc.test.filter;


import com.alibaba.dubbo.common.Constants;
import com.centaline.hdc.utils.ConstantUtils;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.*;

/**
 * 获取用户登录token 给与dubbo服务
 * */
@Activate(group = {Constants.CONSUMER}, order = -30000)
public class DubboArgsFilter implements Filter {
    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        RpcContext.getContext().setAttachment(ConstantUtils.WEB_TOKEN,  "eyJhbGciOiJIUzI1NiJ9.eyJ1c2VybmFtZSI6Im1hbmFnZXIiLCJ1c2Vybm8iOiI5OTk5IiwiZXhwIjoxNzM1Mjc3OTA4fQ.IIMhZ-lx_-RhTak-vAcR1KpfZ1ykhjOHS2zN9ilyL6M");
        return invoker.invoke(invocation);
    }
}