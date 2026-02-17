package com.maven;

import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Stream;

public class stream08Demo {
    public static void main(String[] args) {

        // distinct方法 元素去重 依赖(hashCode和equals方法)
        // concat方法  合并a和b两个流为一个流

        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1, "张无忌","张无忌","张无忌", "张三丰", "周星驰");

        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2,  "周芷若", "赵敏");

        list1.stream().distinct().forEach(s -> System.out.println(s));
        System.out.println("---------------------------------------------");

        Stream.concat(list1.stream(),list2.stream()).forEach(s -> System.out.println(s));

    }
}
