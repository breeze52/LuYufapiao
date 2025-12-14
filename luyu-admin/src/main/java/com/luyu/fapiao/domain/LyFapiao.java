package com.luyu.fapiao.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.luyu.fapiao.service.ILyFapiaoService;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.luyu.common.annotation.Excel;
import com.luyu.common.core.domain.BaseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import javax.annotation.Resource;
import javax.xml.transform.Result;

/**
 * 发票管理对象 ly_fapiao
 * 
 * @author luyu
 * @date 2025-12-10
 */
public class LyFapiao extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;
    
    @Resource
    ILyFapiaoService ILyFapiaoService;
    
    /** 数电票id */
    @Excel(name = "数电票id")
    private String faid;

    /** 发票内容 */
    @Excel(name = "发票内容")
    private String facon;

    /** 发票金额 */
    @Excel(name = "发票金额")
    private BigDecimal famoney;

    /** 发票状态 */
    @Excel(name = "发票状态")
    private String fatype;

    /** 发票类型 */
    @Excel(name = "发票类型")
    private String fastyle;

    /** 发票联系人 */
    @Excel(name = "发票联系人")
    private String fauser;

    /** 开票日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开票日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date facreatime;

    /** 到账日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "到账日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date fagetime;

    /** 到账状态 */
    @Excel(name = "到账状态")
    private String famoneytype;

    /** 图片 */
    @Excel(name = "图片")
    private String images;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setFaid(String faid) 
    {
        this.faid = faid;
    }

    public String getFaid() 
    {
        return faid;
    }

    public void setFacon(String facon) 
    {
        this.facon = facon;
    }

    public String getFacon() 
    {
        return facon;
    }

    public void setFamoney(BigDecimal famoney) 
    {
        this.famoney = famoney;
    }

    public BigDecimal getFamoney() 
    {
        return famoney;
    }

    public void setFatype(String fatype) 
    {
        this.fatype = fatype;
    }

    public String getFatype() 
    {
        return fatype;
    }

    public void setFastyle(String fastyle) 
    {
        this.fastyle = fastyle;
    }

    public String getFastyle() 
    {
        return fastyle;
    }

    public void setFauser(String fauser) 
    {
        this.fauser = fauser;
    }

    public String getFauser() 
    {
        return fauser;
    }

    public void setFacreatime(Date facreatime) 
    {
        this.facreatime = facreatime;
    }

    public Date getFacreatime() 
    {
        return facreatime;
    }

    public void setFagetime(Date fagetime) 
    {
        this.fagetime = fagetime;
    }

    public Date getFagetime() 
    {
        return fagetime;
    }

    public void setFamoneytype(String famoneytype) 
    {
        this.famoneytype = famoneytype;
    }

    public String getFamoneytype() 
    {
        return famoneytype;
    }

    public void setImages(String images) 
    {
        this.images = images;
    }

    public String getImages() 
    {
        return images;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("faid", getFaid())
            .append("facon", getFacon())
            .append("famoney", getFamoney())
            .append("fatype", getFatype())
            .append("fastyle", getFastyle())
            .append("fauser", getFauser())
            .append("facreatime", getFacreatime())
            .append("fagetime", getFagetime())
            .append("famoneytype", getFamoneytype())
            .append("remark", getRemark())
            .append("images", getImages())
            .toString();
    };

}
