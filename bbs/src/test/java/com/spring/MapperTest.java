package com.spring;

import com.spring.dao.DiscussPostMapper;
import com.spring.dao.LoginTicketMapper;
import com.spring.dao.UserMapper;
import com.spring.entity.DiscussPost;
import com.spring.entity.LoginTicket;
import com.spring.entity.User;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Date;
import java.util.List;

/**
 * @author: tianzihe
 * @date: 2025/10/16 - 14:46
 * @mail: riyue123@hotmail.com
 * @info:
 */
@RunWith(SpringRunner.class)
@SpringBootTest
@ContextConfiguration(classes = App.class)
public class MapperTest {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private DiscussPostMapper  discussPostMapper;

    @Autowired
    private LoginTicketMapper  loginTicketMapper;
    @Test
    public void testSelectUserl() {
        User user = userMapper.selectById(13);
        System.out.println(user);
    }

    @Test
    public void testSelectUser2() {
        User user = userMapper.selectByName("13");
        System.out.println(user);
    }

    @Test
    public void testSelectUser3() {
        User user = userMapper.selectByEmail("13@sina.com");
        System.out.println(user);
    }

    @Test
    public void testInsertUser() {
        User user = new User();
        user.setUsername("test1");
        user.setPassword("qwe");
        user.setSalt("iop");
        user.setEmail("123@qq.com");
        user.setHeaderUrl("qweqwe");
        user.setCreateTime(new Date());
        int row = userMapper.insertUser(user);
        System.out.println(row);
        System.out.println(user.getId());
    }

    @Test
    public void testUpdateUser() {
        int row = userMapper.updateStatus(161, 1);
        System.out.println(row);
        row = userMapper.updateHeaderUrl(161, "iopiop");
        System.out.println(row);
        row = userMapper.updatePassword(161, "zxczxc");
        System.out.println(row);
    }
    @Test
    public void testSelectPosts(){
        List<DiscussPost> list = discussPostMapper.selectDiscussPosts(0,0,10);
        for(DiscussPost post:list){
            System.out.println(post);
        }
        int rows = discussPostMapper.selectDiscussPostRows(0);
        System.out.println(rows);
    }
    @Test
    public void testInsertLoginTicket(){
        LoginTicket loginTicket = new LoginTicket();
        loginTicket.setUserId(21);
        loginTicket.setTicket("abc");
        loginTicket.setStatus(0);
        loginTicket.setExpired(new Date(System.currentTimeMillis()+1000*60*60));
        loginTicketMapper.insertLoginTicket(loginTicket);
    }
    @Test
    public void testSelectLoginTicket(){
        LoginTicket loginTicket = loginTicketMapper.selsectByTicket("abc");
        System.out.println(loginTicket);
        loginTicketMapper.updataStatus("abc",1);
        loginTicket = loginTicketMapper.selsectByTicket("abc");
        System.out.println(loginTicket);
    }



}
