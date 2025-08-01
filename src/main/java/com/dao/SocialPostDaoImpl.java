package com.dao;

import com.dto.PostUserJoin;
import com.model.SocialPost;
import com.util.DBUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SocialPostDaoImpl implements SocialPostDao {
    @Override
    public int addPost(SocialPost post) {
        try {
            String sql = "insert into SocialPost(title,content,userid) values (?,?,?)";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setString(1, post.getTitle());
            preparedStatement.setString(2, post.getContent());
            preparedStatement.setInt(3, post.getUserId());
            int res = 0;
            res = preparedStatement.executeUpdate();
            return res;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<PostUserJoin> viewAll() {
        ArrayList<PostUserJoin> posts = new ArrayList<>();
        try {
            String sql =
                    "SELECT " +
                            "p.POSTID AS postId, " +
                            "p.TITLE AS title, " +
                            "p.CONTENT AS content, " +
                            "p.USERID AS userId, " +
                            "p.TIMESTAMP AS postTime, " +
                            "u.NAME AS postAuthor, " +
                            "c.COMMENT AS comment, " +
                            "c.TIMESTAMP AS commentTime, " +
                            "cu.NAME AS commentAuthor " +
                            "FROM SocialPost p " +
                            "JOIN SocialUsers u ON p.USERID = u.USERID " +
                            "LEFT JOIN SocialComments c ON p.POSTID = c.POSTID " +
                            "LEFT JOIN SocialUsers cu ON c.USERID = cu.USERID";

            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            ResultSet res = preparedStatement.executeQuery();
            while (res.next()) {
                posts.add(new PostUserJoin(res.getInt("postId"),
                        res.getString("title"),
                        res.getString("content"),
                        res.getString("postAuthor"),
                        res.getTimestamp("postTime"),
                        res.getInt("userId"),
                        res.getString("comment"),
                        res.getString("commentAuthor"),
                        res.getTimestamp("commentTime")
                ));
            }
            return posts;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getPostCount(int userId) {
        int count = 0;
        try {
            String sql = "SELECT COUNT(*) FROM SOCIALPOST WHERE USERID= ?";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setInt(1, userId);
            ResultSet res = preparedStatement.executeQuery();
            if (res.next()) {
                count = res.getInt(1);
            }
            return count;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
