package cinema.sys.menu;

import java.util.ArrayList;
import java.util.List;

/**
 * 菜单
 */
public class Menu {
    /**
     * 菜单编号
     */
    private int order;
    /**
     * 菜单名称
     */
    private String name;

    public int getOrder() {
        return order;
    }

    public Menu getParent() {
        return parent;
    }

    public String getName() {
        return name;
    }

    public List<Menu> getChildren() {
        return children;
    }

    public void setChildren(List<Menu> children) {
        this.children = children;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    /**
     * 触发行为
     */
    private String action;
    /**
     * 子菜单列表
     */
    private List<Menu> children = new ArrayList<>();
    /**
     * 父菜单
     */
    private Menu parent;

    public Menu(int order, String name, String action, Menu parent) {
        this.order = order;
        this.name = name;
        this.action = action;
        this.parent = parent;
    }
    public Menu(int order, String name, String action) {
        this(order,name,action,null);
    }

    /**
     * 添加子菜单
     * @param child 子菜单
     */
    public void addChild(Menu child)
    {
       children.add(child);
    }

    @Override
    public String toString() {
        return order+"."+name;
    }
}
