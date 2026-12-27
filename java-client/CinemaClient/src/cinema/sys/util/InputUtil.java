package cinema.sys.util;

import cinema.sys.menu.MenuManager;

import java.text.ParseException;
import java.util.Date;
import java.util.Scanner;

/**
 * 输入工具类
 */
public class InputUtil {

    private static final Scanner SCANNER=new Scanner(System.in);

    /**
     * 从控制台获取给定范围内的整数
     * @param tip 提示
     * @param min 最小值
     * @param max 最大值
     * @return 获取到的合法数字
     */
    public static  int getInputInteger(String tip,int min,int max)
    {
        System.out.println(tip);
        while(true)
        {
            if(SCANNER.hasNextInt())
            {
                int number =SCANNER.nextInt();
                if(number >=min&& number <= max)
                {
                    return number;
                }
                else
                {
                    System.out.printf("请输入%d到%d范围内的数\n",min,max);
                }
            }
            else
            {
                System.out.printf("输入错误，请输入%d到%d范围内的数\n",min,max);
                SCANNER.next();
            }
        }
    }

    /**
     * 从控制台获取一个字符串
     * @param tip 提示
     * @return 获取到的字符串
     */
    public static String getInputText(String tip)
    {
        System.out.println(tip);
        return SCANNER.next();
    }

    /**
     * 从控制台获取一个日期
     * @param tip 提示信息
     * @return 日期
     */
    public static Date getInputDate(String tip)
    {
        System.out.println(tip);
        while(true) {

            String datestr = SCANNER.nextLine();
            try {
                return DateUtil.str2Date(datestr);
            } catch (ParseException e) {
                System.out.println("输入错误，请重新输入，日期格式为yyyy-MM-dd HH:mm:ss");
            }
        }
    }
}
