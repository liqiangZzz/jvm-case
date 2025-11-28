package com.liqiang.basic;

import com.liqiang.domain.Worker;
import org.openjdk.jol.info.ClassLayout;

/**
 * @ClassName Test
 * @Description
 * @Author liqiang
 * @Date 2025/8/5 16:26
 */
public class Test {

    public static void main(String []args) {
        Worker work = new Worker();
//        System.out.println( work.hashCode());
//        work.setId(1);
        System.out.println(ClassLayout.parseInstance(work).toPrintable());
    }
}
