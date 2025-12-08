# MyTouTiao 项目技术文档

## 1. 项目概述

MyTouTiao是一个类似今日头条的内容分发平台，提供用户注册、登录、文章发布、文章浏览等功能。项目采用现代化的Spring Boot技术栈，具有良好的可扩展性和维护性。

## 2. 技术栈

### 2.1 核心框架与组件

| 技术/框架 | 版本 | 用途 |
| --- | --- | --- |
| Spring Boot | 3.5.7 | 项目基础框架，提供自动配置和依赖管理 |
| MyBatis | 3.0.4 | ORM框架，简化数据库操作 |
| MySQL | - | 关系型数据库，存储业务数据 |
| Sa-Token | 1.44.0 | 权限认证框架，处理用户登录和会话管理 |
| Lombok | 1.18.34 | 代码简化工具，自动生成getter/setter等方法 |
| Java | 21 | 项目开发语言 |

### 2.2 开发工具与环境

- IDE: IntelliJ IDEA
- 构建工具: Maven
- 版本控制: Git

## 3. 项目结构

### 3.1 目录结构

```
├── src/main/java/com/vegbean/mytoutiao/
│   ├── MytoutiaoApplication.java       # 项目入口类
│   ├── common/                         # 通用组件
│   │   ├── GlobalExceptionHandler.java # 全局异常处理器
│   │   └── Result.java                 # 统一响应结果封装
│   ├── config/                         # 配置类
│   │   └── CorsConfig.java             # CORS跨域配置
│   ├── controller/                     # 控制器层
│   │   ├── ArticleController.java      # 文章控制器
│   │   ├── ArticlePictureController.java # 文章图片控制器
│   │   ├── TestController.java         # 测试控制器
│   │   └── UserController.java         # 用户控制器
│   ├── dto/                            # 数据传输对象
│   │   ├── UserLoginDTO.java           # 用户登录DTO
│   │   ├── UserRegisterDTO.java        # 用户注册DTO
│   │   └── UserUpdateDTO.java          # 用户更新DTO
│   ├── entity/                         # 实体类
│   │   ├── Article.java                # 文章实体
│   │   ├── ArticlePicture.java         # 文章图片实体
│   │   └── User.java                   # 用户实体
│   ├── mapper/                         # 数据访问层
│   │   ├── ArticleMapper.java          # 文章Mapper
│   │   ├── ArticlePictureMapper.java   # 文章图片Mapper
│   │   └── UserMapper.java             # 用户Mapper
│   └── service/                        # 业务逻辑层
│       ├── ArticlePictureService.java  # 文章图片服务接口
│       ├── ArticleService.java         # 文章服务接口
│       ├── UserService.java            # 用户服务接口
│       └── impl/                       # 服务实现类
│           ├── ArticlePictureServiceImpl.java # 文章图片服务实现
│           ├── ArticleServiceImpl.java        # 文章服务实现
│           └── UserServiceImpl.java           # 用户服务实现
├── src/main/resources/
│   ├── application.yml                 # 项目配置文件
│   └── mapper/                         # MyBatis映射文件
├── pom.xml                             # Maven依赖配置
└── docs/                               # 项目文档
    ├── basic.sql                       # 基础SQL脚本
    ├── basic_insert.sql                # 基础数据插入脚本
    ├── 接口文档.md                     # API接口文档
    └── 技术文档.md                     # 项目技术文档
```

### 3.2 核心类说明

#### 3.2.1 实体类

**User.java** - 用户实体类
```java
@Data
public class User {
    private Long id;                     // 用户ID
    private String username;             // 用户名
    private String password;             // 密码（加密存储）
    private String avatar;               // 头像地址
    private LocalDateTime createTime;    // 创建时间
    private LocalDateTime updateTime;    // 更新时间
    private Integer status;              // 状态（0-禁用，1-正常）
}
```

**Article.java** - 文章实体类
```java
@Data
public class Article {
    private Long id;                     // 文章ID
    private Long userId;                 // 用户ID（发布者）
    private String title;                // 文章标题
    private String content;              // 文章内容
    private String coverImage;           // 封面图片URL
    private LocalDateTime createTime;    // 创建时间
    private LocalDateTime updateTime;    // 更新时间
    private Integer status;              // 状态（0-草稿，1-已发布，2-已删除）
}
```

**ArticlePicture.java** - 文章图片实体类
```java
@Data
public class ArticlePicture {
    private Long id;                     // 图片ID
    private Long articleId;              // 文章ID
    private String pictureUrl;           // 图片URL
    private Integer sort;                // 排序（越小越靠前）
}
```

#### 3.2.2 统一响应结果

**Result.java** - 统一响应结果封装
```java
@Data
@AllArgsConstructor
public class Result {
    private Integer code;    // 状态码
    private String message;  // 消息
    private Object data;     // 数据

    public static Result success(Object data) {
        return new Result(200, "success", data);
    }

    public static Result fail(Integer code, String message) {
        return new Result(code, message, null);
    }
}
```

## 4. 功能模块实现

### 4.1 用户模块

#### 4.1.1 功能概述

用户模块提供用户注册、登录、登出、获取用户信息、更新用户信息等功能。

#### 4.1.2 核心功能实现

**用户注册**
- 接收用户名、密码、确认密码
- 验证用户名唯一性
- 密码加密存储
- 返回注册成功的用户信息

**用户登录**
- 接收用户名、密码
- 验证用户身份
- 生成登录凭证（Token）
- 返回登录成功的用户信息

**用户登出**
- 销毁登录凭证
- 返回登出成功信息

**获取当前用户信息**
- 验证登录状态
- 获取当前登录用户ID
- 返回用户信息

**更新用户信息**
- 验证登录状态
- 接收更新信息（用户名、头像）
- 验证用户名唯一性（如果更新用户名）
- 更新用户信息
- 返回更新后的用户信息

**根据用户ID获取用户名**
- 接收用户ID
- 查询用户信息
- 返回用户名

### 4.2 文章模块

#### 4.2.1 功能概述

文章模块提供文章发布、更新、删除、查询等功能。

#### 4.2.2 核心功能实现

**发布文章**
- 验证登录状态
- 接收文章标题、内容、封面图片
- 保存文章信息
- 返回发布成功的文章信息

**更新文章**
- 验证登录状态
- 接收文章ID、更新信息
- 验证文章所有权
- 更新文章信息
- 返回更新后的文章信息

**获取文章详情**
- 接收文章ID
- 查询文章信息
- 返回文章详情

**获取文章列表**
- 支持分页
- 支持按时间排序（正序/倒序）
- 返回文章列表

**根据用户ID获取文章列表**
- 接收用户ID
- 支持分页
- 返回指定用户的文章列表

**删除文章**
- 验证登录状态
- 接收文章ID
- 验证文章所有权
- 删除文章（逻辑删除）
- 返回删除结果

### 4.3 文章图片模块

#### 4.3.1 功能概述

文章图片模块提供文章图片的上传、获取、删除等功能。

#### 4.3.2 核心功能实现

**获取文章所有图片**
- 接收文章ID
- 查询文章关联的所有图片
- 按排序字段返回图片列表

**保存文章图片**
- 验证登录状态
- 接收文章ID、图片URL、排序
- 保存图片信息
- 返回保存结果

**删除文章图片**
- 验证登录状态
- 接收文章ID、图片ID
- 验证图片所有权
- 删除图片信息
- 返回删除结果

## 5. 数据库设计

### 5.1 数据库表结构

#### 5.1.1 用户表（user）

| 字段名 | 数据类型 | 约束 | 描述 |
| --- | --- | --- | --- |
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | 用户ID |
| username | VARCHAR(50) | NOT NULL, UNIQUE | 用户名 |
| password | VARCHAR(255) | NOT NULL | 密码（MD5加密） |
| avatar | VARCHAR(255) | NULL | 头像URL |
| create_time | DATETIME | NOT NULL | 创建时间 |
| update_time | DATETIME | NOT NULL | 更新时间 |
| status | TINYINT | NOT NULL DEFAULT 1 | 状态（0-禁用，1-正常） |

#### 5.1.2 文章表（article）

| 字段名 | 数据类型 | 约束 | 描述 |
| --- | --- | --- | --- |
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | 文章ID |
| user_id | BIGINT | NOT NULL | 用户ID |
| title | VARCHAR(255) | NOT NULL | 文章标题 |
| content | TEXT | NOT NULL | 文章内容 |
| cover_image | VARCHAR(255) | NULL | 封面图片URL |
| create_time | DATETIME | NOT NULL | 创建时间 |
| update_time | DATETIME | NOT NULL | 更新时间 |
| status | TINYINT | NOT NULL DEFAULT 1 | 状态（0-草稿，1-已发布，2-已删除） |

#### 5.1.3 文章图片表（article_picture）

| 字段名 | 数据类型 | 约束 | 描述 |
| --- | --- | --- | --- |
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | 图片ID |
| article_id | BIGINT | NOT NULL | 文章ID |
| picture_url | VARCHAR(255) | NOT NULL | 图片URL |
| sort | INT | NOT NULL DEFAULT 0 | 排序（越小越靠前） |

## 6. API接口文档

### 6.1 用户模块接口

#### 6.1.1 用户注册

- **接口地址**: `POST /user/register`
- **功能描述**: 用户注册
- **请求参数**:
  ```json
  {
    "username": "test",
    "password": "123456",
    "confirmPassword": "123456"
  }
  ```
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": {
      "id": 1,
      "username": "test",
      "avatar": null,
      "createTime": "2024-01-01T00:00:00",
      "updateTime": "2024-01-01T00:00:00",
      "status": 1
    }
  }
  ```

#### 6.1.2 用户登录

- **接口地址**: `POST /user/login`
- **功能描述**: 用户登录
- **请求参数**:
  ```json
  {
    "username": "test",
    "password": "123456"
  }
  ```
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": {
      "id": 1,
      "username": "test",
      "avatar": null,
      "createTime": "2024-01-01T00:00:00",
      "updateTime": "2024-01-01T00:00:00",
      "status": 1
    }
  }
  ```

#### 6.1.3 用户登出

- **接口地址**: `POST /user/logout`
- **功能描述**: 用户登出
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "退出成功",
    "data": null
  }
  ```

#### 6.1.4 获取当前用户信息

- **接口地址**: `GET /user/info`
- **功能描述**: 获取当前登录用户信息
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": {
      "id": 1,
      "username": "test",
      "avatar": null,
      "createTime": "2024-01-01T00:00:00",
      "updateTime": "2024-01-01T00:00:00",
      "status": 1
    }
  }
  ```

#### 6.1.5 更新用户信息

- **接口地址**: `PUT /user/profile`
- **功能描述**: 更新用户信息
- **请求参数**:
  ```json
  {
    "username": "newtest",
    "avatar": "http://example.com/avatar.jpg"
  }
  ```
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": {
      "id": 1,
      "username": "newtest",
      "avatar": "http://example.com/avatar.jpg",
      "createTime": "2024-01-01T00:00:00",
      "updateTime": "2024-01-02T00:00:00",
      "status": 1
    }
  }
  ```

#### 6.1.6 根据用户ID获取用户名

- **接口地址**: `GET /user/{id}/username`
- **功能描述**: 根据用户ID获取用户名
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": "test"
  }
  ```

### 6.2 文章模块接口

#### 6.2.1 发布文章

- **接口地址**: `POST /article/publish`
- **功能描述**: 发布文章
- **请求参数**:
  ```json
  {
    "title": "测试文章",
    "content": "测试文章内容",
    "coverImage": "http://example.com/cover.jpg"
  }
  ```
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": {
      "id": 1,
      "userId": 1,
      "title": "测试文章",
      "content": "测试文章内容",
      "coverImage": "http://example.com/cover.jpg",
      "createTime": "2024-01-01T00:00:00",
      "updateTime": "2024-01-01T00:00:00",
      "status": 1
    }
  }
  ```

#### 6.2.2 更新文章

- **接口地址**: `PUT /article/update`
- **功能描述**: 更新文章
- **请求参数**:
  ```json
  {
    "id": 1,
    "title": "更新后的文章",
    "content": "更新后的文章内容",
    "coverImage": "http://example.com/new-cover.jpg"
  }
  ```
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": {
      "id": 1,
      "userId": 1,
      "title": "更新后的文章",
      "content": "更新后的文章内容",
      "coverImage": "http://example.com/new-cover.jpg",
      "createTime": "2024-01-01T00:00:00",
      "updateTime": "2024-01-02T00:00:00",
      "status": 1
    }
  }
  ```

#### 6.2.3 获取文章详情

- **接口地址**: `GET /article/detail/{id}`
- **功能描述**: 获取文章详情
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": {
      "id": 1,
      "userId": 1,
      "title": "测试文章",
      "content": "测试文章内容",
      "coverImage": "http://example.com/cover.jpg",
      "createTime": "2024-01-01T00:00:00",
      "updateTime": "2024-01-01T00:00:00",
      "status": 1
    }
  }
  ```

#### 6.2.4 获取文章列表（倒序）

- **接口地址**: `GET /article/list/desc`
- **功能描述**: 按时间倒序获取文章列表
- **请求参数**: 无（支持分页参数）
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": [
      {
        "id": 1,
        "userId": 1,
        "title": "测试文章",
        "content": "测试文章内容",
        "coverImage": "http://example.com/cover.jpg",
        "createTime": "2024-01-01T00:00:00",
        "updateTime": "2024-01-01T00:00:00",
        "status": 1
      },
      // 更多文章...
    ]
  }
  ```

#### 6.2.5 获取文章列表（正序）

- **接口地址**: `GET /article/list/asc`
- **功能描述**: 按时间正序获取文章列表
- **请求参数**: 无（支持分页参数）
- **响应参数**: 同文章列表（倒序）

#### 6.2.6 根据用户ID获取文章列表

- **接口地址**: `GET /article/list/user/{userId}`
- **功能描述**: 根据用户ID获取文章列表
- **请求参数**: 无（支持分页参数）
- **响应参数**: 同文章列表（倒序）

#### 6.2.7 删除文章

- **接口地址**: `DELETE /article/delete/{id}`
- **功能描述**: 删除文章
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": "删除成功"
  }
  ```

### 6.3 文章图片模块接口

#### 6.3.1 获取文章所有图片

- **接口地址**: `GET /article-picture/list/{articleId}`
- **功能描述**: 获取文章所有图片
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": [
      {
        "id": 1,
        "articleId": 1,
        "pictureUrl": "http://example.com/pic1.jpg",
        "sort": 1
      },
      {
        "id": 2,
        "articleId": 1,
        "pictureUrl": "http://example.com/pic2.jpg",
        "sort": 2
      }
    ]
  }
  ```

#### 6.3.2 保存文章图片

- **接口地址**: `POST /article-picture/save/{articleId}`
- **功能描述**: 保存文章图片
- **请求参数**:
  ```json
  {
    "pictureUrl": "http://example.com/new-pic.jpg",
    "sort": 3
  }
  ```
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": "保存成功"
  }
  ```

#### 6.3.3 删除文章图片

- **接口地址**: `DELETE /article-picture/delete/{articleId}`
- **功能描述**: 删除文章图片
- **请求参数**:
  ```json
  {
    "id": 1
  }
  ```
- **响应参数**:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": "删除成功"
  }
  ```
