#include "http.h" // 引入 HTTP 模块的头文件 

    // 生成 HTTP 响应，并以字符串的形式返回
    std::string makeResponse(){
        
        std::string body = "Hello World!"; // 存放 HTTP 响应正文

        std::string response = "HTTP/1.1 200 OK\r\n"
                               "Content-Type: text/plain\r\n"
                               "Content-Length: " + std::to_string(body.size()) +
                               "\r\n"
                               "\r\n" +
                               body;

        return response;

    }