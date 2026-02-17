package com.maven;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Demo01 {
    public static void main(String[] args) {

        /**
         * 定义一个集合，并添加一些整数1，2,3,4，5,6,7，8,9,10
         * 过滤奇数，只留下偶数
         * 并将结果保存起来
         */

        //定义一个集合
        ArrayList<Integer> list = new ArrayList<>();
        //添加一些证整数
        Collections.addAll(list, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        //过滤奇数，只留下偶数
        //进行判断,如果是偶数,就返回true,返回true才会保留
        List<Integer> newlist = list.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        //打印集合
        System.out.println(newlist);


    }
}
