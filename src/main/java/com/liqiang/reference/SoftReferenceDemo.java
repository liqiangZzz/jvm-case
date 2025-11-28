package com.liqiang.reference;

import java.lang.ref.SoftReference;

/**
 * @ClassName SoftReferenceDemo
 * @Description 软引用
 * @Author liqiang
 * @Date 2025/8/15 17:05
 */
public class SoftReferenceDemo {

    public static void main(String[] args) throws InterruptedException {
        //100M的缓存数据
        byte[] cacheData = new byte[1024 * 1024 * 100];
        //将缓存数据用软引用持有
        SoftReference<byte[]> cacheDataRef = new SoftReference<>(cacheData);
        System.out.println("第一次GC前 " + cacheData);
        System.out.println("第一次GC前 " + cacheDataRef.get());

        //进行一次GC后查看对象的回收情况
        System.gc();
        //因为不确定什么时候执行垃圾回收，所以这里使用sleep
        Thread.sleep(1000);
        System.out.println("第一次GC后 " + cacheData);
        System.out.println("第一次GC后 " + cacheDataRef.get());

        //将缓存数据的强引用去掉
        cacheData = null;
        System.out.println("将缓存数据的强引用去掉");
        //默认通知一次Full  GC
        System.gc();

        //等待GC
        Thread.sleep(500);
        System.out.println("第二次GC后" + cacheData);
        System.out.println("第二次GC后" + cacheDataRef.get());
    }
}
