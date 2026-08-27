package com.spring.util;

import com.spring.entity.User;
import org.springframework.stereotype.Component;

/**
 * @author: tianzihe
 * @date: 2025/11/20 - 14:26
 * @mail: riyue123@hotmail.com
 * @info:
 */
@Component
public class HostHolder {
    private ThreadLocal<User> users =new ThreadLocal<>();
    //将登录用户的信息放入线程中
    public void setUsers(User user){
        users.set(user);
    }
    //得到线程
    public  User getUser(){
        return users.get();
    }
    //清除线程
    public void clear(){
        users.remove();
    }
}
