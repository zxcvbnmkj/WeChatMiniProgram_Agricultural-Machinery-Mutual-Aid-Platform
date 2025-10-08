package com.machine.platform1.controller;

import cn.hutool.core.util.StrUtil;
import com.machine.platform1.common.Result;
import com.machine.platform1.entity.IS;
import com.machine.platform1.entity.MU;
import com.machine.platform1.entity.Machineinfo;
import com.machine.platform1.entity.Orderform;
import com.machine.platform1.mapper.MachineinfoMapper;
import com.machine.platform1.mapper.OrderformMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import static cn.hutool.core.util.StrUtil.NULL;

@RestController
public class InsertOrderFormController {
    @PostMapping("/orderInsert")
    public int insertO(HttpServletRequest request, @RequestBody Orderform of) throws IOException {
        System.out.println(of);

        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession=sqlSessionFactory.openSession(true);
        OrderformMapper aMap =aSession.getMapper(OrderformMapper.class);
        //为什么不能使用if(of.getWorkArea==NULL)
        if(StrUtil.isBlank(of.getWorkArea())){
            System.out.println("检测到area为空");
            of.setWorkArea("用户未填写");
        }
        aMap.insert(of);

        return aMap.getID();
    }
    @GetMapping("/changeStatus")
    public Result changeStatus(@RequestParam Integer id,@RequestParam String status) throws IOException {
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession = sqlSessionFactory.openSession(true);
        OrderformMapper aMap = aSession.getMapper(OrderformMapper.class);
       aMap.changeStatus(id,status);
        return Result.success();
    }
    }
