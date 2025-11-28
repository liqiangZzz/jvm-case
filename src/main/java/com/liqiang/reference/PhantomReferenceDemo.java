package com.liqiang.reference;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.Map;

/**
 * @ClassName PhantomReferenceDemo
 * @Description 虚引用
 * @Author liqiang
 * @Date 2025/8/15 17:14
 */
public class PhantomReferenceDemo {

    public static void main(String[] args) throws InterruptedException {

        // 创建一个共享对象作为map的值
        Object value = new Object();

        // 创建引用队列用于接收回收通知
        ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();

        // 创建并启动监控线程
        Thread thread = new Thread(() -> {
            try {
                int cnt = 0;
                PhantomReference<byte[]> k;
                // 阻塞等待直到有虚引用被回收
                while ((k = (PhantomReference) referenceQueue.remove()) != null) {
                    System.out.println("回收通知 #" + (++cnt) + ": " + k);
                }
            } catch (InterruptedException e) {
                //结束循环
                System.out.println("监控线程被中断，退出");
                Thread.currentThread().interrupt();
            }
        });
        thread.setDaemon(true);
        thread.start();


        // 创建Map来存储虚引用
        Map<PhantomReference<byte[]>, Object> map = new HashMap<>();

        for (int i = 0; i < 10000; i++) {
            byte[] bytes = new byte[1024 * 1024];
            PhantomReference<byte[]> weakReference = new PhantomReference<>(bytes, referenceQueue);
            map.put(weakReference, value);
            // 断开强引用，让对象可被回收
            value = null;

            // 稍微延迟，便于观察
            // Thread.sleep(100);
        }
        System.out.println("创建了 " + map.size() + " 个虚引用");

        // 提示手动触发GC
        System.out.println("建议手动触发GC来观察回收通知...");

    }
}
