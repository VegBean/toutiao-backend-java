-- 插入测试用户数据
INSERT INTO `user` (username, password, avatar, create_time, update_time, status) VALUES
('zhangsan', '123456', '/avatars/zhangsan.jpg', '2024-01-01 10:00:00', '2024-01-01 10:00:00', 1),
('lisi', 'abcdef', '/avatars/lisi.jpg', '2024-01-02 11:00:00', '2024-01-02 11:00:00', 1),
('wangwu', '654321', '/avatars/wangwu.jpg', '2024-01-03 14:00:00', '2024-01-03 14:00:00', 0),
('zhaoliu', 'qwerty', NULL, '2024-01-04 09:30:00', '2024-01-04 09:30:00', 1);

-- 插入测试文章数据（关联用户ID 1、2、4）
INSERT INTO `article` (user_id, title, cover_image, content, create_time, update_time, status) VALUES
(1, 'MySQL基础教程', '/covers/mysql.jpg', '这是一篇关于MySQL入门的详细教程，包含建表、查询、索引等内容...', '2024-01-05 10:30:00', '2024-01-05 10:30:00', 1),
(1, 'Java多线程实战', '/covers/java_thread.jpg', '本文介绍Java多线程的实现方式，包括Thread类、Runnable接口、线程池等...', '2024-01-06 15:20:00', '2024-01-07 11:40:00', 1),
(2, 'Python数据分析案例', '/covers/python_data.jpg', '使用Pandas和Matplotlib分析电商销售数据，生成可视化报表...', '2024-01-08 09:15:00', '2024-01-08 09:15:00', 1),
(2, 'Spring Boot项目搭建', '/covers/spring_boot.jpg', '从零开始搭建Spring Boot项目，集成MyBatis、Redis等常用组件...', '2024-01-09 16:40:00', '2024-01-10 13:20:00', 0),
(4, '前端Vue3新特性', '/covers/vue3.jpg', 'Vue3的Composition API、Teleport、Suspense等新特性详解...', '2024-01-11 14:00:00', '2024-01-11 14:00:00', 1);

-- 插入测试文章图片数据（关联文章ID 1、2、3、5）
INSERT INTO `article_picture` (article_id, picture_url, sort) VALUES
(1, '/images/mysql_1.jpg', 1),
(1, '/images/mysql_2.jpg', 2),
(2, '/images/java_thread_1.jpg', 1),
(3, '/images/python_data_1.jpg', 1),
(3, '/images/python_data_2.jpg', 2),
(3, '/images/python_data_3.jpg', 3),
(5, '/images/vue3_1.jpg', 1),
(5, '/images/vue3_2.jpg', 2);

-- 提示插入成功
SELECT '测试数据插入完成！' AS result;