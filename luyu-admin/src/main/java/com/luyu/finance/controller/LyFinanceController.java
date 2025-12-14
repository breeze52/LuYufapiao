package com.luyu.finance.controller;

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
import com.luyu.finance.domain.LyFinance;
import com.luyu.finance.service.ILyFinanceService;
import com.luyu.common.utils.poi.ExcelUtil;
import com.luyu.common.core.page.TableDataInfo;

/**
 * 账套管理Controller
 * 
 * @author ruoyi
 * @date 2025-11-03
 */
@RestController
@RequestMapping("/finance/finance")
public class LyFinanceController extends BaseController
{
    @Autowired
    private ILyFinanceService lyFinanceService;

    /**
     * 查询账套管理列表
     */
    @PreAuthorize("@ss.hasPermi('finance:finance:list')")
    @GetMapping("/list")
    public TableDataInfo list(LyFinance lyFinance)
    {
        startPage();
        List<LyFinance> list = lyFinanceService.selectLyFinanceList(lyFinance);
        return getDataTable(list);
    }

    /**
     * 导出账套管理列表
     */
    @PreAuthorize("@ss.hasPermi('finance:finance:export')")
    @Log(title = "账套管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LyFinance lyFinance)
    {
        List<LyFinance> list = lyFinanceService.selectLyFinanceList(lyFinance);
        ExcelUtil<LyFinance> util = new ExcelUtil<LyFinance>(LyFinance.class);
        util.exportExcel(response, list, "账套管理数据");
    }

    /**
     * 获取账套管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('finance:finance:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(lyFinanceService.selectLyFinanceById(id));
    }

    /**
     * 新增账套管理
     */
    @PreAuthorize("@ss.hasPermi('finance:finance:add')")
    @Log(title = "账套管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LyFinance lyFinance)
    {
        return toAjax(lyFinanceService.insertLyFinance(lyFinance));
    }

    /**
     * 修改账套管理
     */
    @PreAuthorize("@ss.hasPermi('finance:finance:edit')")
    @Log(title = "账套管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LyFinance lyFinance)
    {
        return toAjax(lyFinanceService.updateLyFinance(lyFinance));
    }

    /**
     * 删除账套管理
     */
    @PreAuthorize("@ss.hasPermi('finance:finance:remove')")
    @Log(title = "账套管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(lyFinanceService.deleteLyFinanceByIds(ids));
    }
}
