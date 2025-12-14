package com.luyu.commain.mapper;

import java.util.List;
import com.luyu.commain.domain.LyCom;

/**
 * 机构管理Mapper接口
 * 
 * @author luyu
 * @date 2025-10-28
 */
public interface LyComMapper 
{
    /**
     * 查询机构管理
     * 
     * @param id 机构管理主键
     * @return 机构管理
     */
    public LyCom selectLyComById(Long id);

    /**
     * 查询机构管理列表
     * 
     * @param lyCom 机构管理
     * @return 机构管理集合
     */
    public List<LyCom> selectLyComList(LyCom lyCom);

    /**
     * 新增机构管理
     * 
     * @param lyCom 机构管理
     * @return 结果
     */
    public int insertLyCom(LyCom lyCom);

    /**
     * 修改机构管理
     * 
     * @param lyCom 机构管理
     * @return 结果
     */
    public int updateLyCom(LyCom lyCom);

    /**
     * 删除机构管理
     * 
     * @param id 机构管理主键
     * @return 结果
     */
    public int deleteLyComById(Long id);

    /**
     * 批量删除机构管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLyComByIds(Long[] ids);
}
