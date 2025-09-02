package com.harshal.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController
{
    @RequestMapping("/")
    public String greet(){
        System.out.println("I am here");
        return  "Welcome on the page";
    }

    @RequestMapping("/about")
    public String about(){
        return "What you want";
    }
}
