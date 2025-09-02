package org.example.forum_user;


import org.springframework.stereotype.Component;

@Component
public class ForumUser {
    private String forumUserName;

    public ForumUser(){
        this.forumUserName= "John Smith";
    }

    public String getForumUserName() {
        return forumUserName;
    }
}
