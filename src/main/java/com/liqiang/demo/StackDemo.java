package com.liqiang.demo;

/**
 * @ClassName StackDemo
 * @Description
 * @Author liqiang
 * @Date 2025/8/15 10:45
 */
public class StackDemo {
    public static long count = 0;

    public static void method(long i) {
        System.out.println(count++);
        method(i);
    }

    public static void main(String[] args) {
        method(1);
    }
}
