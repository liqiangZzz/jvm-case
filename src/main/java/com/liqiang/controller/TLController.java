package com.liqiang.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * @ClassName TLController
 * @Description
 * @Author liqiang
 * @Date 2025/9/16 11:04
 */
@RestController
public class TLController {

    @GetMapping(value = "/tl")
    public String tl(HttpServletRequest request) {
        ThreadLocal<Byte[]> tl = new ThreadLocal<>();
        tl.set(new Byte[1024 * 1024]);
        return "ok";
    }
}
