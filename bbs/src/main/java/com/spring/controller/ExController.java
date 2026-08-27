package com.spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

/**
 * @author: tianzihe
 * @date: 2025-09-18 - 15:26
 * @mail: maxtian123@hotmail.com
 * @info:
 */
@Controller
@RequestMapping("/ex")
public class ExController {

    @RequestMapping("/hello")
    @ResponseBody
    public String example(){
        return "Hello World.";
    }

    @RequestMapping(value = "/exget",method = RequestMethod.GET)
    @ResponseBody
    public String exGetWeb(@RequestParam(name = "current",defaultValue = "1") int current,
                            @RequestParam(name = "limit",defaultValue = "10")  int limit){
        System.out.println(current);
        System.out.println(limit);

        return "This is an example,succeed.";
    }

    @RequestMapping(value = "/exget/{number}",method = RequestMethod.GET)
    @ResponseBody
    public String exGetName(@PathVariable("number") int number){
        System.out.println(number);
        return "example,succeed.";
    }

    @RequestMapping(value = "/customer",method = RequestMethod.POST)
    @ResponseBody
    public String saveCustomer(String name,String age){
        System.out.println(name);
        System.out.println(age);
        return "succeed.";
    }

    //响应html数据，通过模板引擎结合数据与界面
    @RequestMapping(value = "/company",method = RequestMethod.GET)
    public ModelAndView getCompany(){
        ModelAndView mav = new ModelAndView();
        mav.addObject("name","腾讯");
        mav.addObject("software","微信");
        mav.setViewName("/demo/view");
        return mav;
    }

    //响应
    @RequestMapping(value = "/school",method = RequestMethod.GET)
    public String getschool(Model model){
        model.addAttribute("name","青岛滨海学院");
        model.addAttribute("software","论坛系统");
        return "demo/view";

    }

    //响应json
    @RequestMapping(value = "/student",method = RequestMethod.GET)
    @ResponseBody
    public Map<String,Object>getStudent(){
        Map<String,Object> student = new HashMap<>();
        student.put("name","张三");
        student.put("age","18");
        student.put("point","80.00");
        return student;
    }
}
