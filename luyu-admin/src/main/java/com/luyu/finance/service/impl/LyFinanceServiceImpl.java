package com.luyu.finance.service.impl;

import java.util.List;
import com.luyu.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.luyu.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.luyu.finance.domain.LyFinanceSon;
import com.luyu.finance.mapper.LyFinanceMapper;
import com.luyu.finance.domain.LyFinance;
import com.luyu.finance.service.ILyFinanceService;

/**
 * 账套管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-11-03
 */
@Service
public class LyFinanceServiceImpl implements ILyFinanceService 
{
    @Autowired
    private LyFinanceMapper lyFinanceMapper;

    /**
     * 查询账套管理
     * 
     * @param id 账套管理主键
     * @return 账套管理
     */
    @Override
    public LyFinance selectLyFinanceById(Long id)
    {
        return lyFinanceMapper.selectLyFinanceById(id);
    }

    /**
     * 查询账套管理列表
     * 
     * @param lyFinance 账套管理
     * @return 账套管理
     */
    @Override
    public List<LyFinance> selectLyFinanceList(LyFinance lyFinance)
    {
        return lyFinanceMapper.selectLyFinanceList(lyFinance);
    }

    /**
     * 新增账套管理
     * 
     * @param lyFinance 账套管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertLyFinance(LyFinance lyFinance)
    {
        lyFinance.setCreateTime(DateUtils.getNowDate());
        int rows = lyFinanceMapper.insertLyFinance(lyFinance);
        insertLyFinanceSon(lyFinance);
        return rows;
    }

    /**
     * 修改账套管理
     * 
     * @param lyFinance 账套管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateLyFinance(LyFinance lyFinance)
    {
        lyFinance.setUpdateTime(DateUtils.getNowDate());
        lyFinanceMapper.deleteLyFinanceSonById(lyFinance.getId());
        insertLyFinanceSon(lyFinance);
        return lyFinanceMapper.updateLyFinance(lyFinance);
    }

    /**
     * 批量删除账套管理
     * 
     * @param ids 需要删除的账套管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteLyFinanceByIds(Long[] ids)
    {
        lyFinanceMapper.deleteLyFinanceSonByIds(ids);
        return lyFinanceMapper.deleteLyFinanceByIds(ids);
    }

    /**
     * 删除账套管理信息
     * 
     * @param id 账套管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteLyFinanceById(Long id)
    {
        lyFinanceMapper.deleteLyFinanceSonById(id);
        return lyFinanceMapper.deleteLyFinanceById(id);
    }

    /**
     * 新增账套管理信息
     * 
     * @param lyFinance 账套管理对象
     */
    public void insertLyFinanceSon(LyFinance lyFinance)
    {
        List<LyFinanceSon> lyFinanceSonList = lyFinance.getLyFinanceSonList();
        Long id = lyFinance.getId();
        if (StringUtils.isNotNull(lyFinanceSonList))
        {
            List<LyFinanceSon> list = new ArrayList<LyFinanceSon>();
            for (LyFinanceSon lyFinanceSon : lyFinanceSonList)
            {
                lyFinanceSon.setId(id);
                list.add(lyFinanceSon);
            }
            if (list.size() > 0)
            {
                lyFinanceMapper.batchLyFinanceSon(list);
            }
        }
    }
}
