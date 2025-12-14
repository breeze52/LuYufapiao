package com.luyu.kehu.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.luyu.kehu.mapper.LyKehuMapper;
import com.luyu.kehu.domain.LyKehu;
import com.luyu.kehu.service.ILyKehuService;

/**
 * 客户信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@Service
public class LyKehuServiceImpl implements ILyKehuService 
{
    @Autowired
    private LyKehuMapper lyKehuMapper;

    /**
     * 查询客户信息
     * 
     * @param id 客户信息主键
     * @return 客户信息
     */
    @Override
    public LyKehu selectLyKehuById(Long id)
    {
        return lyKehuMapper.selectLyKehuById(id);
    }

    /**
     * 查询客户信息列表
     * 
     * @param lyKehu 客户信息
     * @return 客户信息
     */
    @Override
    public List<LyKehu> selectLyKehuList(LyKehu lyKehu)
    {
        return lyKehuMapper.selectLyKehuList(lyKehu);
    }

    /**
     * 新增客户信息
     * 
     * @param lyKehu 客户信息
     * @return 结果
     */
    @Override
    public int insertLyKehu(LyKehu lyKehu)
    {
        return lyKehuMapper.insertLyKehu(lyKehu);
    }

    /**
     * 修改客户信息
     * 
     * @param lyKehu 客户信息
     * @return 结果
     */
    @Override
    public int updateLyKehu(LyKehu lyKehu)
    {
        return lyKehuMapper.updateLyKehu(lyKehu);
    }

    /**
     * 批量删除客户信息
     * 
     * @param ids 需要删除的客户信息主键
     * @return 结果
     */
    @Override
    public int deleteLyKehuByIds(Long[] ids)
    {
        return lyKehuMapper.deleteLyKehuByIds(ids);
    }

    /**
     * 删除客户信息信息
     * 
     * @param id 客户信息主键
     * @return 结果
     */
    @Override
    public int deleteLyKehuById(Long id)
    {
        return lyKehuMapper.deleteLyKehuById(id);
    }
}
