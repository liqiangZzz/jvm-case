package com.liqiang.test;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName JconsoleTest1
 * @Description  测试垃圾回收案例
 * @Author liqiang
 * @Date 2025/9/16 10:42
 */
public class JconsoleTest1 {

    //将bytes设置为全局变量
    public byte[] bytes = new byte[1024*1024];
    //测试内存的变化情况
    public static void main(String[] args) {
        try {
            //为了能看到效果
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("开始..");
        fillHeap(1000);
    }


    public static void fillHeap(int count){
        List<JconsoleTest1> jts = new ArrayList<>();

        for(int i=0;i<count;i++){
            try {
                //这里睡3S，出效果
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            jts.add(new JconsoleTest1());
        }
    }
}
