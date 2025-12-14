package com.luyu.fapiao.service;

import java.util.List;
import com.luyu.fapiao.domain.LyFapiao;

/**
 * 发票管理Service接口
 * 
 * @author luyu
 * @date 2025-12-10
 */
public interface ILyFapiaoService 
{
    /**
     * 查询发票管理
     * 
     * @param id 发票管理主键
     * @return 发票管理
     */
    public LyFapiao selectLyFapiaoById(Long id);

    /**
     * 查询发票管理列表
     * 
     * @param lyFapiao 发票管理
     * @return 发票管理集合
     */
    public List<LyFapiao> selectLyFapiaoList(LyFapiao lyFapiao);

    /**
     * 新增发票管理
     * 
     * @param lyFapiao 发票管理
     * @return 结果
     */
    public int insertLyFapiao(LyFapiao lyFapiao);

    /**
     * 修改发票管理
     * 
     * @param lyFapiao 发票管理
     * @return 结果
     */
    public int updateLyFapiao(LyFapiao lyFapiao);

    /**
     * 批量删除发票管理
     * 
     * @param ids 需要删除的发票管理主键集合
     * @return 结果
     */
    public int deleteLyFapiaoByIds(Long[] ids);

    /**
     * 删除发票管理信息
     * 
     * @param id 发票管理主键
     * @return 结果
     */
    public int deleteLyFapiaoById(Long id);

    List<LyFapiao> list();
}
