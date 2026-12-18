\# 校园社团活动管理系统



基于 Spring Boot + Spring MVC + MyBatis-Plus + MySQL + HTML/Bootstrap 的 B/S 系统。



\## 功能

\- 普通用户：注册登录、活动组合分页查询、活动详情、在线报名/取消报名、个人报名记录

\- 管理员：社团管理、活动管理（海报上传/批量删除）、活动报名名单、AOP 操作日志与耗时监控



\## 启动方式

1\. 执行 SQL 初始化 `campus\_club\_db`

2\. 修改 `src/main/resources/application.yml` 中的数据库账号密码

3\. 运行 `CampusClubApplication`

4\. 访问 `http://localhost:8080/login.html`

