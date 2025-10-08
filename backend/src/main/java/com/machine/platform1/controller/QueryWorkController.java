package com.machine.platform1.controller;

import com.machine.platform1.entity.*;
import com.machine.platform1.mapper.MachineinfoMapper;
import com.machine.platform1.mapper.UserinfoMapper;
import com.machine.platform1.mapper.WorkinfoMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.http.HttpHeaders;
import java.util.ArrayList;
import java.util.List;

@RestController
public class QueryWorkController {
    @GetMapping("/QueryWorkPage")

    public List<WU> findByPage(@RequestParam Integer pageNum, @RequestParam Integer pageSize, HttpServletResponse resp) throws IOException {
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession=sqlSessionFactory.openSession(true);
        WorkinfoMapper aMap =aSession.getMapper(WorkinfoMapper.class);
        List<Workinfo> listA =aMap.findByPage(pageNum,pageSize);
        System.out.println(listA);

        Userinfo singleB=null;
        ArrayList<WU> listC=new ArrayList<>();;
        UserinfoMapper bMap =aSession.getMapper(UserinfoMapper.class);

        for(int i=0;i<pageSize;i++){
            singleB= bMap.findByNickname(listA.get(i).getPublisher());

            listC.add(new WU());
            listC.get(i).setPublisher(listA.get(i).getPublisher());
            listC.get(i).setWorkType(listA.get(i).getWorkType());
            listC.get(i).setWorkDescribe(listA.get(i).getWorkDescribe());
            listC.get(i).setWorkTime(listA.get(i).getWorkTime());
            listC.get(i).setWorkPos(listA.get(i).getWorkPos());


            listC.get(i).setAvatarUrl(singleB.getAvatarUrl());
            listC.get(i).setPhone(singleB.getPhone());

        }
        System.out.println(listC);

        int ListSum=aMap.ListSum();
        String str=String.valueOf(ListSum);
        //设置响应头
        resp.addHeader("totalNum",str);
        return listC;
    }

}
