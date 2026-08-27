package com.spring.dao;

import com.spring.entity.DiscussPost;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author: tianzihe
 * @date: 2025/10/21 - 8:27
 * @mail: riyue123@hotmail.com
 * @info:
 */
@Mapper
public interface DiscussPostMapper {
    //
    List<DiscussPost> selectDiscussPosts(@Param("userId") int userId, @Param("offset")int offset,
                                         @Param("limit") int limit);
    //
    int selectDiscussPostRows(@Param("userId") int userId);
    //插入帖子
    int insertDiscussPost(DiscussPost discussPost);
    //
    DiscussPost selectDiscussPostById(int id);


}
