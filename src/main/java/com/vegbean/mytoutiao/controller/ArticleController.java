package com.vegbean.mytoutiao.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.vegbean.mytoutiao.common.Result;
import com.vegbean.mytoutiao.entity.Article;
import com.vegbean.mytoutiao.entity.User;
import com.vegbean.mytoutiao.service.ArticleService;
import com.vegbean.mytoutiao.service.ArticlePictureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文章控制器
 */
@RestController
@RequestMapping("/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;
    
    @Autowired
    private ArticlePictureService articlePictureService;
    
    /**
     * 发布文章
     */
    @PostMapping("/publish")
    public Result publishArticle(@RequestBody Article article) {
        // 检查是否已登录
        if (!StpUtil.isLogin()) {
            return Result.fail(401, "用户未登录");
        }
        
        try {
            // 获取当前登录用户ID
            Long userId = Long.valueOf(StpUtil.getLoginId().toString());
            Article publishedArticle = articleService.publishArticle(userId, article);
            
            // 返回文章ID给前端，格式为 { id: 文章ID }
            return Result.success(java.util.Map.of("id", publishedArticle.getId()));
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
    
    /**
     * 获取文章详情
     */
    @GetMapping("/detail/{id}")
    public Result getArticleDetail(@PathVariable Long id) {
        try {
            Article article = articleService.getArticleDetail(id);
            if (article == null) {
                return Result.fail(404, "文章不存在");
            }
            return Result.success(article);
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
    
    /**
     * 更新文章
     */
    @PutMapping("/update")
    public Result updateArticle(@RequestBody Article article) {
        // 检查是否已登录
        if (!StpUtil.isLogin()) {
            return Result.fail(401, "用户未登录");
        }
        
        try {
            // 获取当前登录用户ID
            Long userId = Long.valueOf(StpUtil.getLoginId().toString());
            
            // 检查是否是文章作者
            Article existingArticle = articleService.getArticleDetail(article.getId());
            if (existingArticle == null) {
                return Result.fail(404, "文章不存在");
            }
            if (!existingArticle.getUserId().equals(userId)) {
                return Result.fail(403, "只能修改自己的文章");
            }
            
            articleService.updateArticle(article.getId(), userId, article);
            return Result.success("文章更新成功");
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
    
    /**
     * 获取文章列表（按创建时间降序）
     */
    @GetMapping("/list/desc")
    public Result getArticleListDesc(@RequestParam(defaultValue = "1") int page,
                                   @RequestParam(defaultValue = "10") int size) {
        try {
            List<Article> articles = articleService.getArticleListOrderByTimeDesc(page, size);
            return Result.success(articles);
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
    
    /**
     * 获取文章列表（按创建时间升序）
     */
    @GetMapping("/list/asc")
    public Result getArticleListAsc(@RequestParam(defaultValue = "1") int page,
                                  @RequestParam(defaultValue = "10") int size) {
        try {
            List<Article> articles = articleService.getArticleListOrderByTimeAsc(page, size);
            return Result.success(articles);
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
    
    /**
     * 根据用户ID获取文章列表
     */
    @GetMapping("/list/user/{userId}")
    public Result getArticlesByUserId(@PathVariable Long userId,
                                    @RequestParam(defaultValue = "1") int page,
                                    @RequestParam(defaultValue = "10") int size) {
        try {
            List<Article> articles = articleService.getArticlesByUserId(userId, page, size);
            return Result.success(articles);
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
    
    /**
     * 删除文章
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteArticle(@PathVariable Long id) {
        // 检查是否已登录
        if (!StpUtil.isLogin()) {
            return Result.fail(401, "用户未登录");
        }
        
        try {
            // 获取当前登录用户ID
            Long userId = Long.valueOf(StpUtil.getLoginId().toString());
            
            boolean success = articleService.deleteArticle(id, userId);
            if (success) {
                return Result.success("文章删除成功");
            } else {
                return Result.fail(500, "文章删除失败");
            }
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
}