package com.maven.mymap01;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class map04demo {
    public static void main(String[] args) {
        //map集合的第三种遍历方式


        //1.创建Map集合的对象
        Map<String, String> map = new HashMap<>();

        //2.添加元素
        //键:人物的名字
        //值:名人名言
        map.put("毛泽东", "人民军队的宗旨是全心全意为人民服务");
        map.put("邓小平", "科学技术是生产力");
        map.put("周恩来", "为中华之崛起而读书");


        //3.利用Lambda表达式遍历Map集合

        map.forEach((key, value) -> {
            System.out.println(key + "=" + value);
        });

        System.out.println("----------------------------------------------------");
        map.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String key, String value) {
                System.out.println(key + "=" + value);
            }
        });
    }
}
