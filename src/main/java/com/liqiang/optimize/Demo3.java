package com.liqiang.optimize;

/**
 * @ClassName Demo3
 * @Description 栈上分配
 * @Author liqiang
 * @Date 2025/9/12 15:24
 */
public class Demo3 {
    public static void main(String[] args) {
        for (int i = 0; i < 5_000_000; i++) {
            createObject();
        }
    }

    public static void createObject() {
        new Object();
    }
}
