package com.vegbean.mytoutiao.service;

import com.vegbean.mytoutiao.entity.Article;
import java.util.List;

/**
 * 文章服务接口
 */
public interface ArticleService {
    
    /**
     * 发布文章
     * @param userId 用户ID
     * @param article 文章对象（包含标题、内容、封面图片等）
     * @return 文章对象
     */
    Article publishArticle(Long userId, Article article);
    
    /**
     * 获取文章详情
     * @param articleId 文章ID
     * @return 文章对象
     */
    Article getArticleDetail(Long articleId);
    
    /**
     * 修改文章内容
     * @param articleId 文章ID
     * @param userId 用户ID
     * @param article 文章对象（包含标题、内容、封面图片等）
     * @return 文章对象
     */
    Article updateArticle(Long articleId, Long userId, Article article);
    
    /**
     * 按时间倒序查询文章列表
     * @param page 页码（从1开始）
     * @param size 每页数量
     * @return 文章列表
     */
    List<Article> getArticleListOrderByTimeDesc(int page, int size);
    
    /**
     * 按时间正序查询文章列表
     * @param page 页码（从1开始）
     * @param size 每页数量
     * @return 文章列表
     */
    List<Article> getArticleListOrderByTimeAsc(int page, int size);
    
    /**
     * 根据用户ID获取文章列表
     * @param userId 用户ID
     * @param page 页码（从1开始）
     * @param size 每页数量
     * @return 文章列表
     */
    List<Article> getArticlesByUserId(Long userId, int page, int size);
    
    /**
     * 删除文章
     * @param articleId 文章ID
     * @param userId 用户ID（用于验证权限）
     * @return 是否删除成功
     */
    boolean deleteArticle(Long articleId, Long userId);
}