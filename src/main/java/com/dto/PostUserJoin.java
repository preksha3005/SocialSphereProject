package com.dto;

import java.sql.Time;
import java.sql.Timestamp;

public class PostUserJoin {
    private int postId;
    private String title;
    private String content;
    private int userId;
    private Timestamp postTime;
    private String postAuthor;

    private String comment;
    private Timestamp commentTime;
    private String commentAuthor;

    public PostUserJoin() {
    }

    public PostUserJoin(int postId, String title, String content, String postAuthor, Timestamp postTime, int userId, String comment, String commentAuthor, Timestamp commentTime) {
        this.postId = postId;
        this.title = title;
        this.content = content;
        this.postAuthor = postAuthor;
        this.postTime = postTime;
        this.userId = userId;
        this.comment = comment;
        this.commentAuthor = commentAuthor;
        this.commentTime = commentTime;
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

    public String getPostAuthor() {
        return postAuthor;
    }

    public void setPostAuthor(String postAuthor) {
        this.postAuthor = postAuthor;
    }

    public Timestamp getPostTime() {
        return postTime;
    }

    public void setPostTime(Timestamp postTime) {
        this.postTime = postTime;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getCommentAuthor() {
        return commentAuthor;
    }

    public void setCommentAuthor(String commentAuthor) {
        this.commentAuthor = commentAuthor;
    }

    public Timestamp getCommentTime() {
        return commentTime;
    }

    public void setCommentTime(Timestamp commentTime) {
        this.commentTime = commentTime;
    }

    @Override
    public String toString() {
        return "PostUserJoin{" +
                "postId=" + postId +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", postAuthor='" + postAuthor + '\'' +
                ", postTime=" + postTime +
                ", userId=" + userId +
                ", comment='" + comment + '\'' +
                ", commentAuthor='" + commentAuthor + '\'' +
                ", commentTime=" + commentTime +
                '}';
    }
}
