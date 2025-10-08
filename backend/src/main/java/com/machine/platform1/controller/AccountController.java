//package com.machine.platform1.controller;
//
//import cn.hutool.core.collection.CollectionUtil;
//import cn.hutool.core.util.StrUtil;
//import com.machine.platform1.common.Result;
//import com.machine.platform1.common.ResultCode;
//import com.machine.platform1.entity.Adminlogin;
//import com.machine.platform1.exceps.CustomException;
//import com.machine.platform1.mapper.AdminloginMapper;
//
//import org.apache.ibatis.io.Resources;
//import org.apache.ibatis.session.SqlSession;
//import org.apache.ibatis.session.SqlSessionFactory;
//import org.apache.ibatis.session.SqlSessionFactoryBuilder;
//import org.springframework.web.bind.annotation.*;
//
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpSession;
//import java.io.IOException;
//import java.io.InputStream;
//import java.util.List;
//
////负责登录页面的控制类
////加在方法地址的上面
//@RequestMapping(value = "/accountController")
//@RestController
//public class AccountController {
//    @PostMapping("/login")
//    //@RequestBody表示获取请求体，要获取什么类型的请求体？就要在该注解后面写类名
//    public Result login(HttpServletRequest request, @RequestBody Adminlogin al) throws CustomException, IOException {
//        System.out.println("用户输入的用户名和密码是:");
//        System.out.println(al.getAdminName()+","+al.getAdminPassword());
//        //账户或密码为空
//        if(StrUtil.isBlank(al.getAdminName())||StrUtil.isBlank(al.getAdminPassword())){
//            System.out.println("发生错误--账号或密码为空");
//            throw new CustomException(ResultCode.USER_ACCOUNT_ERROR);
//        }
//
////        ApplicationContext ctx = new
////                AnnotationConfigApplicationContext(SpringConfig.class);
////        AdminService as= ctx.getBean(AdminService.class);
////        as.temp();
//        Adminlogin adminInfo= login(al.getAdminName(),al.getAdminPassword());
//        System.out.println(adminInfo.getAdminName());
//
//        HttpSession session=request.getSession();
//        session.setAttribute("adminUser",adminInfo);
//        session.setMaxInactiveInterval(60*24);
//        //return Result.success();
//        return Result.success(adminInfo);
//    }
//
//
//    public  Adminlogin login(String name,String password) throws CustomException, IOException {
//
//        String resource = "DBconfig.xml";
//        InputStream inputStream = Resources.getResourceAsStream(resource);
//        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
//        SqlSession aSession=sqlSessionFactory.openSession(true);
////        AdminloginMapper am =aSession.getMapper(AdminloginMapper.class);
////
////        List<Adminlogin> list=am.findName(name);
//        if(CollectionUtil.isEmpty(list)){
//            System.out.println("发生错误--该用户名不存在（数据库中没有这个用户名）");
//            throw new CustomException(ResultCode.USER_NONEXIST_ERROR);
//        }
//        if(!password.equals(list.get(0).getAdminPassword())){
//            System.out.println("密码错误");
//            throw new CustomException(ResultCode.PASSWORD_ERROR);
//        }
//        return list.get(0);
//    }
////    @GetMapping("/index")
////    public Object index(HttpServletRequest request){
////        HttpSession session=request.getSession();
////        Object info=session.getAttribute("adminUser");
////        return info;
////    }
//}
//
//
//
