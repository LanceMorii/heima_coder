package com.maven;

import java.util.ArrayList;
import java.util.Collections;

public class stream07Demo {
    public static void main(String[] args) {

        //filter过滤 把以张开头的数据留下,其他的过滤掉
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "张无忌", "周芷若", "赵敏", "张三丰", "周星驰");

        //limit方法 获取前三个元素
        list.stream()
                .limit(2)
                .forEach(s -> System.out.println(s));

        System.out.println("--------------------------------");

        list.stream()
                .skip(2)
                .forEach(s -> System.out.println(s));

    }
}
