package cinema.sys.entity;

import java.util.Date;
/**
 * 影片播放计划
 */
public class FilmPlan {
    /**
     * 编号
     */
    private String id;
    /**
     * 影片
     */
    private Film film;
    /**
     * 影厅
     */
    private FilmHall filmhall;
    /**
     * 开始时间
     */
    private Date begin;
    /**
     * 结束时间
     */
    private Date end;

}
