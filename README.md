# C++ Simple HTTP Server

**基于 C++ 和 Winsock 的简易 HTTP 服务器设计与实现**

## 1. 项目简介

本项目旨在使用 C++ 和 Windows Winsock API，从底层网络通信开始，实现一个简易的 HTTP/1.1 服务器。

项目不依赖大型 HTTP 框架，通过手动实现 TCP Socket 通信、HTTP 请求解析和 HTTP 响应生成，理解 Web 服务器的基本工作原理。

最终目标是能够通过浏览器访问本地服务器，例如：

```text
http://localhost:8080
```

并正确接收 HTTP 请求、处理请求路径、返回对应的网页内容。

## 2. 项目目标

- 使用 Winsock API 实现 TCP 网络通信。
- 完成 Socket 创建、地址绑定、连接监听和连接接受。
- 接收并解析浏览器发送的 HTTP 请求。
- 提取 HTTP 请求方法和访问路径。
- 根据不同请求路径生成对应的 HTTP 响应。
- 实现基本的 HTTP 状态码和响应头。
- 支持浏览器访问本地服务器。

## 3. 技术栈

| 技术 | 用途 |
|---|---|
| C++ | 核心开发语言 |
| Windows Winsock 2 | 网络通信接口 |
| TCP | 可靠的数据传输 |
| HTTP/1.1 | 应用层通信协议 |
| Git | 版本控制 |
| GitHub | 代码托管与团队协作 |
| VS Code | 开发环境 |

## 4. 项目架构

项目采用模块化设计，将网络通信和 HTTP 协议处理分开。

### 4.1 Server 模块

负责底层网络通信。

主要功能：

- Winsock 初始化与清理
- 创建 TCP Socket
- 绑定服务器 IP 地址和端口
- 监听客户端连接
- 接受客户端连接
- 接收客户端数据
- 发送服务器响应

### 4.2 HTTP 模块

负责 HTTP 协议相关处理。

主要功能：

- 解析 HTTP 请求
- 提取请求方法和访问路径
- 判断请求资源
- 生成 HTTP 状态行
- 生成 HTTP 响应头
- 组织 HTTP 响应正文

### 4.3 程序入口

`main.cpp` 负责协调 Server 模块和 HTTP 模块，组织服务器的整体运行流程。

## 5. 项目目录结构

```text
cpp-hello-world-server/
│
├── main.cpp
│
├── server.h
├── server.cpp
│
├── http.h
├── http.cpp
│
├── README.md
└── .gitignore
```

## 6. HTTP 通信流程

```text
浏览器发起 HTTP 请求
          |
          v
Server 接受客户端连接
          |
          v
Server 接收请求数据
          |
          v
HTTP 模块解析请求
          |
          v
提取请求路径
          |
          v
生成 HTTP 响应
          |
          v
Server 发送响应数据
          |
          v
浏览器接收并显示内容
```

## 7. 开发进度

### 已完成

- [x] 创建 GitHub 仓库
- [x] 配置 C++ 开发环境
- [x] 完成 Git 基础协作配置
- [x] 学习 HTTP 请求与响应的基本结构
- [x] 实现 Winsock 初始化
- [x] 实现 TCP Socket 创建
- [x] 实现 Socket 地址绑定
- [x] 创建 HTTP 模块头文件
- [x] 编写基础 HTTP 响应生成函数

### 开发中 / 计划实现

- [ ] 实现 HTTP 请求路径提取
- [ ] 实现不同路径对应不同响应
- [ ] 实现 Socket 监听与连接接受
- [ ] 实现客户端数据接收
- [ ] 实现 HTTP 响应发送
- [ ] 完成 Server 与 HTTP 模块整合
- [ ] 实现浏览器访问测试
- [ ] 完善异常处理和资源释放

## 8. 编译环境

目前以 Windows 和 MinGW-w64 G++ 为开发环境。

编译 Winsock 程序时需要链接：

```bash
-lws2_32
```

待模块整合完成后，将补充完整的项目编译命令和运行说明。

## 9. 团队协作

项目使用 Git 和 GitHub 进行版本控制。

采用分支开发模式：

- `main`：稳定主分支
- `feature/http`：HTTP 模块开发
- `feature/winsock`：Winsock 网络通信模块
- 其他功能分支：根据实际开发任务创建

功能完成后通过 Pull Request 进行代码审查和合并。

## 10. 项目说明

本项目主要用于学习 C++ 网络编程、TCP Socket 通信、HTTP 协议和模块化软件开发。

当前项目仍处于开发阶段，尚未实现完整的 HTTP 服务器功能。