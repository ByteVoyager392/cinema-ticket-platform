# C++ 客户端（cpp-client）

影院选票平台的 C++ 原生客户端，只服务**普通用户（USER）**的购票流程：注册、登录、查看场次、查看座位图、订座、查看我的订单、取消订单。

商家端、管理端功能由 Java 客户端提供，本客户端不实现。

## 技术栈

| 技术 | 用途 |
| --- | --- |
| C++17 | 客户端开发语言 |
| Windows Winsock 2 | TCP 连接（链接 `ws2_32`） |
| NDJSON | 与服务端 8889 端口的一行请求 / 一行响应协议，UTF-8 |
| nlohmann/json | JSON 解析与生成（单头文件，放 `third_party/nlohmann/json.hpp`） |
| CMake 或 MinGW 直接编译 | 构建 |

## 目录结构

```text
cpp-client/
├── README.md
├── examples/
│   └── http-server-demo/     早期学习用的 Winsock HTTP 服务器示例（不参与主工程编译）
└── （下方为计划目录，随开发逐步创建）
    ├── src/
    │   ├── main.cpp          入口：解析 host / port，启动控制台菜单
    │   ├── TcpClient.*       connect / sendAll / readLine / close
    │   ├── Protocol.*        buildRequest / parseResponse
    │   ├── CinemaApi.*       每个网关命令对应一个方法
    │   ├── Model.h           场次、座位图、订单等视图结构
    │   ├── ConsoleMenu.*     未登录菜单、用户菜单、座位图渲染
    │   └── Utf8.h            控制台 UTF-8 输出设置
    ├── third_party/nlohmann/json.hpp
    ├── tests/                mock 服务端、并发订座压测
    └── CMakeLists.txt
```

> `examples/` 下的示例代码属于学习阶段产物，与主客户端**不在同一次编译中**（示例自带一个 `main()`，主客户端也只有一个 `main()`，二者互不引用）。

## 开发约定

1. **一次连接一条请求**：客户端每次调用新建 TCP 连接，发送一行 JSON，读取一行响应，然后关闭。
2. **不改动业务规则**：座位是否可售、订单能否取消，全部以服务端返回结果为准，客户端不做本地判断。
3. **不直接读写数据文件**：客户端源码中不出现任何 `data/*.obj` 的读写。
4. **token 只放内存**：不写磁盘、不打印到日志。
5. **错误按 code 分支**：不要根据 `message` 文本判断结果。
6. **中文输出**：源文件保存为 UTF-8，程序启动时设置控制台代码页为 UTF-8。

## 与示例程序的关系

`examples/http-server-demo` 是最初练习 Winsock 时写的 8080 端口静态文件 HTTP 服务器，只完成到 `bind` 阶段。它保留在这里是为了留下学习记录，不再作为项目主体，也不要把它改造成客户端——客户端按上表新建文件。

示例可单独编译运行：

```bat
cd cpp-client\examples\http-server-demo
g++ main.cpp http.cpp -o http-demo.exe -lws2_32
```

## 协议与分工

- 通信协议、命令、错误码、请求响应样例：`docs/protocol.md`。
- 模块划分、实现顺序与负责人：`docs/架构与分工表.md`。
- 分支与提交规则：`docs/git-workflow.md`。
