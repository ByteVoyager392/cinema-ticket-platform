package cinema.sys.Message;

import java.io.Serializable;

public class Message<T> implements Serializable {
    /**
     * 行为
     */
    private String action;
    /**
     * 携带数据
     */
    private T data;

    public Message(String action, T data)
    {
        this.action=action;
        this.data=data;
    }
    public String getAction() {
        return action;
    }

    public T getData() {
        return data;
    }

    @Override
    public String toString() {
        return action+"=>"+data;
    }
}
