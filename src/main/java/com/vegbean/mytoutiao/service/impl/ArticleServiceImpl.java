package com.vegbean.mytoutiao.service.impl;

import com.vegbean.mytoutiao.entity.Article;
import com.vegbean.mytoutiao.mapper.ArticleMapper;
import com.vegbean.mytoutiao.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 文章服务实现类
 */
@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;
    
    @Override
    public Article publishArticle(Long userId, Article article) {
        // 设置用户ID和状态
        article.setUserId(userId);
        article.setStatus(1); // 已发布状态
        
        // 插入文章
        articleMapper.insert(article);
        return article;
    }
    
    @Override
    public Article getArticleDetail(Long articleId) {
        Article article = articleMapper.selectById(articleId);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        if (article.getStatus() != 1) {
            throw new RuntimeException("文章不可用");
        }
        return article;
    }
    
    @Override
    public Article updateArticle(Long articleId, Long userId, Article updatedArticle) {
        // 先查询文章
        Article article = articleMapper.selectById(articleId);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        
        // 验证文章所有者
        if (!article.getUserId().equals(userId)) {
            throw new RuntimeException("无权修改此文章");
        }
        
        // 更新文章内容
        article.setTitle(updatedArticle.getTitle());
        article.setContent(updatedArticle.getContent());
        article.setCoverImage(updatedArticle.getCoverImage());
        article.setStatus(updatedArticle.getStatus());
        articleMapper.updateById(article);
        
        return article;
    }
    
    @Override
    public List<Article> getArticleListOrderByTimeDesc(int page, int size) {
        int offset = (page - 1) * size;
        return articleMapper.selectListOrderByCreateTimeDesc(offset, size);
    }
    
    @Override
    public List<Article> getArticleListOrderByTimeAsc(int page, int size) {
        int offset = (page - 1) * size;
        return articleMapper.selectListOrderByCreateTimeAsc(offset, size);
    }
    
    @Override
    public List<Article> getArticlesByUserId(Long userId, int page, int size) {
        int offset = (page - 1) * size;
        return articleMapper.selectByUserId(userId, offset, size);
    }
    
    @Override
    public boolean deleteArticle(Long articleId, Long userId) {
        // 先查询文章
        Article article = articleMapper.selectById(articleId);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        
        // 验证文章所有者
        if (!article.getUserId().equals(userId)) {
            throw new RuntimeException("无权删除此文章");
        }
        
        // 删除文章
        int result = articleMapper.deleteById(articleId);
        return result > 0;
    }
}