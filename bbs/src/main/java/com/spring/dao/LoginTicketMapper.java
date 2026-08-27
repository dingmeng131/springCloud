package com.spring.dao;

import com.spring.entity.LoginTicket;
import org.apache.ibatis.annotations.*;

/**
 * @author: tianzihe
 * @date: 2025/11/18 - 8:47
 * @mail: riyue123@hotmail.com
 * @info:
 */
@Mapper
public interface LoginTicketMapper {
    @Insert({"Insert into login_ticket(user_id,ticket,status,expired) ",
    "values(#{userId},#{ticket},#{status},#{expired})"})
    //添加登录凭证
    @Options(useGeneratedKeys = true,keyProperty = "id")
    int insertLoginTicket(LoginTicket loginTicket);



    //查找凭证
    @Select({
            "select id,user_id,ticket,status,expired ",
            "from login_ticket where ticket=#{ticket}"
    })
    LoginTicket selsectByTicket(@Param("ticket") String ticket);


    //更改凭证状态
    @Update({
            "update login_ticket set status=#{status} where ticket=#{ticket}"
    })
    int updataStatus(@Param("ticket") String ticket,@Param("status") int status);
}
