package com.luyu.fapiao.mapper;

import java.util.List;
import com.luyu.fapiao.domain.LyFapiao;

/**
 * 发票管理Mapper接口
 * 
 * @author luyu
 * @date 2025-12-10
 */
public interface LyFapiaoMapper 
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
     * 删除发票管理
     * 
     * @param id 发票管理主键
     * @return 结果
     */
    public int deleteLyFapiaoById(Long id);

    /**
     * 批量删除发票管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLyFapiaoByIds(Long[] ids);
}
