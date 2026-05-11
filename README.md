# 无人机实时监控与空域管理系统

## 技术栈
- 前端：原生 HTML / CSS / JavaScript
- 后端：Spring Boot 3 + Spring Data JPA
- 数据库：MySQL 8.0
- 部署：Docker Compose

## 启动方式
1. 确保 Docker Desktop 已启动。
2. 在项目根目录执行：
   ```bash
   docker compose up --build
   ```
3. 打开浏览器访问：
   - 前端：http://localhost:3000
   - 后端：http://localhost:8080
   - 健康检查：http://localhost:8080/api/health
   - 数据库：localhost:3307

## 登录信息
- 账号：admin
- 密码：123456

## 数据说明
- 项目不使用前端 Mock 数据，列表和统计都来自 MySQL。
- 首次启动时会自动执行 `schema.sql` 和 `data.sql`，提供可直接查看的初始化数据。
- 前端新增、编辑、删除、上报位置、写入飞行日志都会直接操作数据库。

## 主要功能
- 无人机管理：新增、编辑、删除、列表展示
- 空域管理：新增、编辑、删除、多边形坐标管理
- 实时位置：上报最新位置并刷新展示
- 飞行日志：新增和删除日志记录
- 实时态势图：展示空域与最新无人机位置
- 空域预警：对禁飞区、限飞区做碰撞判断
- 登录页：进入系统前先登录，再进入监控控制台

## 目录结构
- `backend/`：后端 Spring Boot 工程
- `frontend/`：前端静态页面与 Nginx 配置
- `docker-compose.yml`：一键编排 MySQL、后端和前端

## 说明
- 所有界面文案均为中文。
- 删除操作使用自定义弹窗确认，不使用浏览器原生弹窗。
