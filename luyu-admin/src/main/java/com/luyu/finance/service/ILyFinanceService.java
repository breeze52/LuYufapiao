package com.luyu.finance.service;

import java.util.List;
import com.luyu.finance.domain.LyFinance;

/**
 * 账套管理Service接口
 * 
 * @author ruoyi
 * @date 2025-11-03
 */
public interface ILyFinanceService 
{
    /**
     * 查询账套管理
     * 
     * @param id 账套管理主键
     * @return 账套管理
     */
    public LyFinance selectLyFinanceById(Long id);

    /**
     * 查询账套管理列表
     * 
     * @param lyFinance 账套管理
     * @return 账套管理集合
     */
    public List<LyFinance> selectLyFinanceList(LyFinance lyFinance);

    /**
     * 新增账套管理
     * 
     * @param lyFinance 账套管理
     * @return 结果
     */
    public int insertLyFinance(LyFinance lyFinance);

    /**
     * 修改账套管理
     * 
     * @param lyFinance 账套管理
     * @return 结果
     */
    public int updateLyFinance(LyFinance lyFinance);

    /**
     * 批量删除账套管理
     * 
     * @param ids 需要删除的账套管理主键集合
     * @return 结果
     */
    public int deleteLyFinanceByIds(Long[] ids);

    /**
     * 删除账套管理信息
     * 
     * @param id 账套管理主键
     * @return 结果
     */
    public int deleteLyFinanceById(Long id);
}
