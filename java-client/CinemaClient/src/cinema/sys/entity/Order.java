package cinema.sys.entity;

import java.util.Date;
/**
 * 订单
 */
public class Order {
    /**
     * 编号
     */
    private String id;
    /**
     * 影片名称
     */
   private String filmname;
    /**
     * 开始时间
     */
   private Date begin;
    /**
     * 结束时间
     */
   private  Date end;
    /**
     * 座位信息
     */
   private String seatInfo;
    /**
     * 订单状态 1-正常 0-退订中 2-已退订
     */
   private int state=1;
    /**
     * 座位所有者
     */
   private String owner;

}
