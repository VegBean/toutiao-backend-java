package com.vegbean.mytoutiao.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.vegbean.mytoutiao.common.Result;
import com.vegbean.mytoutiao.entity.ArticlePicture;
import com.vegbean.mytoutiao.service.ArticlePictureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文章图片控制器
 */
@RestController
@RequestMapping("/article-picture")
public class ArticlePictureController {

    @Autowired
    private ArticlePictureService articlePictureService;
    
    /**
     * 获取文章的所有图片
     */
    @GetMapping("/list/{articleId}")
    public Result getPicturesByArticleId(@PathVariable Long articleId) {
        try {
            List<ArticlePicture> pictures = articlePictureService.getPicturesByArticleId(articleId);
            return Result.success(pictures);
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
    
    /**
     * 保存文章图片
     */
    @PostMapping("/save/{articleId}")
    public Result savePictures(@PathVariable Long articleId, @RequestBody List<String> pictureUrls) {
        // 检查是否已登录
        if (!StpUtil.isLogin()) {
            return Result.fail(401, "用户未登录");
        }
        
        try {
            articlePictureService.saveArticlePictures(articleId, pictureUrls);
            return Result.success("图片保存成功");
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
    
    /**
     * 删除文章图片
     */
    @DeleteMapping("/delete/{articleId}")
    public Result deletePictures(@PathVariable Long articleId) {
        // 检查是否已登录
        if (!StpUtil.isLogin()) {
            return Result.fail(401, "用户未登录");
        }
        
        try {
            articlePictureService.deletePicturesByArticleId(articleId);
            return Result.success("图片删除成功");
        } catch (Exception e) {
            return Result.fail(500, e.getMessage());
        }
    }
}