package com.liqiang.optimize;

/**
 * @ClassName Demo4
 * @Description 栈上分配同步锁消除
 * @Author liqiang
 * @Date 2025/9/12 15:24
 */
public class Demo4 {

    public static void main(String[] args){
        long start = System.currentTimeMillis();
        for(int i = 0; i < 5_000_000; i++){
            createObject();
        }
        System.out.println("cost = " + (System.currentTimeMillis() - start) + "ms");
    }
    public static void createObject(){
        synchronized (new Object()){

        }

    }

}
