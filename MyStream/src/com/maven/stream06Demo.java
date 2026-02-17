package com.maven;

import java.util.ArrayList;
import java.util.Collections;

public class stream06Demo {
    public static void main(String[] args) {

        //filter过滤 把以张开头的数据留下,其他的过滤掉
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "张无忌", "周芷若", "赵敏", "张三丰", "周星驰");
//        list.stream().filter(new Predicate<String>() {
//            @Override
//            public boolean test(String s) {
//                //如果当前值返回true,表示当前值留下,反之当前数据舍弃
//                return s.startsWith("张");
//            }
//        }).forEach(s -> System.out.println(s));

        //lambda表达式
        list.stream().filter(s -> s.startsWith("张")).forEach(s -> System.out.println(s));

    }
}
