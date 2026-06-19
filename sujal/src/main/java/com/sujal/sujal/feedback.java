package com.sujal.sujal;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class feedback{
    @RequestMapping("/")
    public String index() {
        return "register.html";
    }
}