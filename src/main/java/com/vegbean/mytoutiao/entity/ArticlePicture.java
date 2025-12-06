package com.vegbean.mytoutiao.entity;

import lombok.Data;

/**
 * 文章图片关联实体类
 */
@Data
public class ArticlePicture {
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 文章ID
     */
    private Long articleId;
    
    /**
     * 图片存储地址
     */
    private String pictureUrl;
    
    /**
     * 图片排序（多图时的展示顺序，越小越靠前）
     */
    private Integer sort;
}