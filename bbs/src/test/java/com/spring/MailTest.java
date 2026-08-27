package com.spring;

import com.spring.util.MailClient;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

/**
 * @author: tianzihe
 * @date: 2025/11/4 - 9:24
 * @mail: riyue123@hotmail.com
 * @info:
 */
@RunWith(SpringRunner.class)
@SpringBootTest
@ContextConfiguration(classes = App.class)
public class MailTest {
    @Autowired
    private MailClient mailClient;

    @Autowired
    private TemplateEngine templateEngine;

    @Test
    public void testConstentMail(){
        mailClient.sendMail("ddmm1031@sina.com","Test","It is a test");
    }
    @Test
    public void testHtmlMail(){
        Context context = new Context();
        context.setVariable("username","张三");
        String content = templateEngine.process("/demo/maildemo",context);
        System.out.println(content);
        mailClient.sendMail("ddmm1031@sina.com","hello",content);
    }
}
