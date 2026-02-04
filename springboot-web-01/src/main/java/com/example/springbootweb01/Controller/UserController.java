package com.example.springbootweb01.Controller;


import cn.hutool.core.io.IoUtil;
import com.example.springbootweb01.Service.UserService;
import com.example.springbootweb01.Service.impl.UserServiceimpl;
import com.example.springbootweb01.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;


/**
 * 用户信息的Controller
 */
@RestController//作用:将controler返回值作为响应体的数据直接响应,返回值是对象/集合->json->响应
public class UserController {

    //属性注入
//    @Autowired
//    private UserService UserService ;

    //方式二:构造函数注入
    //final的作用表示,一旦这个对象被初始化后就不能改变了
//    private final UserService UserService ;
//
////    @Autowired    -->如果当前类中只存在一个构造函数,@Autowired注解可以省略
//    public UserController(UserService userService) {
//        UserService = userService;
//    }

//方式三:setter注入
private UserService UserService ;

    @Autowired
    public void setUserService(UserService userService) {
        UserService = userService;
    }

    @RequestMapping("/list")
    public List<User> list() throws Exception {

        //1.调用Service,获取数据

        List<User> userlist = UserService.findAll();

        //2.返回数据
        return userlist;

    }
}
