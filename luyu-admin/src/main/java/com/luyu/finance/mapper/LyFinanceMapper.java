package com.luyu.finance.mapper;

import java.util.List;
import com.luyu.finance.domain.LyFinance;
import com.luyu.finance.domain.LyFinanceSon;

/**
 * 账套管理Mapper接口
 * 
 * @author ruoyi
 * @date 2025-11-03
 */
public interface LyFinanceMapper 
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
     * 删除账套管理
     * 
     * @param id 账套管理主键
     * @return 结果
     */
    public int deleteLyFinanceById(Long id);

    /**
     * 批量删除账套管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLyFinanceByIds(Long[] ids);

    /**
     * 批量删除账套管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLyFinanceSonByIds(Long[] ids);
    
    /**
     * 批量新增账套管理
     * 
     * @param lyFinanceSonList 账套管理列表
     * @return 结果
     */
    public int batchLyFinanceSon(List<LyFinanceSon> lyFinanceSonList);
    

    /**
     * 通过账套管理主键删除账套管理信息
     * 
     * @param id 账套管理ID
     * @return 结果
     */
    public int deleteLyFinanceSonById(Long id);
}
