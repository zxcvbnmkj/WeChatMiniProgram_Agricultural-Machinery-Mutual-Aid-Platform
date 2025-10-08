package com.machine.platform1.mapper;

import com.machine.platform1.entity.Adminlogin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;
//import tk.mybatis.mapper.common.Mapper;


import java.util.List;
//Mapper代理开发方法
//1，在.xml文件中写查询语句
//2，新建一个接口类，类中方法名与xml里面的id相等
//3，在主函数中调用接口方法，则实际上会执行xml中的SQL查询语句
@Component
public interface AdminloginMapper{
    List<Adminlogin> findName(@Param("adminName")String adminName);
}

