package com.example.springbootweb01.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/*
* 用户信息
* */

@Data // getter setter toString
@AllArgsConstructor //  有参构造
@NoArgsConstructor //  无参构造
public class User {


    //对于基本类型使用包装类
    private Integer id;
    private String username;
    private String password;
    private String name;
    private Integer age;
    private LocalDateTime updateTime;

}
