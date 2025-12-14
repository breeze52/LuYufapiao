package com.luyu.kehu.controller;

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
import com.luyu.kehu.domain.LyKehu;
import com.luyu.kehu.service.ILyKehuService;
import com.luyu.common.utils.poi.ExcelUtil;
import com.luyu.common.core.page.TableDataInfo;

/**
 * 客户信息Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/kehu/kehu")
public class LyKehuController extends BaseController
{
    @Autowired
    private ILyKehuService lyKehuService;

    /**
     * 查询客户信息列表
     */
    @PreAuthorize("@ss.hasPermi('kehu:kehu:list')")
    @GetMapping("/list")
    public TableDataInfo list(LyKehu lyKehu)
    {
        startPage();
        List<LyKehu> list = lyKehuService.selectLyKehuList(lyKehu);
        return getDataTable(list);
    }

    /**
     * 导出客户信息列表
     */
    @PreAuthorize("@ss.hasPermi('kehu:kehu:export')")
    @Log(title = "客户信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LyKehu lyKehu)
    {
        List<LyKehu> list = lyKehuService.selectLyKehuList(lyKehu);
        ExcelUtil<LyKehu> util = new ExcelUtil<LyKehu>(LyKehu.class);
        util.exportExcel(response, list, "客户信息数据");
    }

    /**
     * 获取客户信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('kehu:kehu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(lyKehuService.selectLyKehuById(id));
    }

    /**
     * 新增客户信息
     */
    @PreAuthorize("@ss.hasPermi('kehu:kehu:add')")
    @Log(title = "客户信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LyKehu lyKehu)
    {
        return toAjax(lyKehuService.insertLyKehu(lyKehu));
    }

    /**
     * 修改客户信息
     */
    @PreAuthorize("@ss.hasPermi('kehu:kehu:edit')")
    @Log(title = "客户信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LyKehu lyKehu)
    {
        return toAjax(lyKehuService.updateLyKehu(lyKehu));
    }

    /**
     * 删除客户信息
     */
    @PreAuthorize("@ss.hasPermi('kehu:kehu:remove')")
    @Log(title = "客户信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(lyKehuService.deleteLyKehuByIds(ids));
    }
}
