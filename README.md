# 情侣恋爱记录打卡小程序 - LoveCheck

一款基于 Spring Boot + MySQL 的情侣恋爱记录打卡微信小程序后端服务。

## 技术栈

### 后端
- **框架**: Spring Boot 3.2.0
- **JDK**: 17
- **ORM**: MyBatis-Plus 3.5.5
- **数据库**: MySQL 8.0
- **缓存**: Redis 7.x
- **认证**: JWT
- **文件存储**: 阿里云 OSS
- **API文档**: Knife4j (Swagger)

### 前端
- **平台**: 微信小程序原生开发
- **UI组件库**: Vant Weapp

## 项目结构

```
love-check/
├── love-check-api/                    # 后端 Spring Boot 项目
│   ├── src/main/java/com/lovecheck/
│   │   ├── common/                   # 公共模块
│   │   │   ├── config/               # 配置类
│   │   │   ├── exception/            # 自定义异常
│   │   │   ├── handler/              # 全局异常处理器
│   │   │   ├── interceptor/          # JWT认证拦截器
│   │   │   └── result/               # 统一响应体
│   │   ├── controller/               # 控制器层
│   │   ├── service/                  # 服务层
│   │   ├── mapper/                   # Mapper层
│   │   ├── entity/                   # 实体类
│   │   └── LoveCheckApplication.java
│   ├── src/main/resources/
│   │   └── application.yml
│   └── pom.xml
│
├── love-check-miniapp/                # 小程序前端
│   ├── pages/                         # 页面
│   ├── app.js / app.json / app.wxss
│   └── project.config.json
│
└── sql/                               # 数据库脚本
    └── schema.sql
```

## 核心功能

### 1. 微信登录认证
- 微信授权登录
- JWT Token 认证
- Token 刷新机制

### 2. 情侣匹配绑定
- 生成 6 位邀请码
- 邀请码验证匹配
- 情侣关系管理
- 解绑功能

### 3. 恋爱打卡
- 每日打卡
- 打卡历史记录
- 连续打卡天数计算
- 打卡状态查询

### 4. 其他功能
- 纪念日管理
- 倒计时
- 亲密记录
- 文案发布
- 消息通知

## 快速开始

### 后端启动

1. 创建数据库并执行建表脚本
```bash
mysql -u root -p < sql/schema.sql
```

2. 修改配置文件 `application.yml`
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/love_check
    username: root
    password: your-password
  redis:
    host: localhost
    port: 6379

wx:
  miniapp:
    appid: wxc438d33fef11920d
    secret: your-app-secret
```

3. 启动项目
```bash
cd love-check-api
mvn spring-boot:run
```

### 小程序开发

1. 使用微信开发者工具打开 `love-check-miniapp` 目录
2. 修改 `app.js` 中的 `baseUrl` 为你的后端地址
3. 填写 AppID 为 wxc438d33fef11920d

## API 文档

启动后端服务后，访问：
- Swagger UI: http://localhost:8080/api/v1/doc.html
- Knife4j: http://localhost:8080/api/v1/doc.html

## 配置说明

### 微信小程序配置
- AppID: wxc438d33fef11920d
- 需要在微信公众平台配置服务器域名和业务域名

### 阿里云 OSS 配置
- 需要配置 endpoint、bucket-name、access-key-id、access-key-secret

## 开发规范

### 后端
- 遵循 RESTful API 设计规范
- 使用 MyBatis-Plus 简化数据库操作
- 统一使用 Result 响应格式
- 异常使用 BusinessException 抛出

### 前端
- 使用微信小程序原生语法
- 统一的请求封装
- 统一的错误处理

## 许可证

MIT License
