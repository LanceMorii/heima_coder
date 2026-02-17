    package com.maven;

    import java.util.*;
    import java.util.function.Function;
    import java.util.stream.Collectors;

    public class stream011Demo {
        public static void main(String[] args) {

            /**
             * collect(Collect collect) 收集流中的数据,放到集合中 (List Set Map)
             *
             * 注意点:
             * 如果我们要收集到Map集合当中,键不能重复,否则代码报错
             */

            ArrayList<String> list = new ArrayList<>();
            //如果我们要收集到Map集合当中,键不能重复,否则代码报错
            Collections.addAll(list,"张无忌-男-15","周芷若-女-16","赵敏-女-17","张三丰-男-18","周星驰-男-19","张良-男-20");

            //收集List集合当中 注意一下:收集到List时不会去重
            //需求:把所有的男性收集起来

            //1.先过滤
            List<String> newList1 = list.stream()
                    .filter(s -> "男".equals(s.split("-")[1]))
                    .collect(Collectors.toList());

            //System.out.println(newList1);

            //收集Set集合当中 注意一下:收集到Set时会去重
            //需求:
            //把所有的男性收集起来

            Set<String> newList2 = list.stream().filter(s -> "男".equals(s.split("-")[1]))
                    .collect(Collectors.toSet());
            //System.out.println(newList2);

            //收集Map集合当中
            //谁作为键,谁作为值
            //把所有男性收集起来 键:姓名 值:年龄

            Map<String, Integer> map = list.stream()
                    .filter(s -> "男".equals(s.split("-")[1]))
                    /**
                     *  toMap:参数一:表示键的生成规则
                     *        参数二:表示值的生成规则
                     *
                     *  参数一:
                     *  Function<String,String> :表示键的生成规则
                     *      泛型一:流当中的数据类型
                     *      泛型二:表示键的类型
                     *      apply方法的参数s:流当中的每一个数据
                     *      apply方法的返回值:表示键
                     *
                     *  参数二:
                     *  Function<String,Integer> :表示值的生成规则
                     *      泛型一:流当中的数据类型
                     *      泛型二:表示值的类型
                     *      apply方法的参数s:流当中的每一个数据
                     *      apply方法的返回值:表示值
                     */
                    .collect(Collectors.toMap(new Function<String, String>() {
                        @Override
                        public String apply(String s) {
                            return s.split("-")[0];
                        }
                    }, new Function<String, Integer>() {
                        @Override
                        public Integer apply(String s) {
                            return Integer.parseInt(s.split("-")[2]);
                        }
                    }));

            Map<String, Integer> map2 = list.stream()
                    .filter(s -> "男".equals(s.split("-")[1]))
                    .collect(Collectors.toMap(s -> s.split("-")[0], s -> Integer.parseInt(s.split("-")[2])));

            System.out.println(map2);

        }
    }
