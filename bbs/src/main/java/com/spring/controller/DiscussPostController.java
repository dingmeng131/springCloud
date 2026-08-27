package com.spring.controller;

import com.spring.entity.DiscussPost;
import com.spring.entity.Page;
import com.spring.entity.User;
import com.spring.service.DiscussPostService;
import com.spring.service.UserService;
import com.spring.util.BbsUtil;
import com.spring.util.HostHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Date;

/**
 * @author: tianzihe
 * @date: 2025/12/2 - 8:53
 * @mail: riyue123@hotmail.com
 * @info:
 */
@Controller
@RequestMapping(path = "/discuss")
public class DiscussPostController {
    @Autowired
    private DiscussPostService discussPostService;
    @Autowired
    private HostHolder hostHolder;
    @Autowired
    private UserService userService;
    @RequestMapping(path = "/detail/{discussPostId}",method = RequestMethod.GET)
    public String getDiscussPost(@PathVariable("discussPostId") int discussPostId, Model model, Page page){
        //
        DiscussPost post = discussPostService.findDiscussPostById(discussPostId);
        model.addAttribute("post",post);
        User user = userService.findUserById(post.getUserId());
        model.addAttribute("user",user);
        page.setLimit(5);
        page.setPath("/discuss/detail/"+ discussPostId);
        page.setRows(post.getCommentCount());
        return "/site/discuss-detail";
    }

    //发送帖子
    @RequestMapping(path = "/add",method = RequestMethod.POST)
    @ResponseBody
    public String addDiscussPost(String title,String content){
        //首先找到当前线程登录的用户
        User user = hostHolder.getUser();
        if (user==null){
            return BbsUtil.getJSONString(403,"您还未登录！");
        }
        //若user不为空，则获得帖子与用户id插入到数据库中
        DiscussPost post = new DiscussPost();
        post.setUserId(user.getId());
        post.setTitle(title);
        post.setContent(content);
        post.setCreateTime(new Date());
        discussPostService.addDiscussPost(post);
        return BbsUtil.getJSONString(0,"发送成功！");
    }



}
