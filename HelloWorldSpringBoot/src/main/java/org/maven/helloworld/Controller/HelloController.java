package org.maven.helloworld.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HelloController {

    // http://localhost:8080/hello
    @RequestMapping("/hello")
    public String hello() {
        // 调用业务，接收前端参数
        return "Hello World";
    }

    // http://localhost:8080/index
    @RequestMapping("/index")
    public String index() {
        return "index";
    }

    // http://localhost:8080/test  -> 返回 JSON
    @RequestMapping("/test")
    public Map<String, Object> test() {
        Map<String, Object> data = new HashMap<>();
        data.put("message", "ok");
        data.put("timestamp", System.currentTimeMillis());
        data.put("version", "1.0");
        return data; // 会自动序列化为 JSON
    }
}
