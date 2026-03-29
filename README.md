# Bilibili视频下载工具

一个使用Java实现的B站视频下载工具，支持通过视频URL下载视频到本地。

## 功能特性

- ✅ 支持通过B站视频URL下载视频
- ✅ 自动解析视频信息（标题、CID等）
- ✅ 显示下载进度和文件大小
- ✅ 简单易用的命令行界面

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

### 方法一：直接运行（开发模式）
```bash
mvn exec:java -Dexec.mainClass="com.bilibili.downloader.Main"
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

1. 运行程序后，输入B站视频的URL，例如：
   ```
   https://www.bilibili.com/video/BV1Zq4y1R7RV/
   ```

2. 程序会自动解析视频信息并开始下载

3. 下载完成后，视频文件会保存在当前目录下，文件名格式为：`视频标题.flv`

## 项目结构

```
bilibili-downloader/
├── pom.xml                    # Maven配置文件
├── README.md                  # 项目说明文档
└── src/
    └── main/
        └── java/
            └── com/
                └── bilibili/
                    └── downloader/
                        ├── Main.java               # 程序入口
                        └── BilibiliDownloader.java # 核心下载逻辑
```

## 注意事项

1. 本工具仅用于学习和研究目的，请遵守B站的使用条款和相关法律法规
2. 部分视频可能需要登录才能下载，本工具暂不支持登录功能
3. 下载速度取决于网络状况和B站服务器限制
4. 请尊重视频作者的版权，不要将下载的视频用于商业用途

## 技术栈

- Java 11
- Maven
- Apache HttpClient
- Fastjson
- Jsoup

## License

MIT