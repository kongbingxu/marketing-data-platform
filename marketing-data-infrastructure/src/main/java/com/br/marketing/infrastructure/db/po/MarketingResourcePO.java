package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 权限控制-资源表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_resource")
public class MarketingResourcePO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 资源图标
     */
    private String icon;

    /**
     * 资源名字
     */
    @TableField("`name`")
    private String name;

    /**
     * 权限
     */
    private String authority;

    /**
     * 资源路径
     */
    private String url;

    /**
     * 资源类型（1:一级菜单，2:二级菜单，3:三级菜单，4:按钮）
     */
    @TableField("`type`")
    private Integer type;

    /**
     * 父资源ID
     */
    private Integer parentId;

    /**
     * 资源顺序
     */
    private Integer sort;

    /**
     * 是否删除 1未被删除 0已删除
     */
    @TableField("`status`")
    private Integer status;

    /**
     * 资源英文名
     */
    private String englishName;

    /**
     * 资源类型（1:菜单，2、页面，3、按钮）
     */
    private Integer category;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthority() {
        return authority;
    }

    public void setAuthority(String authority) {
        this.authority = authority;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getParentId() {
        return parentId;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getEnglishName() {
        return englishName;
    }

    public void setEnglishName(String englishName) {
        this.englishName = englishName;
    }

    public Integer getCategory() {
        return category;
    }

    public void setCategory(Integer category) {
        this.category = category;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "MarketingResourcePO{" +
        "id = " + id +
        ", icon = " + icon +
        ", name = " + name +
        ", authority = " + authority +
        ", url = " + url +
        ", type = " + type +
        ", parentId = " + parentId +
        ", sort = " + sort +
        ", status = " + status +
        ", englishName = " + englishName +
        ", category = " + category +
        ", createTime = " + createTime +
        ", updateTime = " + updateTime +
        "}";
    }
}
