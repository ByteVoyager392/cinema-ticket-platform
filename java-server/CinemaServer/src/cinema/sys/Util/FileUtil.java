package cinema.sys.Util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 文件操作工具类
 */
public class FileUtil {
    /**
     * 用户存档文件
     */
    public static final String USER_FILE="D:\\javanetlearning\\user.obj";
    /**
     * 影片存档文件
     */
    public static final String FILM_FILE="D:\\javanetlearning\\film.obj";
    /**
     * 播放计划存档文件
     */
    public static final String FILM_PLAN_FILE="D:\\javanetlearning\\filmPlan.obj";
    /**
     * 影厅存档文件
     */
    public static final String FILM_HALL_FILE="D:\\javanetlearning\\filmHall.obj";
    /**
     * 订单存档文件
     */
    public static final String ORDER_FILE="D:\\javanetlearning\\order.obj";
    /**
     * 解冻申请存档文件
     */
    public static final String UNFROZEN_APPLY_FILE="D:\\javanetlearning\\unfrozenApply.obj";

    /**
     * 保存给定的列表数据至给定的路径文件
     * @param datalist 列表数据
     * @param path 给定的路径
     * @return 是否成功保存
     * @param <T> 因为不清楚保存的具体数据类型，因此使用泛型
     */
    public static<T> boolean saveData(List<T> datalist,String path)
    {
        File file=new File(path);
        File parent=file.getParentFile();
        if(!parent.exists())
        {
            parent.mkdirs();
        }
        try(OutputStream os=new FileOutputStream(file);
        ObjectOutputStream oos=new ObjectOutputStream(os)) {
            oos.writeObject(datalist);
            oos.flush();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 从给定路径的文件中读取数据
     * @param path 路径
     * @return
     * @param <T> 因为不清楚文件中读取的数据是什么类型，因此使用泛型
     */
    public static<T> List<T> readData(String path)
    {
        try (InputStream is=new FileInputStream(path);
        ObjectInputStream ois=new ObjectInputStream(is)){
            return (List<T>)ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
