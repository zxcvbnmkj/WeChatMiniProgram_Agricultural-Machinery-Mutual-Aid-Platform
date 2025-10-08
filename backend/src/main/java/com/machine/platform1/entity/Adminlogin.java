package com.machine.platform1.entity;

import javax.persistence.Table;
import java.io.Serializable;

@Table(name = "AdminLogin")
public class Adminlogin implements Serializable {
    private String adminName="";

    private String adminPassword="";

    private static final long serialVersionUID = 1L;

    public String getAdminName() {
        return adminName;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName == null ? null : adminName.trim();
    }

    public String getAdminPassword() {
        return adminPassword;
    }

    public void setAdminPassword(String adminPassword) {
        this.adminPassword = adminPassword == null ? null : adminPassword.trim();
    }
    //不加这个，打印本类的对象得到的是地址.一般选择使用get方法来获取本类信息
//    @Override
//    public String toString(){
//        return "管理员名字是"+adminName;
//    }
}