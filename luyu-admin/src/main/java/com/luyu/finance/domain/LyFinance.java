package com.luyu.finance.domain;

import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.luyu.common.annotation.Excel;
import com.luyu.common.core.domain.BaseEntity;

/**
 * 账套管理对象 ly_finance
 * 
 * @author ruoyi
 * @date 2025-11-03
 */
public class LyFinance extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 所属公司 */
    @Excel(name = "所属公司")
    private String comname;

    /** 所属部门 */
    @Excel(name = "所属部门")
    private String dep;

    /** 客户姓名 */
    @Excel(name = "客户姓名")
    private String name;

    /** 账套管理信息 */
    private List<LyFinanceSon> lyFinanceSonList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setComname(String comname) 
    {
        this.comname = comname;
    }

    public String getComname() 
    {
        return comname;
    }

    public void setDep(String dep) 
    {
        this.dep = dep;
    }

    public String getDep() 
    {
        return dep;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public List<LyFinanceSon> getLyFinanceSonList()
    {
        return lyFinanceSonList;
    }

    public void setLyFinanceSonList(List<LyFinanceSon> lyFinanceSonList)
    {
        this.lyFinanceSonList = lyFinanceSonList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("comname", getComname())
            .append("dep", getDep())
            .append("name", getName())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("lyFinanceSonList", getLyFinanceSonList())
            .toString();
    }
}
