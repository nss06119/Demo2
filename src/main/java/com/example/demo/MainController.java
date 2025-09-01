package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MainController {
    @GetMapping("/Demo2")
    @ResponseBody
    public String index(){
        System.out.println("index");
        return "안녕하세요 Demo2에 오신 것을 환영합니다.";
    }
}
