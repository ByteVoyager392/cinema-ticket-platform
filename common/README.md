# 公共模块（common）· 计划中

Java 服务端与 Java 客户端共用的模块，只放"被两边使用、但不含业务流程"的内容。

## 计划中的内容

| 包 | 内容 |
| --- | --- |
| `entity` | User、Seller、Film、FilmHall、FilmPlan、Order、UnfrozenApply |
| `message` | `Message<T>`（8888 协议的载体）等通用结果对象 |
| `command` | 命令常量（全部唯一，不允许重复值） |
| `dto` | JSON 请求 / 响应视图对象（不含密码、安全码） |
| `util` | 公共校验、编号生成、时间工具 |

## 约束

- 不依赖 `java-server` 和 `java-client`，避免循环依赖。
- 不写业务判断；业务规则只能出现在服务端 `service` 层。
- C++ 客户端不引用本模块，它与服务端之间只有 JSON 协议。

## 状态

尚未开始编码。实体字段与约束见需求规格说明书（`docs/`），模块划分见 `docs/架构与分工表.md`。
