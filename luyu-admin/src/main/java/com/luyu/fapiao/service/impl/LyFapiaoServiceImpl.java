package com.luyu.fapiao.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.luyu.fapiao.mapper.LyFapiaoMapper;
import com.luyu.fapiao.domain.LyFapiao;
import com.luyu.fapiao.service.ILyFapiaoService;

/**
 * 发票管理Service业务层处理
 * 
 * @author luyu
 * @date 2025-12-10
 */
@Service
public class LyFapiaoServiceImpl implements ILyFapiaoService 
{
    @Autowired
    private LyFapiaoMapper lyFapiaoMapper;

    /**
     * 查询发票管理
     * 
     * @param id 发票管理主键
     * @return 发票管理
     */
    @Override
    public LyFapiao selectLyFapiaoById(Long id)
    {
        return lyFapiaoMapper.selectLyFapiaoById(id);
    }

    /**
     * 查询发票管理列表
     * 
     * @param lyFapiao 发票管理
     * @return 发票管理
     */
    @Override
    public List<LyFapiao> selectLyFapiaoList(LyFapiao lyFapiao)
    {
        return lyFapiaoMapper.selectLyFapiaoList(lyFapiao);
    }

    /**
     * 新增发票管理
     * 
     * @param lyFapiao 发票管理
     * @return 结果
     */
    @Override
    public int insertLyFapiao(LyFapiao lyFapiao)
    {
        return lyFapiaoMapper.insertLyFapiao(lyFapiao);
    }

    /**
     * 修改发票管理
     * 
     * @param lyFapiao 发票管理
     * @return 结果
     */
    @Override
    public int updateLyFapiao(LyFapiao lyFapiao)
    {
        return lyFapiaoMapper.updateLyFapiao(lyFapiao);
    }

    /**
     * 批量删除发票管理
     * 
     * @param ids 需要删除的发票管理主键
     * @return 结果
     */
    @Override
    public int deleteLyFapiaoByIds(Long[] ids)
    {
        return lyFapiaoMapper.deleteLyFapiaoByIds(ids);
    }

    /**
     * 删除发票管理信息
     * 
     * @param id 发票管理主键
     * @return 结果
     */
    @Override
    public int deleteLyFapiaoById(Long id)
    {
        return lyFapiaoMapper.deleteLyFapiaoById(id);
    }
}
