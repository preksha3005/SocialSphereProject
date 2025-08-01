package com.model;

import java.sql.Timestamp;

public class SocialPost {
    private int postId;
    private String title;
    private String content;
    private int userId; //Foreign key
    private Timestamp timeStamp;

    public SocialPost() {
    }

    public SocialPost(int postId, String title, String content, int userId, Timestamp timeStamp) {
        this.postId = postId;
        this.title = title;
        this.content = content;
        this.userId = userId;
        this.timeStamp = timeStamp;
    }

    public int getPostId() {
        return postId;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public Timestamp getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(Timestamp timeStamp) {
        this.timeStamp = timeStamp;
    }

    @Override
    public String toString() {
        return "SocialPost{" +
                "postId=" + postId +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", userId=" + userId +
                ", timeStamp=" + timeStamp +
                '}';
    }
}
