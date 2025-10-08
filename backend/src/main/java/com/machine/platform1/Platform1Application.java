package com.machine.platform1;

import com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceAutoConfigure;
import com.machine.platform1.entity.Adminlogin;
import com.machine.platform1.exceps.CustomException;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

//这是springboot的启动类
//@Component
@SpringBootApplication(exclude = {DruidDataSourceAutoConfigure.class,DataSourceAutoConfiguration.class})
//在springboot的启动类上加上该注解，再在mapper的每个接口上都加上@Re
//这样为了生成mapper文件夹下接口的实现类
//@MapperScan("com.machine.platform1.mapper.*")
public class Platform1Application {
    public static void main(String[] args) throws CustomException {
        SpringApplication.run(Platform1Application.class, args);
        System.out.println("启动类执行成功");
//        ApplicationContext ctx = new
//                AnnotationConfigApplicationContext(SpringConfig.class);
//        System.out.println("IOC容器初始化执行成功");
    }
}
