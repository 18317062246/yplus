package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.po.baseInfo.ErrorLogPo;
import com.centaline.hdc.entity.po.baseInfo.InterfaceVisitPo;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.ErrorLogDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Locale;


/**
 * 错误日志Service
 * */
@Service
public class ErrorLogService {
    @Autowired
    private ErrorLogDao errorLogDao;
    @Autowired
    private ServiceAppConfig serviceAppConfig;

    /**
     * 枚举搜索
     */
    public Integer addErrorLog(ErrorLogPo po) {
        String ip = "";
        String machineName = "";
        try {
            InetAddress ip4 = Inet4Address.getLocalHost();
            machineName = ip4.getHostName();
            ip = ip4.getHostAddress();
        } catch (UnknownHostException e) {

        }
        po.setClientIP(ip);
        po.setMachineName(machineName);
        po.setCityCode(serviceAppConfig.cityId.toString());
        return errorLogDao.addErrorLog(po);
    }

    /**
     * 添加请求日志
     **/
    public Integer addInterfaceVisit(InterfaceVisitPo po) {
        String ip = "";
        String machineName = "";
        try {
            if (po.getMethodName().toLowerCase(Locale.ROOT).contains("search")
                    || po.getMethodName().toLowerCase(Locale.ROOT).contains("query")
                    || po.getMethodName().toLowerCase(Locale.ROOT).contains("select")
                    || po.getMethodName().toLowerCase(Locale.ROOT).startsWith("get")
                    || po.getMethodName().toLowerCase(Locale.ROOT).startsWith("exist")
                    || po.getMethodName().toLowerCase(Locale.ROOT).startsWith("login")
                    || po.getMethodName().toLowerCase(Locale.ROOT).contains("verifypermissions")
                    || po.getFullName().toLowerCase(Locale.ROOT).contains("iauthorizeduserdubboservice")
            ) {
                po.setResponse("查询请求不记录结果");
            } else {
                InetAddress ip4 = Inet4Address.getLocalHost();
                machineName = ip4.getHostName();
                ip = ip4.getHostAddress();
                po.setClientIP(ip);
                po.setMachineName(machineName);
                po.setCityCode(serviceAppConfig.cityId.toString());
                return errorLogDao.addInterfaceVisit(po);
            }
        } catch (UnknownHostException e) {

        }
        return -1;
    }
}
