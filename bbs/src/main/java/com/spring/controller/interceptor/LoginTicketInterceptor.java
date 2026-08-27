package com.spring.controller.interceptor;

import com.spring.entity.LoginTicket;
import com.spring.entity.User;
import com.spring.service.UserService;
import com.spring.util.CookieUtil;
import com.spring.util.HostHolder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;

/**
 * @author: tianzihe
 * @date: 2025/11/27 - 14:21
 * @mail: riyue123@hotmail.com
 * @info:
 */
@Component
public class LoginTicketInterceptor implements HandlerInterceptor {
    @Autowired
    private UserService userService;
    @Autowired
    private HostHolder hostHolder;
    //日志
    private static final Logger logger = LoggerFactory.getLogger(LoginTicketInterceptor.class);
    //在Controller之前执行
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //从cookie浏览器缓存中获取凭证，看看有没有凭证
        String ticket = CookieUtil.getValue(request,"ticket");
        //判断cookie凭证是否为空，能否通过浏览器的凭证
        if (ticket!=null){
            //查询数据库中的ticket
            LoginTicket loginTicket = userService.findLoginTicket(ticket);
            //检查凭证是否找到，找到凭证是否生效
            if (loginTicket !=null&&loginTicket.getStatus()==0&&loginTicket.getExpired().after(new Date())){
                //根据凭证查询登录用户的数据
                User user = userService.findUserById(loginTicket.getUserId());
                //
                hostHolder.setUsers(user);
            }
        }
        return true;
    }
    //在Controller之后执行
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        //获取当前登录状态下登录
        User user = hostHolder.getUser();
        //将登录状态的user信息用modelandview和界面进行整合
        //赋给一个前端模板引擎属性值loginUser方便后续调用
        if (user!=null&&modelAndView!=null){
            modelAndView.addObject("loginUser",user);
        }
    }
    //在程序最后，界面整合完之后执行
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        //清除保持登录状态的线程及对应的数据
        hostHolder.clear();
    }

}
