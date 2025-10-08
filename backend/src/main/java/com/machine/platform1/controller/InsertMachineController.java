package com.machine.platform1.controller;

import com.machine.platform1.SpringConfig;
import com.machine.platform1.common.Result;
import com.machine.platform1.entity.Machineinfo;
import com.machine.platform1.mapper.MachineinfoMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
public class InsertMachineController {
    @PostMapping("/machineInsert")
    //GET不能写作@RequestBody Machineinfo mi，GET请求没有请求体
    public Result insertM(HttpServletRequest request,@RequestBody Machineinfo mi) throws IOException {
        System.out.println("小程序访问后端成功");
        System.out.println(mi);
        //把mi存入数据库中
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession=sqlSessionFactory.openSession(true);
        MachineinfoMapper aMap =aSession.getMapper(MachineinfoMapper.class);
        aMap.insert(mi);
        return Result.success();
    }

}
