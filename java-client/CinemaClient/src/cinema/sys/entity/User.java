package cinema.sys.entity;
//实体包的命名：entity 实体  model 模型   bo（business object）业务对象  vo（view object）视图对象
//dto（data Transfer Object）数据传输对象
//pojo（plain ordinary Java object）简单Java对象   domain领域模型
/*

 */
public class User {
    /**
     * 用户名
     */
    private String username;
    /**
     * 密码
     */
    private  String password;
    /**
     * 安全码
     */
    private String securityCode;
    /**
     * 管理标识
     */
    private boolean manager;
    /**
     * 用户状态  1-正常  0-冻结
     */
    private int state=1;

}
