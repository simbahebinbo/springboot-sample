搭建web服务器，使用Spring Boot框架

-   技术栈：

    JDK 25、Spring Boot 4.2.1、Gradle 9.9.4（依赖版本集中管理在 gradle/libs.versions.toml）

-   启动：

    运行server工程的Application即可启动
    
    
* Instructions:
    运行系统： ubuntu 18.04
    安装gradle：


```
   $ sudo apt install gradle
```


启动后端：
        进入settings.gradle所在目录，执行命令：

        ```
        $ gradle wrapper
        ```

        编译、打包：
        ```
        $ ./gradlew clean build
        ```

        打包的jar包已经包含web子项目的输出内容.

        运行:
        进入settings.gradle所在目录，执行命令：
        ```
        $ ./gradlew bootRun
        ```

        或者

        ``` 
        $ java -jar build/libs/sample-1.0.0.jar
        ```





此时启动后端，后端监听8899端口

        

访问方式：
input: 
{"sn": "111111",       
 "id_num":"420411197804162117"
} 
    
output: 
{
  "sn": "111111",
  "status_code": 0,
  "status_info":""  
}

浏览器中, 打开 http://IP:PORT/druid/login.html， 输入用户名：admin，密码：123 进入监控界面

打开 http://IP:PORT/  进入网页

