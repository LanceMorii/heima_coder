package com.maven;

import java.util.Arrays;
import java.util.Comparator;

public class FunctionDemo1 {
    public static void main(String[] args) {

        //需求:创建一个数组,进行倒序排列
        Integer[] arr = {3, 5, 4, 1, 6, 2,};
        //匿名内部类

        Arrays.sort(arr, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        });

        //lambda表达式
        //因为第二个参数的类型Comparator是一个函数式接口
        Arrays.sort(arr, (Integer o1, Integer o2) -> {
            return o2 - o1;
        });

        //lambda表达式简化格式
        Arrays.sort(arr, ( o1, o2) -> o2 - o1);

        //方法引用
        //1.引用处必须是函数式接口
        //2. 被引用的方法必须是已存在的
        //3. 被引用的方法的形参和返回值需要跟抽象方法保持一致
        //4. 被引用的方法功能要满足当前需求

        //表示引用FunctionDemo1类中的subtraction方法
        //把这个方法当做抽象方法的方法体
        Arrays.sort(arr, FunctionDemo1::subtraction);
    }

    //可以是java写好的,也可以是第三方的一些工具类
    public static int subtraction(int num1, int num2) {
        return num2 - num1;
    }

}
