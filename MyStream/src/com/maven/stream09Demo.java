package com.maven;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;

public class stream09Demo {
    public static void main(String[] args) {
//        map 转换数据流中的数据类型

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "张无忌-15", "周芷荐-14", "赵敏-13", "张强-20", "张三丰-100", "张翠山-40", "张良-35", "王二麻子-37");

        //需求:只获取里面的年龄并进行打印
        //String -> int


        //Function方法中有两个泛型，第一个泛型是输入参数的类型，第二个泛型是返回值的类型
        //apply的形参s:依次表示流里面的每一个数据
        // 返回值:表示转换之后的数据
        //所以在下面forEach当中，s依次表示流里面的每一个数据，这个数据现在就是整数了
        list.stream().map(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {

                String[] arr = s.split("-");
                String ageString = arr[1];
                int age = Integer.parseInt(ageString);
                return age;
            }
        }).forEach(s -> System.out.println(s));


        System.out.println("-----------------");
        //第二种方式,链式编程
        list.stream().map(s -> Integer.parseInt( s.split("-") [1])).forEach(s -> System.out.println(s));
    }
}
