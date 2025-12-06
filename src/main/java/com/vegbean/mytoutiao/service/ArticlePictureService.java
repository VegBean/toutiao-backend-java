package com.vegbean.mytoutiao.service;

import com.vegbean.mytoutiao.entity.ArticlePicture;
import java.util.List;

/**
 * 文章图片服务接口
 */
public interface ArticlePictureService {
    
    /**
     * 保存文章图片
     * @param articleId 文章ID
     * @param pictureUrls 图片URL列表
     */
    void saveArticlePictures(Long articleId, List<String> pictureUrls);
    
    /**
     * 根据文章ID获取所有关联图片
     * @param articleId 文章ID
     * @return 图片列表
     */
    List<ArticlePicture> getPicturesByArticleId(Long articleId);
    
    /**
     * 根据文章ID删除所有关联图片
     * @param articleId 文章ID
     */
    void deletePicturesByArticleId(Long articleId);
}