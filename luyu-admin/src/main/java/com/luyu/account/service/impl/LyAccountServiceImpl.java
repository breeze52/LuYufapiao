package com.luyu.account.service.impl;

import java.util.List;
import com.luyu.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.luyu.account.mapper.LyAccountMapper;
import com.luyu.account.domain.LyAccount;
import com.luyu.account.service.ILyAccountService;

/**
 * 账目记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-11-01
 */
@Service
public class LyAccountServiceImpl implements ILyAccountService 
{
    @Autowired
    private LyAccountMapper lyAccountMapper;

    /**
     * 查询账目记录
     * 
     * @param id 账目记录主键
     * @return 账目记录
     */
    @Override
    public LyAccount selectLyAccountById(Long id)
    {
        return lyAccountMapper.selectLyAccountById(id);
    }

    /**
     * 查询账目记录列表
     * 
     * @param lyAccount 账目记录
     * @return 账目记录
     */
    @Override
    public List<LyAccount> selectLyAccountList(LyAccount lyAccount)
    {
        return lyAccountMapper.selectLyAccountList(lyAccount);
    }

    /**
     * 新增账目记录
     * 
     * @param lyAccount 账目记录
     * @return 结果
     */
    @Override
    public int insertLyAccount(LyAccount lyAccount)
    {
        lyAccount.setCreateTime(DateUtils.getNowDate());
        return lyAccountMapper.insertLyAccount(lyAccount);
    }

    /**
     * 修改账目记录
     * 
     * @param lyAccount 账目记录
     * @return 结果
     */
    @Override
    public int updateLyAccount(LyAccount lyAccount)
    {
        lyAccount.setUpdateTime(DateUtils.getNowDate());
        return lyAccountMapper.updateLyAccount(lyAccount);
    }

    /**
     * 批量删除账目记录
     * 
     * @param ids 需要删除的账目记录主键
     * @return 结果
     */
    @Override
    public int deleteLyAccountByIds(Long[] ids)
    {
        return lyAccountMapper.deleteLyAccountByIds(ids);
    }

    /**
     * 删除账目记录信息
     * 
     * @param id 账目记录主键
     * @return 结果
     */
    @Override
    public int deleteLyAccountById(Long id)
    {
        return lyAccountMapper.deleteLyAccountById(id);
    }
}
