package com.machine.platform1.controller;

import com.machine.platform1.entity.Machineinfo;
import com.machine.platform1.entity.Orderform;
import com.machine.platform1.entity.Workinfo;
import com.machine.platform1.mapper.MachineinfoMapper;
import com.machine.platform1.mapper.OrderformMapper;
import com.machine.platform1.mapper.WorkinfoMapper;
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
public class aboutMeController {
    @GetMapping("/mySubmitWork")
    public List<Workinfo> mySubmitWork(@RequestParam String userName) throws IOException {
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession = sqlSessionFactory.openSession(true);
        WorkinfoMapper aMap = aSession.getMapper(WorkinfoMapper.class);
        List<Workinfo> listA=aMap.mySubmitWork(userName);
        return listA;
    }
    @GetMapping("/mySubmitMachine")
    public List<Machineinfo> mySubmitMachine(@RequestParam String userName) throws IOException {
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession = sqlSessionFactory.openSession(true);
        MachineinfoMapper aMap = aSession.getMapper(MachineinfoMapper.class);
        List<Machineinfo> listA=aMap.mySubmitMachine(userName);
        return listA;
    }
    @GetMapping("/myOrder")
    public List<Orderform> myOrder(@RequestParam String userName) throws IOException {
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession = sqlSessionFactory.openSession(true);
        OrderformMapper aMap = aSession.getMapper(OrderformMapper.class);
        List<Orderform> listA=aMap.myOrder(userName);
        return listA;
    }
}
