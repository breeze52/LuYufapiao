package com.luyu.account.controller;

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
import com.luyu.account.domain.LyAccount;
import com.luyu.account.service.ILyAccountService;
import com.luyu.common.utils.poi.ExcelUtil;
import com.luyu.common.core.page.TableDataInfo;

/**
 * 账目记录Controller
 * 
 * @author ruoyi
 * @date 2025-11-01
 */
@RestController
@RequestMapping("/account/account")
public class LyAccountController extends BaseController
{
    @Autowired
    private ILyAccountService lyAccountService;

    /**
     * 查询账目记录列表
     */
    @PreAuthorize("@ss.hasPermi('account:account:list')")
    @GetMapping("/list")
    public TableDataInfo list(LyAccount lyAccount)
    {
        startPage();
        List<LyAccount> list = lyAccountService.selectLyAccountList(lyAccount);
        return getDataTable(list);
    }

    /**
     * 导出账目记录列表
     */
    @PreAuthorize("@ss.hasPermi('account:account:export')")
    @Log(title = "账目记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LyAccount lyAccount)
    {
        List<LyAccount> list = lyAccountService.selectLyAccountList(lyAccount);
        ExcelUtil<LyAccount> util = new ExcelUtil<LyAccount>(LyAccount.class);
        util.exportExcel(response, list, "账目记录数据");
    }

    /**
     * 获取账目记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('account:account:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(lyAccountService.selectLyAccountById(id));
    }

    /**
     * 新增账目记录
     */
    @PreAuthorize("@ss.hasPermi('account:account:add')")
    @Log(title = "账目记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LyAccount lyAccount)
    {
        return toAjax(lyAccountService.insertLyAccount(lyAccount));
    }

    /**
     * 修改账目记录
     */
    @PreAuthorize("@ss.hasPermi('account:account:edit')")
    @Log(title = "账目记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LyAccount lyAccount)
    {
        return toAjax(lyAccountService.updateLyAccount(lyAccount));
    }

    /**
     * 删除账目记录
     */
    @PreAuthorize("@ss.hasPermi('account:account:remove')")
    @Log(title = "账目记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(lyAccountService.deleteLyAccountByIds(ids));
    }
}
