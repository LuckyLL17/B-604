-- 博客系统数据库初始化脚本

-- 创建数据库
CREATE DATABASE IF NOT EXISTS blog_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE blog_db;

-- 分类表
CREATE TABLE IF NOT EXISTS categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(200),
    color VARCHAR(20),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 标签表
CREATE TABLE IF NOT EXISTS tags (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(30) NOT NULL UNIQUE,
    color VARCHAR(20),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 文章表
CREATE TABLE IF NOT EXISTS articles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    summary TEXT,
    content LONGTEXT NOT NULL,
    cover_image VARCHAR(500),
    category_id BIGINT,
    view_count INT DEFAULT 0,
    published BOOLEAN DEFAULT TRUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 文章标签关联表
CREATE TABLE IF NOT EXISTS article_tags (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    article_id BIGINT NOT NULL,
    tag_id BIGINT NOT NULL,
    FOREIGN KEY (article_id) REFERENCES articles(id) ON DELETE CASCADE,
    FOREIGN KEY (tag_id) REFERENCES tags(id) ON DELETE CASCADE,
    UNIQUE KEY unique_article_tag (article_id, tag_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 评论表
CREATE TABLE IF NOT EXISTS comments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nickname VARCHAR(50) NOT NULL,
    email VARCHAR(100),
    content TEXT NOT NULL,
    article_id BIGINT NOT NULL,
    parent_id BIGINT,
    approved BOOLEAN DEFAULT TRUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (article_id) REFERENCES articles(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 创建索引
CREATE INDEX idx_articles_category ON articles(category_id);
CREATE INDEX idx_articles_created ON articles(created_at);
CREATE INDEX idx_articles_published ON articles(published);
CREATE INDEX idx_comments_article ON comments(article_id);
CREATE INDEX idx_article_tags_article ON article_tags(article_id);
CREATE INDEX idx_article_tags_tag ON article_tags(tag_id);

-- 插入示例数据

-- 分类数据
INSERT INTO categories (name, description, color) VALUES
('技术分享', '分享技术知识和编程经验', '#e94560'),
('生活随笔', '记录生活点滴和感悟', '#16a085'),
('读书笔记', '阅读心得和书籍推荐', '#8e44ad'),
('项目实战', '实际项目开发经验总结', '#d4af37');

-- 标签数据
INSERT INTO tags (name, color) VALUES
('Vue', '#42b883'),
('Spring Boot', '#6db33f'),
('Java', '#f89820'),
('JavaScript', '#f7df1e'),
('Docker', '#2496ed'),
('MySQL', '#4479a1'),
('前端', '#e94560'),
('后端', '#0f3460'),
('教程', '#16a085'),
('心得', '#8e44ad');

-- 文章数据
INSERT INTO articles (title, summary, content, category_id, view_count, published) VALUES
('欢迎来到墨染轩', 
'这是我的第一篇博客文章，记录我搭建这个博客的心路历程。', 
'# 欢迎来到墨染轩

你好！欢迎来到我的个人博客「墨染轩」。

## 为什么要写博客？

我一直相信「输出是最好的学习方式」。通过写作，我可以：

1. **整理思路**：把零散的知识点系统化
2. **巩固记忆**：写下来的东西记得更牢
3. **分享交流**：与更多人交流学习

## 博客的技术栈

这个博客使用了以下技术栈：

- **前端**：Vue 2 + Vue Router + Axios
- **后端**：Spring Boot 3 + JPA
- **数据库**：MySQL 8
- **部署**：Docker Compose

## 未来计划

我计划在这里分享：

- 技术学习笔记
- 项目开发经验
- 生活感悟随笔
- 读书心得体会

希望这里的内容能对你有所帮助！

感谢你的访问 ❤️', 
1, 128, TRUE),

('Vue 2 项目最佳实践指南', 
'本文总结了Vue 2项目开发中的一些最佳实践，包括项目结构、组件设计、状态管理等方面。', 
'# Vue 2 项目最佳实践指南

Vue 2 虽然已经不是最新版本，但仍然在很多项目中广泛使用。本文总结一些实践经验。

## 项目结构

推荐的项目结构如下：

```
src/
├── api/          # API 请求
├── assets/       # 静态资源
├── components/   # 公共组件
├── router/       # 路由配置
├── store/        # Vuex 状态管理
├── utils/        # 工具函数
├── views/        # 页面组件
├── App.vue
└── main.js
```

## 组件设计原则

1. **单一职责**：每个组件只负责一件事
2. **Props向下，Events向上**：遵循单向数据流
3. **合理拆分**：既不过度拆分，也不过于臃肿

## 性能优化技巧

- 使用 `v-once` 渲染静态内容
- 合理使用 `keep-alive` 缓存组件
- 长列表使用虚拟滚动
- 图片懒加载

## 总结

掌握这些最佳实践，可以让你的 Vue 2 项目更加健壮和可维护。', 
1, 256, TRUE),

('Spring Boot 3 入门教程', 
'Spring Boot 3 带来了许多新特性，本文将带你快速入门。', 
'# Spring Boot 3 入门教程

Spring Boot 3 是 Spring 框架的最新重大版本，带来了许多激动人心的新特性。

## 主要特性

### 1. 需要 Java 17+

Spring Boot 3 最低要求 Java 17，这意味着你可以使用更多现代 Java 特性。

### 2. 原生编译支持

通过 GraalVM 原生镜像，可以大幅提升启动速度和减少内存占用。

### 3. Jakarta EE 9+

从 javax.* 迁移到 jakarta.*，需要注意包名变化。

## 快速开始

1. 创建项目：使用 Spring Initializr
2. 添加依赖：spring-boot-starter-web
3. 编写代码：创建 Controller
4. 运行项目：mvn spring-boot:run

## 示例代码

```java
@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot 3!";
    }
}
```

## 总结

Spring Boot 3 是一次重要的版本升级，建议新项目直接使用。', 
1, 512, TRUE),

('Docker Compose 实战指南', 
'使用 Docker Compose 来编排多容器应用，简化开发和部署流程。', 
'# Docker Compose 实战指南

Docker Compose 是一个用于定义和运行多容器 Docker 应用的工具。

## 为什么使用 Docker Compose？

- **简化配置**：一个 YAML 文件定义所有服务
- **一键启动**：`docker compose up` 启动所有服务
- **环境一致**：开发、测试、生产环境保持一致

## 基本概念

- **Service**：一个容器实例
- **Network**：容器间的网络
- **Volume**：数据持久化

## 示例配置

```yaml
version: "3.8"
services:
  web:
    build: ./frontend
    ports:
      - "3000:80"
  api:
    build: ./backend
    ports:
      - "8000:8000"
  db:
    image: mysql:8
    environment:
      MYSQL_ROOT_PASSWORD: root
```

## 常用命令

- `docker compose up -d`：后台启动
- `docker compose down`：停止并删除
- `docker compose logs`：查看日志
- `docker compose ps`：查看状态

## 总结

Docker Compose 是容器编排的利器，强烈推荐使用！', 
4, 384, TRUE);

-- 文章标签关联
INSERT INTO article_tags (article_id, tag_id) VALUES
(1, 1), (1, 2), (1, 7), (1, 8),
(2, 1), (2, 4), (2, 7), (2, 9),
(3, 2), (3, 3), (3, 8), (3, 9),
(4, 5), (4, 8), (4, 9);

-- 评论数据
INSERT INTO comments (nickname, email, content, article_id, approved) VALUES
('技术小白', 'test1@example.com', '写得太好了，学到了很多！', 1, TRUE),
('代码农', 'test2@example.com', '博客设计很漂亮，期待更多文章！', 1, TRUE),
('Vue爱好者', 'test3@example.com', '这些实践建议非常实用，感谢分享！', 2, TRUE),
('Java开发者', 'test4@example.com', 'Spring Boot 3 确实有很多改进，文章讲解清晰。', 3, TRUE),
('运维工程师', 'test5@example.com', 'Docker Compose 确实方便，已经在用了。', 4, TRUE);
