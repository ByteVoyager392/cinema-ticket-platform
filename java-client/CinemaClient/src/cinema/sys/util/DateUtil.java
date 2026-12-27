package cinema.sys.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 日期工具类
 */
public class DateUtil {
    /**
     * 日期转字符串
     * @param date 日期
     * @return 日期转字符串的结果字符串
     */
    public static String date2str(Date date)
    {
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(date);
    }

    /**
     * 字符串转日期
     * @param dataStr 输入的日期字符串
     * @return 转换后的日期
     * @throws ParseException 解析异常
     */
    public static Date str2Date(String dataStr) throws ParseException {
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.parse(dataStr);
    }
}
