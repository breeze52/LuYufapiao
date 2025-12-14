package com.luyu.account.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.luyu.common.annotation.Excel;
import com.luyu.common.core.domain.BaseEntity;

/**
 * 账目记录对象 ly_account
 * 
 * @author ruoyi
 * @date 2025-11-01
 */
public class LyAccount extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String name;

    /** 制作明细 */
    @Excel(name = "制作明细")
    private String zhizuo;

    /** 数量 */
    @Excel(name = "数量")
    private Long number;

    /** 单价 */
    @Excel(name = "单价")
    private Long price;

    /** 合计 */
    @Excel(name = "合计")
    private Long total;

    /** 开票状态 */
    @Excel(name = "开票状态")
    private String type;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setZhizuo(String zhizuo) 
    {
        this.zhizuo = zhizuo;
    }

    public String getZhizuo() 
    {
        return zhizuo;
    }

    public void setNumber(Long number) 
    {
        this.number = number;
    }

    public Long getNumber() 
    {
        return number;
    }

    public void setPrice(Long price) 
    {
        this.price = price;
    }

    public Long getPrice() 
    {
        return price;
    }

    public void setTotal(Long total) 
    {
        this.total = total;
    }

    public Long getTotal() 
    {
        return total;
    }

    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("zhizuo", getZhizuo())
            .append("number", getNumber())
            .append("price", getPrice())
            .append("total", getTotal())
            .append("type", getType())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .append("remark", getRemark())
            .toString();
    }
}
