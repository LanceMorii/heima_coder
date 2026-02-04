package com.maven.mymap01;

import java.util.HashMap;
import java.util.Map;

/**
 * V put(K key,V value) 向映射中添加键值对
 * V remove(Object key) 删除映射中指定键的键值对
 * void clear() 删除映射中的所有键值对     
 * boolean containsKey(Object key)判断映射中是否包含指定的键或值
 * boolean containsValue(Object value)
 * boolean isEmpty() 判断集合是否为空
 * int size() 返回映射中键值对的数量
 */
public class map01demo {
    public static void main(String[] args) {

        //1.创建Map集合的对象
        Map<String, String> map = new HashMap();

        //2.添加元素
        /**
         * put方法的细节:
         * 1.在添加数据的时候,如果键不存在,那么直接把键值对对象添加到map集合当中
         * 2.如果键存在,那么会用新的值替换掉键对应的值,会把旧的值返回
         */
        map.put("郭靖", "黄蓉");
        map.put("韦小宝", "沐剑屏");
        map.put("尹志平", "小龙女");

        //String value2 = map.put("韦小宝", "双儿");
        //System.out.println(value2);

        //3.删除元素
        //String result = map.remove("郭靖");
        //System.out.println(result);

        //4.清空集合
        //map.clear();

        //5.判断是否包含
        //boolean keyResult = map.containsKey("郭靖");
        //System.out.println(keyResult);

        //6.判断是否包含
        //boolean valueResult = map.containsValue("小龙女2");
        //System.out.println(valueResult);

        //7.判断集合是否为空
        //boolean emptyResult = map.isEmpty();
        //System.out.println(emptyResult);

        //8.获取集合的大小(长度)
        int size = map.size();
        System.out.println(size);

        //3.打印集合
        System.out.println(map);
    }
}
