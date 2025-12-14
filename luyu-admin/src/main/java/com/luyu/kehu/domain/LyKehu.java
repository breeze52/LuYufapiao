package com.luyu.kehu.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.luyu.common.annotation.Excel;
import com.luyu.common.core.domain.BaseEntity;

/**
 * 客户信息对象 ly_kehu
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public class LyKehu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 所属公司 */
    @Excel(name = "所属公司")
    private String com;

    /** 所属部门 */
    @Excel(name = "所属部门")
    private String dep;

    /** 客户姓名 */
    @Excel(name = "客户姓名")
    private String name;

    /** 客户电话 */
    @Excel(name = "客户电话")
    private String phone;

    /** 职务 */
    @Excel(name = "职务")
    private String position;

    public Deprecated getDeprecated() {
        return deprecated;
    }

    public void setDeprecated(Deprecated deprecated) {
        this.deprecated = deprecated;
    }

    private Deprecated deprecated;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setCom(String com) 
    {
        this.com = com;
    }

    public String getCom() 
    {
        return com;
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

    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }

    public void setPosition(String position) 
    {
        this.position = position;
    }

    public String getPosition() 
    {
        return position;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("com", getCom())
            .append("dep", getDep())
            .append("name", getName())
            .append("phone", getPhone())
            .append("position", getPosition())
            .toString();
    }
}
