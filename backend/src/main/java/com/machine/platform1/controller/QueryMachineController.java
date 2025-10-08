package com.machine.platform1.controller;

import com.machine.platform1.entity.MU;
import com.machine.platform1.entity.Machineinfo;
import com.machine.platform1.entity.Userinfo;
import com.machine.platform1.mapper.MachineinfoMapper;
import com.machine.platform1.mapper.UserinfoMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@RestController
public class QueryMachineController {
    @GetMapping("/QueryMachienPage")
    public List<MU> findByPage(@RequestParam Integer pageNum,@RequestParam Integer pageSize) throws IOException {
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession=sqlSessionFactory.openSession(true);
        MachineinfoMapper aMap =aSession.getMapper(MachineinfoMapper.class);
        List<Machineinfo> listA =aMap.findByPage(pageNum,pageSize);


        Userinfo singleB=null;
        ArrayList<MU> listC=new ArrayList<MU>();;
        UserinfoMapper bMap =aSession.getMapper(UserinfoMapper.class);

        for(int i=0;i<pageSize;i++){
            singleB= bMap.findByNickname(listA.get(i).getOwner());

            listC.add(new MU());
            listC.get(i).setOwner(listA.get(i).getOwner());
            listC.get(i).setPrice(listA.get(i).getPrice());
            listC.get(i).setMileageFee(listA.get(i).getMileageFee());
            listC.get(i).setNotes(listA.get(i).getNotes());
            listC.get(i).setType(listA.get(i).getType());
            listC.get(i).setSeries(listA.get(i).getSeries());
            listC.get(i).setScope(listA.get(i).getScope());

            listC.get(i).setAvatarUrl(singleB.getAvatarUrl());
            listC.get(i).setPhone(singleB.getPhone());
            listC.get(i).setPos(singleB.getPos());
        }


        return listC;
    }
}
