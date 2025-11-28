package com.liqiang.optimize;

import com.liqiang.domain.Worker;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName Demo2
 * @Description 判断对象是否逃逸
 * @Author liqiang
 * @Date 2025/9/12 15:10
 */
public class Demo2 {

    /**
     * 方法中定义的对象被外部所引用   对象逃逸了
     */
    public Worker getWorkObject(){
        Worker work = new Worker ();
        work .setId(1);
        work .setUsername("lq");
        work .setPassword("123456");
        // ......
        return work ;
    }


    /**
     * 方法中的对象没有被外部所引用    对象没逃逸
     */
    public void setWorkObject(){
        Worker work = new Worker ();
        work .setId(1);
        work .setUsername("lq");
        work .setPassword("123456");
    }

    // 全局变量
    public static List<Object> globalList = new ArrayList<>();

    /**
     *  这个 obj 现在可以被任何能访问 globalList 的线程看到，它发生了线程逃逸！
     * @param obj
     */
    public void threadEscapeExample(Object obj) {
        globalList.add(obj);
    }

}
