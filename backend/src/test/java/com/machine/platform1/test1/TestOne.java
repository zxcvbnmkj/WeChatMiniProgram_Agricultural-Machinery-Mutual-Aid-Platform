//package com.machine.platform1.test1;
//
//import com.machine.platform1.SpringConfig;
//import com.machine.platform1.entity.Adminlogin;
//import com.machine.platform1.entity.Machineinfo;
//import com.machine.platform1.exceps.CustomException;
//
//
//import com.machine.platform1.mapper.AdminloginMapper;
//
//import com.machine.platform1.mapper.MachineinfoMapper;
//import org.apache.ibatis.io.Resources;
//import org.apache.ibatis.session.SqlSession;
//import org.apache.ibatis.session.SqlSessionFactory;
//import org.apache.ibatis.session.SqlSessionFactoryBuilder;
//import org.junit.jupiter.api.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.ApplicationContext;
//import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//import org.springframework.stereotype.Component;
//import org.springframework.test.context.ContextConfiguration;
//import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
//
//import javax.annotation.Resource;
//import java.io.IOException;
//import java.io.InputStream;
//import java.util.List;
//@Component
//public class TestOne {
////    @Autowired
////   private Machineinfo data;
//    @Test
//    //测试方法返回值必须为void
//    void TestOne() throws IOException {
//        String resource = "DBconfig.xml";
//        InputStream inputStream = Resources.getResourceAsStream(resource);
//        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
//        SqlSession aSession=sqlSessionFactory.openSession(true);
//        MachineinfoMapper aMap =aSession.getMapper(MachineinfoMapper.class);
//        ApplicationContext ctx = new
//                AnnotationConfigApplicationContext(SpringConfig.class);
//        Machineinfo data= ctx.getBean(Machineinfo.class);
//        data.setOwner("小王");
//        data.setType("割草机");
//        System.out.println(data);
//        aMap.insert(data);
//    }
//}
