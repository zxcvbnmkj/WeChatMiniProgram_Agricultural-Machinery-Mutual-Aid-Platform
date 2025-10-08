package com.machine.platform1.controller;

import com.machine.platform1.common.Result;
import com.machine.platform1.entity.Machineinfo;
import com.machine.platform1.entity.Workinfo;
import com.machine.platform1.mapper.MachineinfoMapper;
import com.machine.platform1.mapper.WorkinfoMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.InputStream;

@RestController
public class InsertWorkController {
    @PostMapping("/workInsert")
    public Result insertM(HttpServletRequest request, @RequestBody Workinfo wi) throws IOException {
        String resource = "DBconfig.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession aSession=sqlSessionFactory.openSession(true);
        WorkinfoMapper aMap =aSession.getMapper(WorkinfoMapper.class);
        aMap.insert(wi);
        return Result.success();
    }
}
