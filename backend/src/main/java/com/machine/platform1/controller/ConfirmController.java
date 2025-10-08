package com.machine.platform1.controller;


import com.machine.platform1.entity.Orderform;

import com.machine.platform1.mapper.OrderformMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
public class ConfirmController {
    @GetMapping("/ownerConfirm")
    public List<Orderform> searchConfirm(@RequestParam String machineOwner) throws IOException{
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession = sqlSessionFactory.openSession(true);
        OrderformMapper aMap = aSession.getMapper(OrderformMapper.class);
//        System.out.println(machineOwner);
        //错误是这个引号吗
 //       List<Orderform> listA = aMap.selectByOwnerName("machineOwner");
//        System.out.println(listA);
//        return listA;
        List<Orderform> listB=aMap.selectByID(machineOwner);
        return listB;
    }
    @GetMapping("/informWorkPublisher")
    public List<Orderform> informWorkPublisher(@RequestParam String workPublisher) throws IOException{
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession = sqlSessionFactory.openSession(true);
        OrderformMapper aMap = aSession.getMapper(OrderformMapper.class);
        List<Orderform> listB=aMap.informPublisher(workPublisher);
        return listB;
    }
    @GetMapping("/completedORnot")
    public List<Orderform> completedORnot(@RequestParam String workPublisher) throws IOException{
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession = sqlSessionFactory.openSession(true);
        OrderformMapper aMap = aSession.getMapper(OrderformMapper.class);
        List<Orderform> listB=aMap.IScompleted(workPublisher);
        return listB;
    }

}
