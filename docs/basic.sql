-- 创建用户表 (user)
CREATE TABLE `user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID，主键自增',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '密码',
  `avatar` varchar(255) DEFAULT NULL COMMENT '头像路径',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  `status` tinyint(4) NOT NULL COMMENT '状态（例如：0-禁用，1-正常）',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_username` (`username`) COMMENT '用户名唯一索引'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 创建文章表 (article)
CREATE TABLE `article` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '文章ID，主键自增',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID（关联user表id）',
  `title` varchar(255) NOT NULL COMMENT '文章标题',
  `cover_image` varchar(1024) DEFAULT NULL COMMENT '封面图路径',
  `content` text NOT NULL COMMENT '文章内容',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  `status` tinyint(4) NOT NULL COMMENT '状态（例如：0-草稿，1-发布）',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`) COMMENT '用户ID索引，用于关联查询',
  KEY `idx_create_time` (`create_time`) COMMENT '创建时间索引，用于按时间排序'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章表';

-- 创建文章图片关联表 (article_picture)
CREATE TABLE `article_picture` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID，自增',
  `article_id` bigint(20) NOT NULL COMMENT '文章ID（关联article表id）',
  `picture_url` varchar(255) NOT NULL COMMENT '图片路径',
  `sort` int(11) NOT NULL COMMENT '图片排序（用于多图时的展示顺序）',
  PRIMARY KEY (`id`),
  KEY `idx_article_id` (`article_id`) COMMENT '文章ID索引，用于关联查询',
  KEY `idx_sort` (`sort`) COMMENT '排序索引'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章图片关联表';