搭建web服务器，使用Spring Boot框架

-   技术栈：

    JDK 25、Spring Boot 4.2.1、Gradle 9.9.4（依赖版本集中管理在 gradle/libs.versions.toml，不使用 BOM）

-   基础设施（Docker）：

    MySQL 8.4、Redis 8、RabbitMQ 4（含管理台），定义在 docker-compose.yml

## 启动

1. 启动基础设施：

```
$ docker compose up -d
```

2. 编译、打包：

```
$ ./gradlew clean build
```

3. 运行：

```
$ java -jar build/libs/sample-1.0.0.jar
```

或者

```
$ ./gradlew bootRun
```

应用监听 18899 端口。

## 测试

```
$ ./gradlew test
```

集成测试覆盖：JPA 与缓存、Redis Hash 仓储、异步任务、RabbitMQ 端到端（发布请求、监听处理、取回响应）。
运行测试前需先通过 docker compose 启动基础设施。

## 功能入口

- 首页：http://localhost:18899/ 返回 Hello World
- Druid 监控：http://localhost:18899/druid/ 用户名 admin，密码 123
- RabbitMQ 管理台：http://localhost:15673/ 用户名 sample，密码 sample123

MQ 请求响应（交换机 exam_request，路由键 exam.request，响应进入队列 exam.response）：

input:

```json
{"sn": "111111", "id_num": "420411197804162117"}
```

output:

```json
{"sn": "111111", "status_code": 0, "status_info": "正常"}
```
