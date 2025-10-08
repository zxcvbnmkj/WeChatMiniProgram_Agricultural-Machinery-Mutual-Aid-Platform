package com.machine.platform1.controller;

import com.alibaba.druid.util.StringUtils;
import com.machine.platform1.common.Result;
import com.machine.platform1.entity.Machineinfo;
import com.machine.platform1.entity.Userinfo;
import com.machine.platform1.mapper.MachineinfoMapper;
import com.machine.platform1.mapper.UserinfoMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
public class InsertUserInfoController {
    @PostMapping("/NameUrl")
    public Result insertNU(HttpServletRequest request, @RequestBody Userinfo ui) throws IOException {
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession = sqlSessionFactory.openSession(true);
        UserinfoMapper aMap = aSession.getMapper(UserinfoMapper.class);
        //判断数据库中是否有这名用户了
        //无则把ui存入数据库中
        Userinfo testUI=aMap.findByNickname(ui.getNickName());
        //未找到用户时返回的对象值是null
        System.out.println(testUI);
        //做一个用户是否存在的判断，防止用户反复登录时，每次都把用户插入数据库
        if(testUI==null) aMap.insert(ui);
        else System.out.println("按用户名查找返回值不为空，数据库中已经有这名用户了，不需要插入");
        return Result.success();
    }

    @PostMapping("/PhonePos")
    public Result insertPP(HttpServletRequest request, @RequestBody Userinfo ui) throws IOException {
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession = sqlSessionFactory.openSession(true);
        UserinfoMapper aMap = aSession.getMapper(UserinfoMapper.class);

        return Result.success();
    }
}

