package com.example.springbootweb01.Service;

import com.example.springbootweb01.pojo.User;

import java.util.List;

public interface UserService {

    /**
     * 查询所有用户信息
     * @return
     */
    public List<User> findAll();

}
