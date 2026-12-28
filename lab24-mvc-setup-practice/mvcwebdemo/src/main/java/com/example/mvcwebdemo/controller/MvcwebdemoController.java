package com.example.mvcwebdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MvcwebdemoController{

    // serve the index page
    @GetMapping("/")
    public String home(){
        return "index";
    }

    // serve the registration page
    @GetMapping("/registration")
    public String registration(){
        System.out.println("Reg Us endpoint reached!");
        return "registration";
    }

    // serve the contact page
    @GetMapping("/contactus")
    public String contactUs(){
        System.out.println("Contact Us endpoint reached!");
        return "contactus";
    }

}