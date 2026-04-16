package org.dromara.system.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.SysFileZipBo;
import org.dromara.system.domain.vo.SysFileZipVo;
import org.dromara.system.domain.SysFileZip;
import org.dromara.system.mapper.SysFileZipMapper;
import org.dromara.system.service.ISysFileZipService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 打包历史Service业务层处理
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SysFileZipServiceImpl implements ISysFileZipService {

    private final SysFileZipMapper baseMapper;

    /**
     * 查询打包历史
     *
     * @param id 主键
     * @return 打包历史
     */
    @Override
    public SysFileZipVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询打包历史列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 打包历史分页列表
     */
    @Override
    public TableDataInfo<SysFileZipVo> queryPageList(SysFileZipBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysFileZip> lqw = buildQueryWrapper(bo);
        Page<SysFileZipVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的打包历史列表
     *
     * @param bo 查询条件
     * @return 打包历史列表
     */
    @Override
    public List<SysFileZipVo> queryList(SysFileZipBo bo) {
        LambdaQueryWrapper<SysFileZip> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysFileZip> buildQueryWrapper(SysFileZipBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysFileZip> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SysFileZip::getId);
        lqw.eq(bo.getStartDate() != null, SysFileZip::getStartDate, bo.getStartDate());
        lqw.eq(bo.getEndDate() != null, SysFileZip::getEndDate, bo.getEndDate());
        lqw.eq(bo.getStatus() != null, SysFileZip::getStatus, bo.getStatus());
        lqw.eq(bo.getFileSize() != null, SysFileZip::getFileSize, bo.getFileSize());
        lqw.eq(StringUtils.isNotBlank(bo.getFileUrl()), SysFileZip::getFileUrl, bo.getFileUrl());
        lqw.eq(StringUtils.isNotBlank(bo.getFileMd5()), SysFileZip::getFileMd5, bo.getFileMd5());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), SysFileZip::getType, bo.getType());
        return lqw;
    }

    /**
     * 新增打包历史
     *
     * @param bo 打包历史
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysFileZipBo bo) {
        SysFileZip add = MapstructUtils.convert(bo, SysFileZip.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改打包历史
     *
     * @param bo 打包历史
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysFileZipBo bo) {
        SysFileZip update = MapstructUtils.convert(bo, SysFileZip.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysFileZip entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除打包历史信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
