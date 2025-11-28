package com.liqiang.loader;

/**
 * @ClassName GCDemo
 * @Description
 * @Author liqiang
 * @Date 2025/8/18 14:20
 */
public class GCDemo {

    public static void main(String[] args) {
        GcObject obj1= new GcObject();
        GcObject obj2= new GcObject();

        obj1.instance = obj2;
        obj2.instance = obj1;
        obj1 = null;
        obj2 = null;

        //通知,进行一次 FullGC
        System.gc();

    }
}
class GcObject {
    public Object instance = null;
}

