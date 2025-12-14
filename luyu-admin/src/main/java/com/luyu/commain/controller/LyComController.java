package com.luyu.commain.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.luyu.commain.domain.LyCom;
import com.luyu.commain.service.ILyComService;
import com.luyu.common.utils.poi.ExcelUtil;
import com.luyu.common.core.page.TableDataInfo;

/**
 * 机构管理Controller
 * 
 * @author luyu
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/commain/commain")
public class LyComController extends BaseController
{
    @Autowired
    private ILyComService lyComService;

    /**
     * 查询机构管理列表
     */
    @PreAuthorize("@ss.hasPermi('commain:commain:list')")
    @GetMapping("/list")
    public TableDataInfo list(LyCom lyCom)
    {
        startPage();
        List<LyCom> list = lyComService.selectLyComList(lyCom);
        return getDataTable(list);
    }

    /**
     * 导出机构管理列表
     */
    @PreAuthorize("@ss.hasPermi('commain:commain:export')")
    @Log(title = "机构管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LyCom lyCom)
    {
        List<LyCom> list = lyComService.selectLyComList(lyCom);
        ExcelUtil<LyCom> util = new ExcelUtil<LyCom>(LyCom.class);
        util.exportExcel(response, list, "机构管理数据");
    }

    /**
     * 获取机构管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('commain:commain:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(lyComService.selectLyComById(id));
    }

    /**
     * 新增机构管理
     */
    @PreAuthorize("@ss.hasPermi('commain:commain:add')")
    @Log(title = "机构管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LyCom lyCom)
    {
        return toAjax(lyComService.insertLyCom(lyCom));
    }

    /**
     * 修改机构管理
     */
    @PreAuthorize("@ss.hasPermi('commain:commain:edit')")
    @Log(title = "机构管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LyCom lyCom)
    {
        return toAjax(lyComService.updateLyCom(lyCom));
    }

    /**
     * 删除机构管理
     */
    @PreAuthorize("@ss.hasPermi('commain:commain:remove')")
    @Log(title = "机构管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(lyComService.deleteLyComByIds(ids));
    }
}
