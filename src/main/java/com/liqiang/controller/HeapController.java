package com.liqiang.controller;

import com.liqiang.domain.Worker;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName HeapController
 * @Description 堆控制器
 * @Author liqiang
 * @Date 2025/8/14 16:37
 */
@RestController
public class HeapController {

    /**
     * 测试堆溢出
     * 设置堆的内存大小为10M，最大的堆内存为10M，这两个参数最好一致，即便最大内存设置为1G，很有可能也分配不到1G。
     *
     *  -Xms10M -Xmx10M
     */

    List<Worker> list = new ArrayList<Worker>();

    @GetMapping("/heap")
    public String heap() {

        while (true) {
            list.add(new Worker());

        }
    }
}
