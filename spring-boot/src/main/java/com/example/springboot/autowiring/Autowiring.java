package com.example.springboot.autowiring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Component
class Teacher {
    public void teach() {
        System.out.println("Teacher is teaching Java");
    }
}

@Component
class Student {
    @Autowired
    private Teacher teacher;

    public void study() {
        System.out.println("Student is studying");
        teacher.teach();
    }
}

@RestController
public class Autowiring extends Student {

    @GetMapping("/autowired")
    public void autowired() {
        this.study();
    }
}


// In this no need to extend class only use autowired which inject class from outside.