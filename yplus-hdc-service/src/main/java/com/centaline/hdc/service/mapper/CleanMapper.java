package com.centaline.hdc.service.mapper;



import com.centaline.hdc.entity.po.clean.CleanPo;
import com.centaline.hdc.entity.po.clean.CleanDataDifferentPo;
import com.centaline.hdc.entity.po.clean.ImportCleanDataPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CleanMapper {

    List<CleanPo> searchClean(@Param("name") String estateNameMatch);

    CleanPo getCleanEstateByEstateID(@Param("id") Integer estateId);

    List<CleanDataDifferentPo> cleanDataDifferent(@Param("estateCode") String estateCode, @Param("contrastType") Integer contrastType, @Param("differentType")Integer differentType, @Param("indexPage") Integer indexPage, @Param("pageSize") Integer pageSize);

    void batchDeleteByEstateCode(@Param("list") List<String> estateCodeList);

    void importCleanData(@Param("list") List<ImportCleanDataPo> list);
}
