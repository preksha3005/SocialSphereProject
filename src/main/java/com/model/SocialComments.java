package com.model;

import java.sql.Timestamp;

public class SocialComments {
    private int commentId;
    private String comment;
    private int userId;
    private int postId;
    private Timestamp timestamp;

    public SocialComments() {
    }

    public SocialComments(int commentId, String comment, int userId, int postId, Timestamp timestamp) {
        this.commentId = commentId;
        this.comment = comment;
        this.userId = userId;
        this.postId = postId;
        this.timestamp = timestamp;
    }

    public int getCommentId() {
        return commentId;
    }

    public void setCommentId(int commentId) {
        this.commentId = commentId;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getPostId() {
        return postId;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "SocialComments{" +
                "commentId=" + commentId +
                ", comment='" + comment + '\'' +
                ", userId=" + userId +
                ", postId=" + postId +
                ", timestamp=" + timestamp +
                '}';
    }
}
