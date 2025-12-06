package com.vegbean.mytoutiao.service.impl;

import com.vegbean.mytoutiao.entity.ArticlePicture;
import com.vegbean.mytoutiao.mapper.ArticlePictureMapper;
import com.vegbean.mytoutiao.service.ArticlePictureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

/**
 * 文章图片服务实现类
 */
@Service
public class ArticlePictureServiceImpl implements ArticlePictureService {

    @Autowired
    private ArticlePictureMapper articlePictureMapper;
    
    @Override
    public void saveArticlePictures(Long articleId, List<String> pictureUrls) {
        if (pictureUrls == null || pictureUrls.isEmpty()) {
            return;
        }
        
        List<ArticlePicture> pictures = new ArrayList<>();
        for (int i = 0; i < pictureUrls.size(); i++) {
            ArticlePicture picture = new ArticlePicture();
            picture.setArticleId(articleId);
            picture.setPictureUrl(pictureUrls.get(i));
            picture.setSort(i); // 按顺序设置排序值
            pictures.add(picture);
        }
        
        articlePictureMapper.batchInsert(pictures);
    }
    
    @Override
    public List<ArticlePicture> getPicturesByArticleId(Long articleId) {
        return articlePictureMapper.selectByArticleId(articleId);
    }
    
    @Override
    public void deletePicturesByArticleId(Long articleId) {
        articlePictureMapper.deleteByArticleId(articleId);
    }
}