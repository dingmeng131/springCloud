package com.spring;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/order")
public class ExController {

    @RequestMapping("/hello")
    @ResponseBody
    public String example() {
        return "Hello World";
    }

    @RequestMapping(value = "exget", method = RequestMethod.GET)
    @ResponseBody
    public String exGetWeb(@RequestParam(name = "current", defaultValue = "1") int current,
                           @RequestParam(name = "limit", defaultValue = "10") int limit) {
        System.out.println(current);
        System.out.println(limit);
        return "This is an example,succeed.";

    }
    @RequestMapping(value = "/exget/{number}", method = RequestMethod.GET)
    @ResponseBody
    public String exGetName(@PathVariable("number") int number) {
        System.out.println(number);
        return " example,34.";
    }
    @RequestMapping(value = "/customer",method = RequestMethod.POST)
    @ResponseBody
    public String saveCustomer(String  name, String age){
        System.out.println(name);
        System.out.println(age);
        return "succeed";
    }
    //响应html数据,通过模板引擎结合数据与界面
    @RequestMapping(value = "/company",method = RequestMethod.GET)
    @ResponseBody
    public ModelAndView getCompany(){
        ModelAndView mav = new ModelAndView();
        mav.addObject("name","binhai");
        mav.addObject("software","kaishi");
        mav.setViewName("/demo/view");
        return mav;
    }
    //响应html数据，二
    @RequestMapping(value = "/school",method = RequestMethod.GET)
    public String getSchool(Model model){
        model.addAttribute("name","binhai");
        model.addAttribute("software","kaishi");
        return "demo/view";
    }
}