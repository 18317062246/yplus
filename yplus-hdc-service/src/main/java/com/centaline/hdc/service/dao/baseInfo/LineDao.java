package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.service.impl.IBaseDao;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.dto.request.line.CheckLineNameRequest;
import com.centaline.hdc.entity.po.baseInfo.LinePo;
import com.centaline.hdc.entity.po.criteria.LineCriteria;
import com.centaline.hdc.service.mapper.LineMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class LineDao implements IBaseDao<LinePo, Integer> {

    @Resource
    private LineMapper lineMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 添加地铁线信息
     */
    @Override
    public LinePo insert(LinePo t) {
        t.setCreateTime(new Date());
        Integer result = lineMapper.insert(t);
        return result > 0 ? t : null;
    }

    @Override
    public Integer markForDelete(Integer s) {
        return null;
    }

    /**
     * 更新地铁线信息
     */
    @Override
    public Integer updateById(LinePo t) {
        t.setUpdateTime(new Date());
        return lineMapper.updateById(t);
    }
    /**
     * 根据地铁线ID查找地铁线
     **/
    @Override
    public LinePo getById(Integer s) {
        return lineMapper.getById(s);
    }

    /**
     * 检查地铁线名字是否存在
     * */
    public Boolean checkLineName(CheckLineNameRequest request) {
        Integer checkName = lineMapper.checkLineName(request.getLineName(),request.getLineId(),request.getCityId());
        return checkName == 0;
    }

    /**
     * 根据城市查询地铁线
     */
    public Integer getByCityAndLine(LinePo linePo) {
        return lineMapper.getByCityAndLine(linePo);
    }

    /**
     * 根据地铁线id列表批量删除地铁线
     */
    public Integer batchDeleteLine(List<Integer> list) {
        return lineMapper.batchDeleteLine(list);
    }

    /**
     * 数据验证&去重
     */
    public List<Integer> filterIds(List<Integer> collect) {
        return lineMapper.filterIds(collect);
    }

    /**
     * 检查是否可删除
     */
    public List<String>  checkDelete(List<Integer> ids) {
        return  lineMapper.checkDelete(ids);
    }

    /**
     * 搜索地铁线
     */
    public List<LinePo> SearchByCriteria(LineCriteria request){
        return  lineMapper.searchByCriteria(request);
    }

    public PageInfo<LinePo> SearchByCriteriaPage(LineCriteria request){
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<LinePo> resultList = lineMapper.searchByCriteria(request);
        PageInfo<LinePo> pageResult = new PageInfo<LinePo>(resultList);
        return  pageResult;
    }

    public List<LinePo> selectByIds(List<Integer> collect){
        return  lineMapper.selectByIds(collect);
    }
}
