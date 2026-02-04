package com.example.springbootweb01.dao.impl;

import cn.hutool.core.io.IoUtil;
import com.example.springbootweb01.dao.UserDao;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Repository
//@Component //这个注解代表当前类交给IOC容器管理
public class UserDaoimpl implements UserDao {

    @Override
    public List<String> findall() {

        //InputStream in = new FileInputStream("C:\\Users\\21223\\Desktop\\heima_coder\\springboot-web-01\\src\\main\\resources\\static");
        InputStream in = this.getClass().getClassLoader().getResourceAsStream("static/User.txt");
        ArrayList<String> lines = IoUtil.readLines(in, StandardCharsets.UTF_8, new ArrayList<>());
        return lines;

    }

}
