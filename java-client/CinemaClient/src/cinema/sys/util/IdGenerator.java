package cinema.sys.util;//Util包通常都是工具类包

import java.util.Random;

/**
 * id生成器
 */
public class IdGenerator {

    private static Random RANDOM=new Random();

    private static  final char[] characters=
    {
            'a','b','c','d','e','f','g','h','i','j','k', 'l',
            'm','n','o','p','q', 'r','s','t','u','v','w','x',
            'y', 'z','0','1','2','3','4','5','6','7','8','9'
    };

    /**
     *
     * @param length 用户名长度
     * @return 返回用户名
     */
    public static String genetateId(int length)
    {
        StringBuilder sb=new StringBuilder("RXXJ_");
        for(int i=0;i<length;i++)
        {
            int index=RANDOM.nextInt(characters.length);
            sb.append(characters[index]);
        }
        return sb.toString();
    }
}
