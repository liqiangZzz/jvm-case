package com.liqiang.test;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName JconsoleTest2
 * @Description 测试垃圾回收案例
 * @Author liqiang
 * @Date 2025/9/16 10:42
 */
public class JconsoleTest2 {

    public  JconsoleTest2(){
        //将bytes设置为局部变量
        byte[] bytes = new byte[1024 * 1024];
    }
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
        List<JconsoleTest2> jts = new ArrayList<>();

        for(int i=0;i<count;i++){
            try {
                //这里睡3S，出效果
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            jts.add(new JconsoleTest2());
        }
    }
}
