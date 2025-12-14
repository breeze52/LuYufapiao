package com.luyu.commain.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.luyu.commain.mapper.LyComMapper;
import com.luyu.commain.domain.LyCom;
import com.luyu.commain.service.ILyComService;

/**
 * 机构管理Service业务层处理
 * 
 * @author luyu
 * @date 2025-10-28
 */
@Service
public class LyComServiceImpl implements ILyComService 
{
    @Autowired
    private LyComMapper lyComMapper;

    /**
     * 查询机构管理
     * 
     * @param id 机构管理主键
     * @return 机构管理
     */
    @Override
    public LyCom selectLyComById(Long id)
    {
        return lyComMapper.selectLyComById(id);
    }

    /**
     * 查询机构管理列表
     * 
     * @param lyCom 机构管理
     * @return 机构管理
     */
    @Override
    public List<LyCom> selectLyComList(LyCom lyCom)
    {
        return lyComMapper.selectLyComList(lyCom);
    }

    /**
     * 新增机构管理
     * 
     * @param lyCom 机构管理
     * @return 结果
     */
    @Override
    public int insertLyCom(LyCom lyCom)
    {
        return lyComMapper.insertLyCom(lyCom);
    }

    /**
     * 修改机构管理
     * 
     * @param lyCom 机构管理
     * @return 结果
     */
    @Override
    public int updateLyCom(LyCom lyCom)
    {
        return lyComMapper.updateLyCom(lyCom);
    }

    /**
     * 批量删除机构管理
     * 
     * @param ids 需要删除的机构管理主键
     * @return 结果
     */
    @Override
    public int deleteLyComByIds(Long[] ids)
    {
        return lyComMapper.deleteLyComByIds(ids);
    }

    /**
     * 删除机构管理信息
     * 
     * @param id 机构管理主键
     * @return 结果
     */
    @Override
    public int deleteLyComById(Long id)
    {
        return lyComMapper.deleteLyComById(id);
    }
}
