package com.cfs.BootP01.controller;

import com.cfs.BootP01.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class StudentController {
    @Autowired
    StudentService service;


    @GetMapping("/welcome")
    public String welcome(){
        return "Hello welcome to my first spring app ...";
    }

    @PostMapping
    public void test(){
        System.out.println("Hello ji");
    }

    @GetMapping("/studentDetail")
    public String studentDetail(){
        return service.getStudentData();
    }
}
