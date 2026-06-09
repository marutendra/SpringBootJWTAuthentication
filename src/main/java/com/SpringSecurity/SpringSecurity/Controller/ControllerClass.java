package com.SpringSecurity.SpringSecurity.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/new")
public class ControllerClass {
    @GetMapping("/hey")
    public String get(){
        return "heyiiiiii";
    }
}
