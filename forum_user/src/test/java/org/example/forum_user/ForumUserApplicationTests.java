package org.example.forum_user;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ForumUserApplicationTests {

    @Test
    void testGetUserName() {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext("org.example.forum_user");
        ForumUser user = applicationContext.getBean(ForumUser.class);
        String userName = user.getForumUserName();

        assertEquals("John Smith", userName);

    }

    @Test
    void contextLoads() {

    }
}
