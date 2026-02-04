package com.example.springbootweb01.Service.impl;

import com.example.springbootweb01.Service.UserService;
import com.example.springbootweb01.dao.UserDao;
import com.example.springbootweb01.dao.impl.UserDaoimpl;
import com.example.springbootweb01.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
//@Component //这个注解代表当前类交给IOC容器管理
public class UserServiceimpl implements UserService {

    @Autowired //代表应用程序运行时会自动查找该类型的bean对象,并赋值给该成员变量
    private UserDao UserDao;

    @Override
    public List<User> findAll() {

        //1.先去调用dao获取数据
        List<String> lines = UserDao.findall();

        //2.解析用户信息,封装为User对象 - list集合
        List userlist = lines.stream().map(line -> {
            String[] parts = line.split(",");
            Integer id = Integer.parseInt(parts[0]);
            String username = parts[1];
            String password = parts[2];
            String name = parts[3];
            Integer age = Integer.parseInt(parts[4]);
            LocalDateTime updateTime = LocalDateTime.parse(parts[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            return new User(id, username, password, name, age, updateTime);
        }).toList();

        return userlist;

    }
}
