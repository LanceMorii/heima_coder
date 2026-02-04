package com.example.aliyun.com.maven;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class RequestController {

    @RequestMapping("/request")
    public String request(HttpServletRequest request) {

        //1.获取请求方式
        String method = request.getMethod();
        System.out.println("请求方式是:" + method);
        //2.获取请求的url
        String url = request.getRequestURL().toString();
        System.out.println("请求的url是:" + url);
        String uri = request.getRequestURI();
        System.out.println("请求的uri是:" + uri);
        //3.获取请求的协议
        String protocol = request.getProtocol();
        System.out.println("请求的协议是:" + protocol);
        //4.获取请求的参数 - name,age
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        System.out.println("请求的参数name是:" + name + "请求的age是:" +  age);
        //5.获取请求头 - Accept
        String accept = request.getHeader("Accept");
        System.out.println("请求头Accept是:" + accept);
        return "请求成功";

    }

}
