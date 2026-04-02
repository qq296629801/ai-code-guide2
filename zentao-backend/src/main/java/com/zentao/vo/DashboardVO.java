package com.zentao.vo;

import java.io.Serializable;
import java.util.List;

/**
 * 仪表盘视图对象
 *
 * @author developer
 * @date 2024-01-01
 */
public class DashboardVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long productCount;

    private Long projectCount;

    private Long activeBugCount;

    private Long pendingTaskCount;

    private List<TaskVO> myTasks;

    private List<BugVO> myBugs;

    public Long getProductCount() {
        return productCount;
    }

    public void setProductCount(Long productCount) {
        this.productCount = productCount;
    }

    public Long getProjectCount() {
        return projectCount;
    }

    public void setProjectCount(Long projectCount) {
        this.projectCount = projectCount;
    }

    public Long getActiveBugCount() {
        return activeBugCount;
    }

    public void setActiveBugCount(Long activeBugCount) {
        this.activeBugCount = activeBugCount;
    }

    public Long getPendingTaskCount() {
        return pendingTaskCount;
    }

    public void setPendingTaskCount(Long pendingTaskCount) {
        this.pendingTaskCount = pendingTaskCount;
    }

    public List<TaskVO> getMyTasks() {
        return myTasks;
    }

    public void setMyTasks(List<TaskVO> myTasks) {
        this.myTasks = myTasks;
    }

    public List<BugVO> getMyBugs() {
        return myBugs;
    }

    public void setMyBugs(List<BugVO> myBugs) {
        this.myBugs = myBugs;
    }
}
