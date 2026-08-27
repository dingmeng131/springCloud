package com.spring.service;

import com.spring.dao.LoginTicketMapper;
import com.spring.dao.UserMapper;
import com.spring.entity.LoginTicket;
import com.spring.entity.User;
import com.spring.util.BbsConstant;
import com.spring.util.BbsUtil;
import com.spring.util.MailClient;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @author: tianzihe
 * @date: 2025/10/23 - 14:18
 * @mail: riyue123@hotmail.com
 * @info:
 */
@Service
public class UserService implements BbsConstant {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private MailClient mailClient;
    @Autowired
    private TemplateEngine templateEngine;
    @Autowired
    private LoginTicketMapper loginTicketMapper;
    @Value("${bbs.path.domain}")
    private String domain;
    @Value("${server.servlet.context-path}")
    private String contextPath;

    public User findUserById(int id){
        return userMapper.selectById(id);
    }

    //注册功能
    public Map<String,Object>register(User user){
        Map<String,Object> map = new HashMap<>();

        if (user == null){
            throw new IllegalArgumentException("参数不可为空!");
        }

        if(StringUtils.isBlank(user.getUsername())){
            map.put("usernameMsg","账号不可为空！");
        }

        if(StringUtils.isBlank(user.getPassword())){
            map.put("passwordMsg","密码不可为空！");
        }

        if(StringUtils.isBlank(user.getEmail())){
            map.put("emailMsg","邮箱不可为空！");
        }
        User u =userMapper.selectByName(user.getUsername());
        if (u!=null){
            map.put("usernameMsg","该账号已存在！");
            return map;
        }
        u =userMapper.selectByEmail(user.getEmail());
        if (u!=null){
            map.put("emailMsg","该邮箱已被注册！");
            return map;
        }

        user.setSalt(BbsUtil.generateUUID().substring(0,5));
        user.setPassword(BbsUtil.md5(user.getPassword()+user.getSalt()));
        user.setType(0);
        user.setStatus(0);
        user.setActivationCode(BbsUtil.generateUUID());
        user.setHeaderUrl("123.jpg");
        user.setCreateTime(new Date());
        userMapper.insertUser(user);

        user = userMapper.selectByName(user.getUsername());
        Context context = new Context();
        context.setVariable("email",user.getEmail());
        String url = domain+contextPath+"/activation/"+user.getId()+"/"+user.getActivationCode();
        context.setVariable("url",url);
        String content =templateEngine.process("/mail/activation",context);
        mailClient.sendMail(user.getEmail(),"激活账号",content);
        return map;
    }
    //激活方法
    public int activation(int userId,String code){
        //用户激活码激活
        User user =userMapper.selectById(userId);
        //判定用户的状态，为1则用户激活
        if (user.getStatus()==1){
            //重复激活
            return ACTIVATION_REPEAT;
        }else if (user.getActivationCode().equals(code)){
            //激活成功
            userMapper.updateStatus(userId,1);
            return ACTIVATION_SUCCESS;
    }else {
            //激活失败
            return ACTIVATION_FAILURE;
        }
    }
    public Map<String,Object>login(String username,String password,int expiredSeconds){
        Map<String,Object>map = new HashMap<>();

        if (StringUtils.isBlank(username)){
            map.put("usernameMsg","账号不能为空！");
            return map;
        }
        if (StringUtils.isBlank(password)){
            map.put("passwordMsg","密码不能为空！");
            return map;
        }
        User user = userMapper.selectByName(username);
        if(user==null){
            map.put("usernameMsg","该账号不存在");
            return map;
        }
        //验证账号是否激活
        if(user.getStatus()==0) {
            map.put("usernameMsg", "该账号未激活！");
            return map;
        }
        password = BbsUtil.md5(password+user.getSalt());
        if(!user.getPassword().equals(password)){
            map.put("passwordMsg","密码不正确！");
            return map;
        }
        LoginTicket loginTicket = new LoginTicket();
        loginTicket.setUserId(user.getId());
        loginTicket.setTicket(BbsUtil.generateUUID());
        loginTicket.setStatus(0);
        loginTicket.setExpired(new Date(System.currentTimeMillis()+expiredSeconds));
        loginTicketMapper.insertLoginTicket(loginTicket);
        map.put("ticket",loginTicket.getTicket());
        return map;
    }
    public void logout(String ticket){
        loginTicketMapper.updataStatus(ticket,1);
    }
    public LoginTicket findLoginTicket(String ticket){
        return loginTicketMapper.selsectByTicket(ticket);
    }
    public int updateHeader(int userId,String headerUrl){
        return userMapper.updateHeaderUrl(userId,headerUrl);
    }
    public User findUserByName(String username){
        return userMapper.selectByName(username);
    }


}
