package com.liqiang.controller;

import com.liqiang.utils.MetaspaceUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName NonHeapController
 * @Description 非堆内存溢出测试
 * @Author liqiang
 * @Date 2025/8/15 09:53
 */
@RestController
public class NonHeapController {

    /**
     * 测试 Metaspace 溢出
     * 设置Metaspace的大小，-XX:MetaspaceSize=50M -XX:MaxMetaspaceSize=50M
     */



    List<Class<?>> list = new ArrayList<Class<?>>();



    @GetMapping("/nonHeap")
    public String nonHeap() {
        while (true) {
            list.addAll(MetaspaceUtil.createClasses());
        }
    }
}
