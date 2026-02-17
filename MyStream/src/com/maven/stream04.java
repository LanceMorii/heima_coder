package com.maven;

import java.util.Arrays;

public class stream04 {
    public static void main(String[] args) {

        //数组获取stream流

        //1.创建一个数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        //字符串类型的数组
        String[] arr2 = {"a", "b", "c", "d", "e"};

        //2.获取stream流(整形数组)
        Arrays.stream(arr).forEach(s -> System.out.println(s));
        //3.获取stream流(字符串数组)
        Arrays.stream(arr2).forEach(s -> System.out.println(s));
    }
}
