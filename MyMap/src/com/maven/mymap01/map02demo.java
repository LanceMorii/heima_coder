package com.maven.mymap01;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class map02demo {
    public static void main(String[] args) {
        //Map集合的第一种遍历方式

        //练习一:利用键找值的方式遍历map集合，要求:装着键的单列集合使用增强for的形式进行遍历
        //练习二:利用键找值的方式遍历map集合要求:装着键的单列集合使用迭代器的形式进行遍历
        //练习三:利用键找值的方式遍历map集合，要求:装着键的单列集合使用Lambd表达式的形式进行遍历

        //创建Map集合的对象
        Map<String, String> map = new HashMap<>();
        //添加元素
        map.put("尹志平","小龙女");
        map.put("郭靖","穆念慈");
        map.put("欧阳克","黄蓉");

        System.out.println("练习一: 增强for循环遍历");
        //练习一: 利用键找值的方式遍历map集合，要求:装着键的单列集合使用增强for的形式进行遍历
        Set<String> keys = map.keySet();
        for (String key : keys) {
            String value = map.get(key);
            System.out.println(key + "=" + value);
        }

        System.out.println("\n练习二: 迭代器遍历");
        //练习二: 利用键找值的方式遍历map集合要求:装着键的单列集合使用迭代器的形式进行遍历
        Set<String> keys2 = map.keySet();
        for (String key : keys2) {
            String value = map.get(key);
            System.out.println(key + "=" + value);
        }

        System.out.println("\n练习三: Lambda表达式遍历");
        //练习三: 利用键找值的方式遍历map集合，要求:装着键的单列集合使用Lambda表达式的形式进行遍历
        Set<String> keys3 = map.keySet();
        keys3.forEach(key -> {
            String value = map.get(key);
            System.out.println(key + "=" + value);
        });
    }

}
