package cinema.sys.starter;

import cinema.sys.Message.Message;
import cinema.sys.Util.SocketUtil;
import cinema.sys.task.MessageProcessTask;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * 影院服务器
 */
public class CinemaServer {
    private ServerSocket serverSocket;
    public CinemaServer(int port) throws IOException {
        this.serverSocket=new ServerSocket(port);
    }

    /**
     * 服务器启动
     */
    public void start()
    {
        while(true)
        {
            try {
                //等待客户端连接
                Socket client=serverSocket.accept();
                //利用线程处理任务
               new Thread(new MessageProcessTask(client)).start();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    static void main() {
        try {
            CinemaServer server=new CinemaServer(8888);
            server.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
