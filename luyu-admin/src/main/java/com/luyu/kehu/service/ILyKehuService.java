package com.luyu.kehu.service;

import java.util.List;
import com.luyu.kehu.domain.LyKehu;

/**
 * 客户信息Service接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface ILyKehuService 
{
    /**
     * 查询客户信息
     * 
     * @param id 客户信息主键
     * @return 客户信息
     */
    public LyKehu selectLyKehuById(Long id);

    /**
     * 查询客户信息列表
     * 
     * @param lyKehu 客户信息
     * @return 客户信息集合
     */
    public List<LyKehu> selectLyKehuList(LyKehu lyKehu);

    /**
     * 新增客户信息
     * 
     * @param lyKehu 客户信息
     * @return 结果
     */
    public int insertLyKehu(LyKehu lyKehu);

    /**
     * 修改客户信息
     * 
     * @param lyKehu 客户信息
     * @return 结果
     */
    public int updateLyKehu(LyKehu lyKehu);

    /**
     * 批量删除客户信息
     * 
     * @param ids 需要删除的客户信息主键集合
     * @return 结果
     */
    public int deleteLyKehuByIds(Long[] ids);

    /**
     * 删除客户信息信息
     * 
     * @param id 客户信息主键
     * @return 结果
     */
    public int deleteLyKehuById(Long id);
}
