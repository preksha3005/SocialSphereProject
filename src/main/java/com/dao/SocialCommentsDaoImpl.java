package com.dao;

import com.model.SocialComments;
import com.util.DBUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SocialCommentsDaoImpl implements SocialCommentsDao {

    @Override
    public int addComments(SocialComments socialComments) {
        try {
            String sql = "Insert into SOCIALCOMMENTS (COMMENT, USERID,POSTID) VALUES (?,?,?)";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setString(1, socialComments.getComment());
            preparedStatement.setInt(2, socialComments.getUserId());
            preparedStatement.setInt(3, socialComments.getPostId());
            int res = 0;
            res = preparedStatement.executeUpdate();
            return res;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getCommentCount(int userId) {
        int count = 0;
        try {
            String sql = "SELECT COUNT(*) FROM SOCIALCOMMENTS WHERE USERID=?";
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
