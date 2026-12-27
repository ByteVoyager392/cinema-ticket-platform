package cinema.sys.util;

import cinema.sys.Message.Message;

import java.io.*;
import java.net.Socket;

/**
 * 套接字工具类
 */
public class SocketUtil {

    private  static  final String IP="localhost";

    private static final int PORT=8888;

    /**
     * 向服务器发送消息
     * @param msg 消息
     * @return 返回的消息
     * @param <T> 因为不确定发送消息携带的数据类型
     * @param <V> 因为不确定接收消息的数据类型
     */
    public static <T,V> V sendMessage(Message<T> msg)
    {
        try {
            Socket client=new Socket(IP,PORT);
            //获取输出流
            OutputStream os=client.getOutputStream();
            //将输出流包装为对象流
            ObjectOutputStream oos=new ObjectOutputStream(os);
            oos.writeObject(msg);
            oos.flush();
            //告诉服务器信息传输完毕
            client.shutdownOutput();
            //获取输入流
            InputStream is=client.getInputStream();
            //将输入流包装成对象输入流
            ObjectInputStream ois=new ObjectInputStream(is);
            V result=(V)ois.readObject();
            client.shutdownInput();
            return result;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
