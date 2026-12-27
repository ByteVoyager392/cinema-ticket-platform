package cinema.sys.task;

import cinema.sys.Message.Message;
import cinema.sys.Util.SocketUtil;

import java.net.Socket;

public class MessageProcessTask implements Runnable {

    private Socket client;

    public MessageProcessTask(Socket client)
    {
        this.client=client;
    }
    /**
     * 消息处理任务
     */
    @Override
    public void run() {
        Message msg= SocketUtil.receiveMsg(client);
        System.out.println(msg);
        if(msg!=null)
        {
            System.out.println(msg.getAction());
        }

    }
}
