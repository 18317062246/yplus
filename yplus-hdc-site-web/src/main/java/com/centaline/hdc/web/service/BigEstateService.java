package com.centaline.hdc.web.service;


import com.centaline.hdc.dubbo.impl.estate.IEstateDubboService;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.web.utils.RestTemplateUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class BigEstateService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    @Autowired
    private DictionaryService dictionaryService;

    @DubboReference(interfaceClass = IEstateDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEstateDubboService estateDubboService;

}
