package com.luyu.fapiao.controller;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.xml.transform.Result;
import java.util.Map;
import java.util.HashMap;


import com.luyu.fapiao.domain.Dict;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.luyu.common.annotation.Log;
import com.luyu.common.core.controller.BaseController;
import com.luyu.common.core.domain.AjaxResult;
import com.luyu.common.enums.BusinessType;
import com.luyu.fapiao.domain.LyFapiao;
import com.luyu.fapiao.service.ILyFapiaoService;
import com.luyu.common.utils.poi.ExcelUtil;
import com.luyu.common.core.page.TableDataInfo;

import static com.luyu.common.core.domain.AjaxResult.success;

/**
 * 发票管理Controller
 * 
 * @author luyu
 * @date 2025-12-10
 */
@RestController
@RequestMapping("/fapiao/fapiao")

public class LyFapiaoController extends BaseController
{

    @Autowired
    private ILyFapiaoService lyFapiaoService;

    /**
     * 查询发票管理列表
     */
    @PreAuthorize("@ss.hasPermi('fapiao:fapiao:list')")
    @GetMapping("/list")
    public TableDataInfo list(LyFapiao lyFapiao)
    {
        startPage();
        List<LyFapiao> list = lyFapiaoService.selectLyFapiaoList(lyFapiao);
        return getDataTable(list);
    }

    /**
     * 导出发票管理列表
     */
    @PreAuthorize("@ss.hasPermi('fapiao:fapiao:export')")
    @Log(title = "发票管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LyFapiao lyFapiao)
    {
        List<LyFapiao> list = lyFapiaoService.selectLyFapiaoList(lyFapiao);
        ExcelUtil<LyFapiao> util = new ExcelUtil<LyFapiao>(LyFapiao.class);
        util.exportExcel(response, list, "发票管理数据");
    }

    /**
     * 获取发票管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('fapiao:fapiao:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(lyFapiaoService.selectLyFapiaoById(id));
    }

    /**
     * 新增发票管理
     */
    @PreAuthorize("@ss.hasPermi('fapiao:fapiao:add')")
    @Log(title = "发票管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LyFapiao lyFapiao)
    {
        return toAjax(lyFapiaoService.insertLyFapiao(lyFapiao));
    }

    /**
     * 修改发票管理
     */
    @PreAuthorize("@ss.hasPermi('fapiao:fapiao:edit')")
    @Log(title = "发票管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LyFapiao lyFapiao)
    {
        return toAjax(lyFapiaoService.updateLyFapiao(lyFapiao));
    }

    /**
     * 删除发票管理
     */
    @PreAuthorize("@ss.hasPermi('fapiao:fapiao:remove')")
    @Log(title = "发票管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(lyFapiaoService.deleteLyFapiaoByIds(ids));
    }
};