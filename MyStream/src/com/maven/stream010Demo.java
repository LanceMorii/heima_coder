package com.maven;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.Consumer;
import java.util.function.IntFunction;

public class stream010Demo {
    public static void main(String[] args) {

        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1, "张无忌", "张无忌", "张无忌", "张三丰", "周星驰");

        // void forEach(Consumer action)遍历
        //Consumer的泛型:表示流中数据的类型
        //accept的形参s:依次表示流里面的每一个数据
        //accept的方法体:对每一个数据的处理操作
        list1.stream().forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });

        list1.stream().forEach(s -> System.out.println(s));
        System.out.println("-------------------------------------------");

        //long count()统计
        long count = list1.stream().count();
        System.out.println(count);

        //toArray方法  收集流里的数据,放到数组中
        Object[] arr1 = list1.stream().toArray();
        System.out.println(Arrays.toString(arr1));
        System.out.println("-------------------------------------------");

        //IntFunction的泛型:表示具体类型的数组
        //apply的形参value:表示数组的个数
        //返回值:表示具体类型的数组

        //toArray方法的参数的作用:负责创建一个指定类型的数组
        //toArray方法的底层:会一次得到流里的每一个数据,并放到数组当中
        //toArray方法的返回值:收集流里面所有数据,创建一个指定类型的数组,并返回这个数组
        String[] arr = list1.stream().toArray(new IntFunction<String[]>() {
            @Override
            public String[] apply(int value) {
                return new String[value];
            }
        });
        System.out.println(Arrays.toString(arr));
        System.out.println("-------------------------------------------");

        String[] arr2 = list1.stream().toArray(value -> new String[value]);
        System.out.println(Arrays.toString(arr2));

    }
}
