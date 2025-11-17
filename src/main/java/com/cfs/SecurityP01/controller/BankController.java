package com.cfs.SecurityP01.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankController {



    @GetMapping("/about")
    public String getAbout(){
        return "this is get about";
    }
    @GetMapping("/")
    public String getSlash(){
        return "this is get Slash";
    }
    @GetMapping("/contactus")
    public String getContact(){
        return "this is get contact us";
    }

    @GetMapping("/bal")
    public String getbal(){
        return "this is get balance";
    }
    @GetMapping("/admin")
    public String getAdmin(){
        return "this is get admin";
    }
}
