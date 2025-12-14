package com.luyu.commain.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.luyu.common.annotation.Excel;
import com.luyu.common.core.domain.BaseEntity;

/**
 * 机构管理对象 ly_com
 * 
 * @author luyu
 * @date 2025-10-28
 */
public class LyCom extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 公司名称 */
    @Excel(name = "公司名称")
    private String comname;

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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("comname", getComname())
            .toString();
    }
}
