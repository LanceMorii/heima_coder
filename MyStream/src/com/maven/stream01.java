package com.maven;

import java.util.ArrayList;

public class stream01 {
    public static void main(String[] args) {
        ArrayList<Object> list1 = new ArrayList<>();
        list1.add("张无忌");
        list1.add("周芷若");
        list1.add("赵敏");
        list1.add("小昭");
        list1.add("张三丰");
        list1.add("张强");

        list1.stream().filter(name -> name.toString().startsWith("张")).filter(name -> name.toString().length() == 3).forEach(name -> System.out.println(name));

//        //1.把所有以张开头的存储到新集合当中
//        ArrayList<Object> list2 = new ArrayList<>();
//        for (Object name : list1) {
//            if (name.toString().startsWith("张")) {
//                list2.add(name);
//            }
//        }
//        //2.把张开头的,长度为3的存储到新的集合
//        ArrayList<Object> list3 = new ArrayList<>();
//        for (Object name : list2) {
//            if (name.toString().length() == 3) {
//                list3.add(name);
//            }
//        }
//
//        //3.遍历list3集合
//        for (Object name : list3) {
//            System.out.println(name);
//        }

    }
}
