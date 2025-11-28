package com.liqiang.domain;

import lombok.Data;
import org.openjdk.jol.info.ClassLayout;

/**
 * @ClassName Worker
 * @Description
 * @Author liqiang
 * @Date 2025/8/14 16:34
 */
@Data
public class Worker {

    private int id;
    private String username;
    private String password;


    @Override
    public String toString() {
        return super.toString();
    }

    public static void printf(Worker p) {
        // 查看对象的整体结构信息
        // JOL工具类
        System.out.println(ClassLayout.parseInstance(p).toPrintable());
    }
}
