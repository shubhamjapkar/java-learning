package com.example.springboot;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
public class controller {
    @Value("${app.name}")
    private String appName;

    @GetMapping("/get")
    public String doGet() {
        return appName;
    }

    @PostMapping("/post")
    public String update() {
        return appName;
    }
}
