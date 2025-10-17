package com.centaline.hdc.web.service;

import com.centaline.hdc.dubbo.impl.baseinfo.IThirdBusinessDubboService;
import com.centaline.hdc.entity.constants.HdcServiceUrls;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.PagingResult;
import com.centaline.hdc.entity.dto.request.anjk.SearchCommunityRequest;
import com.centaline.hdc.entity.dto.response.anjk.SearchCommunityResponse;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.web.config.AppConfig;
import com.centaline.hdc.web.utils.RestTemplateUtils;

import org.apache.commons.codec.digest.DigestUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;

@Service
public class CommonService {
    @Resource
    private AppConfig appConfig;

    @DubboReference(interfaceClass = IThirdBusinessDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IThirdBusinessDubboService thirdBusinessDubboService;

    @Autowired
    private RestTemplateUtils restTemplateUtils;

    public DataResult<String> getAnjkClientID(){
        return thirdBusinessDubboService.getAnjukeToken();
    }

    public PagingResult<SearchCommunityResponse.Communities> SearchAnjkCommunity(SearchCommunityRequest searchCommunityRequest) {
        DataResult<String> result=getAnjkClientID();
        if(result==null||result.getResultNo()!=0||result.getResult()==null){
            return PagingResult.Fail("获取安居客token错误");
        }

        Long timeSign = System.currentTimeMillis();
        String str = appConfig.getAnjkClientID() + timeSign +result.getResult();//"95b728c41579500e71a673a13e7c0b17";// refreshTokenResponse.refresh_token;
        String tokenSign = DigestUtils.md5Hex(str);
        String url = String.format("%s?clientId=%s&timeSign=%s&tokenSign=%s&name=%s&size=50",HdcServiceUrls.URL_ANJK_SEARCHCOMMUNITY, appConfig.getAnjkClientID(), timeSign, tokenSign, searchCommunityRequest.getName());
        SearchCommunityResponse searchCommunityResponse = new SearchCommunityResponse();
        searchCommunityResponse = restTemplateUtils.post58(url, null, searchCommunityResponse.getClass());
        if (searchCommunityResponse != null && searchCommunityResponse.getCode() == 200) {
            PagingResult<SearchCommunityResponse.Communities> pagingResult = new PagingResult<>();
            pagingResult.setResultNo(0);
            if (searchCommunityResponse.getDetail() != null) {
                pagingResult.setTotalCount(searchCommunityResponse.getDetail().getTotal_count() == null ? 0 : searchCommunityResponse.getDetail().getTotal_count());
                pagingResult.setData(searchCommunityResponse.getDetail().getCommunities() == null ? new ArrayList<>() : searchCommunityResponse.getDetail().getCommunities());
            }
            return pagingResult;
        } else {
            return PagingResult.Fail(searchCommunityResponse==null?"error": searchCommunityResponse.getMessage());
        }
    }

}
