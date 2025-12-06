package com.vegbean.mytoutiao.mapper;

import com.vegbean.mytoutiao.entity.ArticlePicture;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 文章图片关联Mapper接口
 */
@Mapper
public interface ArticlePictureMapper {
    
    /**
     * 根据文章ID查询所有关联图片
     * @param articleId 文章ID
     * @return 图片列表
     */
    List<ArticlePicture> selectByArticleId(@Param("articleId") Long articleId);
    
    /**
     * 批量插入文章图片
     * @param pictures 图片列表
     * @return 影响行数
     */
    int batchInsert(@Param("pictures") List<ArticlePicture> pictures);
    
    /**
     * 根据文章ID删除所有关联图片
     * @param articleId 文章ID
     * @return 影响行数
     */
    int deleteByArticleId(@Param("articleId") Long articleId);
}