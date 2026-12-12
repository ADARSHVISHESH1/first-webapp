package com.pack2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class TestController {

    @RequestMapping("/my")
    public ModelAndView m1(@RequestParam("num1") int a, @RequestParam("num2") int b) {
        int c = a + b;

        ModelAndView mv = new ModelAndView();
        mv.setViewName("printdata");
        mv.addObject("C", c);

        return mv;
    }

    @RequestMapping("/student")
    @ResponseBody
    public Student getStudent() {
        Student s = new Student();
        s.setId(101);
        s.setName("Adarsh");
        s.setMarks(92.5);
        return s;
    }
}