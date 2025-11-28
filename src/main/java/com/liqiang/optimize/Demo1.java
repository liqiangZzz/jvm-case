package com.liqiang.optimize;

/**
 * @ClassName Demo1
 * @Description 方法内联
 * @Author liqiang
 * @Date 2025/9/12 15:09
 */
public class Demo1 {


    //方法内联优化前
    private int add(int x1, int x2, int x3, int x4) {

        return add2(x1, x2) + add2(x3, x4);
    }

    private int add2(int x1, int x2) {
        return x1 + x2;
    }

//    //方法内联优化后
//    private int add(int x1, int x2, int x3, int x4) {
//        return   x1 + x2 + x3 + x4;
//    }
}
