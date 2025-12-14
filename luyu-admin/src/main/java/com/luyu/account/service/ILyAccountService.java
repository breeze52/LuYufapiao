package com.luyu.account.service;

import java.util.List;
import com.luyu.account.domain.LyAccount;

/**
 * 账目记录Service接口
 * 
 * @author ruoyi
 * @date 2025-11-01
 */
public interface ILyAccountService 
{
    /**
     * 查询账目记录
     * 
     * @param id 账目记录主键
     * @return 账目记录
     */
    public LyAccount selectLyAccountById(Long id);

    /**
     * 查询账目记录列表
     * 
     * @param lyAccount 账目记录
     * @return 账目记录集合
     */
    public List<LyAccount> selectLyAccountList(LyAccount lyAccount);

    /**
     * 新增账目记录
     * 
     * @param lyAccount 账目记录
     * @return 结果
     */
    public int insertLyAccount(LyAccount lyAccount);

    /**
     * 修改账目记录
     * 
     * @param lyAccount 账目记录
     * @return 结果
     */
    public int updateLyAccount(LyAccount lyAccount);

    /**
     * 批量删除账目记录
     * 
     * @param ids 需要删除的账目记录主键集合
     * @return 结果
     */
    public int deleteLyAccountByIds(Long[] ids);

    /**
     * 删除账目记录信息
     * 
     * @param id 账目记录主键
     * @return 结果
     */
    public int deleteLyAccountById(Long id);
}
