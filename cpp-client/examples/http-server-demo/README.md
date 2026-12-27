# http-server-demo（学习示例，非项目主体）

这是本项目最早期的练习代码：用 C++ + Winsock 手工实现一个简易 HTTP 服务器，目标是通过浏览器访问 `http://127.0.0.1:8080` 看到本地网页。

## 当前状态

| 文件 | 内容 |
| --- | --- |
| `main.cpp` | Winsock 初始化、创建 TCP Socket、绑定 8080，随后关闭。**尚未实现 `listen` / `accept`，因此启动后会立即退出。** |
| `http.h` / `http.cpp` | `makeResponse()` 返回一段写死的 `200 OK` + `Hello World!`，尚未被 `main` 调用。 |

## 编译

```bat
g++ main.cpp http.cpp -o http-demo.exe -lws2_32
```

或使用 MSVC：

```bat
cl /EHsc /std:c++17 main.cpp http.cpp ws2_32.lib
```

## 说明

- 本目录**不参与**影院选票平台 C++ 客户端的编译，二者各有自己的 `main()`。
- 后续若继续练手，可以在这里补 `listen` / `accept` / 静态文件读取；项目主体的客户端代码请放在 `cpp-client/src`。
