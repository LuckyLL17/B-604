# 墨染轩 - 个人博客系统

一个前后端分离的个人博客系统，采用东方水墨美学设计风格。

## 🌟 功能特性

### 前台功能
- 📝 文章展示、分类、标签筛选
- 🔍 文章搜索
- 📚 文章归档
- 💬 文章评论
- 📱 响应式布局，支持移动端

### 后台功能
- 📄 文章管理（增删改查）
- 📁 分类管理
- 🏷️ 标签管理

## 🛠️ 技术栈

### 前端
- **框架**: Vue 2.7
- **路由**: Vue Router 3
- **HTTP**: Axios
- **样式**: SCSS
- **构建**: Vue CLI 5

### 后端
- **框架**: Spring Boot 3.2
- **数据库**: MySQL 8.0
- **ORM**: Spring Data JPA
- **构建**: Maven

### 部署
- Docker
- Docker Compose
- Nginx

## 📁 项目结构

```
├── frontend/                # 前端项目
│   ├── src/
│   │   ├── api/            # API 请求
│   │   ├── assets/         # 静态资源
│   │   │   └── styles/     # SCSS 样式
│   │   ├── components/     # 公共组件
│   │   ├── router/         # 路由配置
│   │   ├── views/          # 页面组件
│   │   ├── App.vue
│   │   └── main.js
│   ├── public/
│   ├── Dockerfile
│   ├── nginx.conf
│   └── package.json
│
├── backend/                 # 后端项目
│   ├── src/main/java/com/blog/
│   │   ├── config/         # 配置类
│   │   ├── controller/     # 控制器层
│   │   ├── dto/            # 数据传输对象
│   │   ├── entity/         # 实体类
│   │   ├── repository/     # 数据访问层
│   │   ├── service/        # 业务逻辑层
│   │   └── BlogApplication.java
│   ├── src/main/resources/
│   │   └── application.yml
│   ├── Dockerfile
│   └── pom.xml
│
├── database/               # 数据库
│   └── init.sql           # 初始化脚本
│
├── docker-compose.yml     # Docker Compose 配置
└── README.md
```

## 🚀 快速开始

### 使用 Docker Compose（推荐）

1. **确保已安装 Docker 和 Docker Compose**

2. **克隆项目**
   ```bash
   git clone <repository-url>
   cd personal-blog
   ```

3. **一键启动**
   ```bash
   docker compose up
   ```

4. **访问应用**
   - 前端：http://localhost:3000
   - 后端 API：http://localhost:8000
   - MySQL：localhost:3306

5. **停止应用**
   ```bash
   docker compose down
   ```

6. **查看日志**
   ```bash
   # 查看所有服务日志
   docker compose logs -f
   
   # 查看特定服务日志
   docker compose logs -f backend
   docker compose logs -f frontend
   docker compose logs -f mysql
   ```

### 本地开发

#### 后端

1. **环境要求**
   - JDK 17+
   - Maven 3.6+
   - MySQL 8.0

2. **配置数据库**
   ```bash
   # 创建数据库
   mysql -u root -p < database/init.sql
   ```

3. **修改配置** (`backend/src/main/resources/application.yml`)
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/blog_db
       username: root
       password: your_password
   ```

4. **启动后端**
   ```bash
   cd backend
   mvn spring-boot:run
   ```

#### 前端

1. **环境要求**
   - Node.js 16+
   - npm 8+

2. **安装依赖**
   ```bash
   cd frontend
   npm install
   ```

3. **启动开发服务器**
   ```bash
   npm run serve
   ```

4. **构建生产版本**
   ```bash
   npm run build
   ```

## 📡 API 接口

### 文章接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/articles | 获取文章列表（分页） |
| GET | /api/articles/{id} | 获取文章详情 |
| GET | /api/articles/category/{id} | 按分类获取文章 |
| GET | /api/articles/tag/{id} | 按标签获取文章 |
| GET | /api/articles/search?keyword= | 搜索文章 |
| GET | /api/articles/hot | 热门文章 |
| GET | /api/articles/recent | 最新文章 |
| POST | /api/articles | 创建文章 |
| PUT | /api/articles/{id} | 更新文章 |
| DELETE | /api/articles/{id} | 删除文章 |

### 分类接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/categories | 获取所有分类 |
| GET | /api/categories/{id} | 获取分类详情 |
| POST | /api/categories | 创建分类 |
| PUT | /api/categories/{id} | 更新分类 |
| DELETE | /api/categories/{id} | 删除分类 |

### 标签接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/tags | 获取所有标签 |
| GET | /api/tags/{id} | 获取标签详情 |
| POST | /api/tags | 创建标签 |
| PUT | /api/tags/{id} | 更新标签 |
| DELETE | /api/tags/{id} | 删除标签 |

### 评论接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/comments/article/{id} | 获取文章评论 |
| POST | /api/comments | 发表评论 |
| DELETE | /api/comments/{id} | 删除评论 |

## 🔧 配置说明

### 环境变量

| 变量名 | 描述 | 默认值 |
|--------|------|--------|
| MYSQL_HOST | MySQL 主机 | localhost |
| MYSQL_DATABASE | 数据库名 | blog_db |
| MYSQL_USER | 数据库用户 | root |
| MYSQL_PASSWORD | 数据库密码 | root123 |

### 端口映射

| 服务 | 容器端口 | 主机端口 |
|------|----------|----------|
| 前端 | 80 | 3000 |
| 后端 | 8000 | 8000 |
| MySQL | 3306 | 3306 |

## 📝 开发说明

### 代码规范
- 后端遵循阿里巴巴 Java 开发规范
- 前端使用 Vue 官方风格指南
- RESTful API 设计规范

### 目录约定
- 组件命名使用 PascalCase
- 文件命名使用 kebab-case 或 PascalCase
- API 模块化管理

## 🐛 常见问题

### Q: Docker 构建失败？
A: 确保 Docker 有足够的内存（建议 4GB+），清理旧镜像后重试：
```bash
docker system prune -a
docker compose build --no-cache
```

### Q: 数据库连接失败？
A: 检查 MySQL 容器是否正常启动：
```bash
docker compose logs mysql
```

### Q: 前端无法访问后端 API？
A: 检查 nginx 配置和后端服务是否正常运行。

## 📄 许可证

MIT License

---

感谢使用墨染轩博客系统！如有问题，欢迎提交 Issue。
