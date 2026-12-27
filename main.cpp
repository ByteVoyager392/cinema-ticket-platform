#include <iostream>
#include <winsock2.h>

int main(){
    //保存Winsock初始化信息
    WSADATA wsaData;

    //初始化Winsock 2.2
    int result = WSAStartup(MAKEWORD(2,2),&wsaData);

    //检查初始化是否成功
    if(result != 0){
        std::cout << "Winsock intialization failed!" << std::endl;
        return 1;
    }

    std::cout << "Winsock initialization successful!" << std::endl;

    //创建一个用于网络通信的Socket
    SOCKET serverSocket = socket(AF_INET,SOCK_STREAM,IPPROTO_TCP);

    //检查Socket是否创建成功
    if(serverSocket == INVALID_SOCKET){
        std::cout << "Socket creation failed" << std::endl;
        WSACleanup();
        return 1;
    }

    std::cout << "Socket creation successful!" << std::endl;

    //创建一个地址容器
    sockaddr_in serverAddr{};

    //使用IPv4地址格式
    serverAddr.sin_family = AF_INET;

    //允许通过本机所有IPv4地址访问
    serverAddr.sin_addr.s_addr = INADDR_ANY;

    //设置服务器端口号为8080
    serverAddr.sin_port = htons(8080);

    //将Socket绑定到指定的IP地址和端口
    int bindResult = bind(serverSocket,(sockaddr*)&serverAddr,sizeof(serverAddr));

    //检查是否绑定成功
    if(bindResult == SOCKET_ERROR){
        std::cout << "Socket binding failed!" << std::endl;
        closesocket(serverSocket);
        WSACleanup();
        return 1;
    }

    std::cout << "Socket binding successful!" << std::endl;

    //开始监听
    if (listen(serverSocket, SOMAXCONN)==SOCKET_ERROR){
        std::cout << "Listen failed" << WSAGetLastError() << std::endl;
        closesocket(serverSocket);
        WSACleanup();
        return 1;
    }
    std::cout << "Listening on port 8080..." << std::endl;
    
    // 接受客户端连接
    SOCKET clientSocket = accept(serverSocket, nullptr, nullptr);
    if (clientSocket == INVALID_SOCKET) {
        std::cout << "Accept failed: " << WSAGetLastError() << std::endl;
        closesocket(serverSocket);
        WSACleanup();
        return 1;
    }
    std::cout << "Client connected!" << std::endl;

    // 接收浏览器请求
    char buffer[4096] = {};
    int bytes = recv(clientSocket, buffer, sizeof(buffer) - 1, 0);
    if (bytes > 0) {
        std::cout << "Received:\n" << buffer << std::endl;
    }


    // 关闭客户端和服务端Socket
    closesocket(clientSocket);
    closesocket(serverSocket);

    //清理Winsock资源
    WSACleanup();


    return 0;//滚木
}