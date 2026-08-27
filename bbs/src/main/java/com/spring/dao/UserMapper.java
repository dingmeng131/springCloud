package com.spring.dao;

import com.spring.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: tianzihe
 * @date: 2025/10/14 - 8:52
 * @mail: riyue123@hotmail.com
 * @info:
 */
@Mapper
public interface UserMapper {

    //查询方法，通过id，username，email查询
    User selectById(int id);
    User selectByName(String username);
    User selectByEmail(String email);

    //加入新用户信息
    int insertUser(User user);

    //修改用户信息
    int updateStatus(@Param("id") int id,@Param("status") int status);
    int updateHeaderUrl(@Param("id") int id,@Param("headerUrl") String headerUrl);
    int updatePassword(@Param("id") int id,@Param("password") String password);


}
