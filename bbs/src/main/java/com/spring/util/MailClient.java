package com.spring.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

/**
 * @author: tianzihe
 * @date: 2025/11/4 - 8:28
 * @mail: riyue123@hotmail.com
 * @info:
 */
@Component
public class MailClient {
    //导入邮箱相关核心组件
    @Autowired
    private JavaMailSender mailSender;

    //日志组件
    private static final Logger logger=LoggerFactory.getLogger(MailClient.class);

    @Value("${spring.mail.username}")
    private String from;

    //发送邮件

    public void sendMail(String to,String title,String content){

        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(message);
            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject(title);
            helper.setText(content,true);

            mailSender.send(helper.getMimeMessage());
        } catch (MessagingException e) {
           logger.error("发送邮件失败："+e.getMessage());
        }

    }
}
