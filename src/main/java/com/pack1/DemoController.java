package com.pack1;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class DemoController {

    @RequestMapping("/add")
    public ModelAndView m1(HttpServletRequest req, HttpServletResponse res) {
        int a = Integer.parseInt(req.getParameter("num1"));
        int b = Integer.parseInt(req.getParameter("num2"));

        int c = a + b;

        ModelAndView mv = new ModelAndView();
        mv.setViewName("display");
        mv.addObject("result", c);

        return mv;
    }
}