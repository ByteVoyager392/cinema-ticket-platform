# 8889 NDJSON 通信协议 v1.0

C++ 客户端与 Java 服务端之间的通信协议。内容依据《影院选票平台需求规格说明书 v1.0》第 9.3 节整理，未新增任何未确认字段。

> 状态：已按需求基线整理，等待三人确认后冻结。冻结后任何命令、字段、错误码的改动都必须先改本文档，再改代码。

## 1. 传输约定

| 项 | 约定 |
| --- | --- |
| 传输层 | TCP，默认端口 8889 |
| 编码 | UTF-8，不带 BOM |
| 报文格式 | NDJSON：每行一条完整 JSON，以 `LF` 结尾（服务端兼容行尾可选 `CR`） |
| 连接模型 | 一个连接只处理一条请求：客户端发一行，服务端回一行，随后服务端关闭连接 |
| 请求大小上限 | 64 KiB |
| 读取超时 | 10 秒 |
| 未知字段 | 忽略 |
| 缺失必填字段 / 类型不符 / JSON 语法错误 | 返回 `-1` |
| 多层格式化 JSON | 不支持 |

## 2. 请求格式

| 字段 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `cmd` | String | 是 | 命令名，区分大小写，`camelCase` |
| `seq` | int | 是 | 客户端自增序号，服务端原样回显 |
| `token` | String | 条件必填 | 受保护命令必须带；`ping`、`register`、`login`、`recoverPassword`、`applyUnfreeze` 不需要 |
| `data` | Object | 否 | 命令参数，缺省按空对象处理 |

```json
{"cmd":"login","seq":1,"data":{"username":"alice","password":"123456"}}
```

## 3. 响应格式

| 字段 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `cmd` | String | 是 | 回显命令；无法解析时为空串 |
| `seq` | int | 是 | 回显序号；无法解析时为 0 |
| `code` | int | 是 | 结果码，见第 5 节 |
| `message` | String | 是 | 面向用户的中文说明，**不可作为程序判断依据** |
| `data` | Object | 否 | 成功时的业务数据，无数据时为空对象 |

```json
{"cmd":"login","seq":1,"code":1,"message":"登录成功","data":{"role":"USER","token":"...","expiresInSeconds":7200}}
```

## 4. 命令清单（P0）

| cmd | 需要 token | 请求 data | 响应 data |
| --- | --- | --- | --- |
| `ping` | 否 | `{}` | `serverVersion`、`serverTime` |
| `register` | 否 | `username`、`password`、`securityCode` | `username` |
| `login` | 否 | `username`、`password` | `role`、`token`、`expiresInSeconds` |
| `logout` | 是 | `{}` | `{}` |
| `listPlans` | 是 | `filmName`（可选） | `items`（数组） |
| `seatMap` | 是 | `planId` | `planId`、`rows`、`cols`、`sold` |
| `book` | 是 | `planId`、`row`、`col` | `orderId` |
| `listMyOrders` | 是 | `{}` | `items`（数组） |
| `cancelOrder` | 是 | `orderId` | `{}` |

P1（一期不实现）：`modifyOrderSeat`（`orderId`、`row`、`col`）、`recoverPassword`、`applyUnfreeze`。

### 4.1 `listPlans.items[]` 元素

`planId`、`filmName`、`actor`、`cinemaName`、`hallName`、`playDate`、`beginTime`、`endTime`、`rows`、`cols`、`totalSeats`、`remainingSeats`

### 4.2 `seatMap.sold[]` 元素

`row`、`col`（仅包含状态为正常的订单占用的坐标）

### 4.3 `listMyOrders.items[]` 元素

`orderId`、`planId`、`filmName`、`cinemaName`、`hallName`、`playDate`、`beginTime`、`endTime`、`row`、`col`、`state`、`createdAt`

`state`：1 正常，2 已退订。

## 5. 结果码

| code | 含义 | 典型场景 |
| --- | --- | --- |
| 1 | 成功 | 登录成功、订座成功 |
| 0 | 通用失败 | 持久化失败、未知运行错误 |
| -1 | 请求格式或参数非法 | JSON 语法错误、缺字段、坐标越界、命令不存在 |
| -2 | 未认证 | 缺 token、token 无效、token 过期 |
| -3 | 无权限 | 非 USER 订座、操作他人订单 |
| -4 | 对象不存在 | 用户、场次、订单不存在 |
| -5 | 冲突 | 账号重复、座位已售 |
| -6 | 凭据错误 | 密码或安全码错误（账号不存在也用此码） |
| -7 | 账号状态不允许 | 待审核、审核不通过、已冻结 |
| -8 | 业务状态不允许 | 场次已开始、订单已退订、商家已冻结 |
| -9 | 服务端内部错误 | 未预期异常（不返回堆栈） |

## 6. 样例

**查询场次**

```json
{"cmd":"listPlans","seq":2,"token":"<token>","data":{"filmName":""}}
{"cmd":"listPlans","seq":2,"code":1,"message":"查询成功","data":{"items":[{"planId":"P001","filmName":"示例影片","actor":"主演","cinemaName":"示例影院","hallName":"1号厅","playDate":"2026-12-30","beginTime":"19:00","endTime":"21:00","rows":8,"cols":12,"totalSeats":96,"remainingSeats":90}]}}
```

**座位图**

```json
{"cmd":"seatMap","seq":3,"token":"<token>","data":{"planId":"P001"}}
{"cmd":"seatMap","seq":3,"code":1,"message":"查询成功","data":{"planId":"P001","rows":8,"cols":12,"sold":[{"row":1,"col":3},{"row":2,"col":5}]}}
```

**订座成功**

```json
{"cmd":"book","seq":4,"token":"<token>","data":{"planId":"P001","row":1,"col":2}}
{"cmd":"book","seq":4,"code":1,"message":"订座成功","data":{"orderId":"O0001"}}
```

**订座冲突**

```json
{"cmd":"book","seq":4,"token":"<token>","data":{"planId":"P001","row":1,"col":3}}
{"cmd":"book","seq":4,"code":-5,"message":"该座位已售出","data":{}}
```

**取消订单**

```json
{"cmd":"cancelOrder","seq":6,"token":"<token>","data":{"orderId":"O0001"}}
{"cmd":"cancelOrder","seq":6,"code":1,"message":"取消成功","data":{}}
```

## 7. token 规则

- 登录成功签发随机 token，至少 128 位随机熵；默认有效期 7200 秒，可配置。
- 服务端内存保存 token → 账号、角色、过期时间；重启后全部失效。
- 缺少、不存在或过期 → `-2`。
- 账号被冻结或主动退出后立即失效。
- token 不写日志、不写数据文件；C++ 客户端只保存在进程内存。

## 8. 客户端实现要点

1. 每次请求 **新建连接 → 发一行 → 读一行 → 关闭**，不要复用连接。
2. 发送时 `send` 可能只发出部分字节，必须循环发完；发送后 `shutdown(SD_SEND)` 再读。
3. 接收必须循环 `recv` 累积到出现 `\n` 或对端关闭，不能假设一次 `recv` 拿到完整响应。
4. 响应 `seq` 与请求不一致视为协议错乱，直接报错，不要继续按内容解析。
5. 结果判断只用 `code`，`message` 只用于展示。
6. 控制台输出 UTF-8（Windows 需设置输出代码页），源文件保存为 UTF-8。

## 9. 变更流程

1. 提出方修改本文档并在团队内说明。
2. 甲方（服务端）确认字段与错误码可实现。
3. 乙方（C++ 协议层）确认解析逻辑可落地。
4. 三方确认后再改代码；禁止代码先改、文档后补。
