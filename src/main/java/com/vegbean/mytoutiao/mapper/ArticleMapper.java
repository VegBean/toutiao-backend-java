package com.vegbean.mytoutiao.mapper;

import com.vegbean.mytoutiao.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 文章Mapper接口
 */
@Mapper
public interface ArticleMapper {
    
    /**
     * 根据文章ID查询文章
     * @param id 文章ID
     * @return 文章对象
     */
    Article selectById(@Param("id") Long id);
    
    /**
     * 插入新文章
     * @param article 文章对象
     * @return 影响行数
     */
    int insert(Article article);
    
    /**
     * 更新文章内容
     * @param article 文章对象
     * @return 影响行数
     */
    int updateById(Article article);
    
    /**
     * 按时间倒序查询文章列表
     * @param offset 偏移量
     * @param limit 限制数量
     * @return 文章列表
     */
    List<Article> selectListOrderByCreateTimeDesc(@Param("offset") int offset, @Param("limit") int limit);
    
    /**
     * 按时间正序查询文章列表
     * @param offset 偏移量
     * @param limit 限制数量
     * @return 文章列表
     */
    List<Article> selectListOrderByCreateTimeAsc(@Param("offset") int offset, @Param("limit") int limit);
    
    /**
     * 根据用户ID查询文章列表
     * @param userId 用户ID
     * @param offset 偏移量
     * @param limit 限制数量
     * @return 文章列表
     */
    List<Article> selectByUserId(@Param("userId") Long userId, @Param("offset") int offset, @Param("limit") int limit);
    
    /**
     * 根据文章ID删除文章
     * @param id 文章ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);
}