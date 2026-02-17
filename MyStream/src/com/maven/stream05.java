package com.maven;

import java.util.stream.Stream;

public class stream05 {
    public static void main(String[] args) {

        //一堆零散的数据

        Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).forEach(s -> System.out.println(s));

        Stream.of("a", "b", "c", "d", "e").forEach(s -> System.out.println(s));

    }
}
