package com.example.cdc;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String home() {
        return "Elastic APM Demo";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/slow")
    public String slow() throws InterruptedException {
        Thread.sleep(4000);
        return "Slow API";
    }

    @GetMapping("/error")
    public String error() {
        throw new RuntimeException("Elastic APM Test Error");
    }
}