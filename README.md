# Bilibili视频下载工具

一个使用Java Spring Boot实现的B站视频下载工具，支持通过REST API下载视频到本地。

## 功能特性

- ✅ 基于Spring Boot的REST API服务
- ✅ 支持通过B站视频URL下载视频
- ✅ 自动解析视频信息（标题、CID等）
- ✅ 显示下载进度和文件大小
- ✅ 支持HTTP GET请求调用

## 运行环境

- JDK 11 或更高版本
- Maven 3.6 或更高版本

## 依赖安装

1. 克隆项目到本地
```bash
git clone <repository-url>
cd bilibili-downloader
```

2. 使用Maven安装依赖
```bash
mvn clean install
```

## 启动指令

### 方法一：开发模式运行
```bash
mvn spring-boot:run
```

### 方法二：打包成JAR文件运行
1. 打包项目
```bash
mvn clean package
```

2. 运行JAR文件
```bash
java -jar target/bilibili-downloader-1.0-SNAPSHOT.jar
```

## 使用说明

服务启动后，默认运行在 `http://localhost:8080`

### API接口

#### 1. 获取欢迎信息
```
GET http://localhost:8080/
```

#### 2. 下载视频
```
GET http://localhost:8080/download?url=https://www.bilibili.com/video/BV1Zq4y1R7RV/
```

**参数说明：**
- `url`: B站视频的完整URL

**返回结果：**
- 成功：`下载成功`
- 失败：`下载失败: 错误信息`

### 示例

使用浏览器或curl调用：
```bash
curl "http://localhost:8080/download?url=https://www.bilibili.com/video/BV1Zq4y1R7RV/"
```

## 项目结构

```
bilibili-downloader/
├── pom.xml                    # Maven配置文件
├── README.md                  # 项目说明文档
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── bilibili/
    │   │           └── downloader/
    │   │               ├── BilibiliDownloaderApplication.java  # Spring Boot主类
    │   │               ├── BilibiliDownloader.java             # 核心下载逻辑
    │   │               ├── controller/
    │   │               │   └── BilibiliDownloaderController.java  # REST API控制器
    │   │               └── service/
    │   │                   └── BilibiliDownloaderService.java     # 业务服务层
    │   └── resources/
    │       └── application.properties  # Spring Boot配置文件
    └── test/
        └── java/
```

## 注意事项

1. 本工具仅用于学习和研究目的，请遵守B站的使用条款和相关法律法规
2. 部分视频可能需要登录才能下载，本工具暂不支持登录功能
3. 下载速度取决于网络状况和B站服务器限制
4. 请尊重视频作者的版权，不要将下载的视频用于商业用途

## 技术栈

- Java 11
- Spring Boot 2.7.18
- Maven
- Apache HttpClient
- Fastjson
- Jsoup

## License

MIT