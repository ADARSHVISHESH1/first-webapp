package com.pack1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Demo1 {

    @RequestMapping("/hello")
    public String showPage() {
        return "index";
    }
}