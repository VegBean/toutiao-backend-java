package com.vegbean.mytoutiao.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 文章实体类
 */
@Data
public class Article {
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 用户ID（文章发布者）
     */
    private Long userId;
    
    /**
     * 文章标题
     */
    private String title;
    
    /**
     * 文章文字内容
     */
    private String content;
    
    /**
     * 封面图片URL
     */
    private String coverImage;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
    
    /**
     * 状态（0-草稿，1-已发布，2-已删除）
     */
    private Integer status;
}