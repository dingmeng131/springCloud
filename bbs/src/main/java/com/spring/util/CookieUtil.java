package com.spring.util;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

/**
 * @author: tianzihe
 * @date: 2025/11/20 - 14:38
 * @mail: riyue123@hotmail.com
 * @info:
 */
public class CookieUtil {
    //从浏览器缓存获取值
    public static String getValue(HttpServletRequest request,String name){
        if(request==null||name==null){
            throw new IllegalArgumentException("参数为空！");
        }
        Cookie[]cookies=request.getCookies();
        if(cookies!=null){
            for (Cookie cookie:cookies) {
                if (cookie.getName().equals(name)){
                    return cookie.getValue();
                }
            }
        }
        return null;
    }
}
