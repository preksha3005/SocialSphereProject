package com.dao;

import com.model.SocialPost;
import com.model.SocialUsers;
import com.util.DBUtil;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SocialUsersDaoImpl implements SocialUsersDao {
    @Override
    public int registerUser(SocialUsers user) {
        try {
            String sql = "insert into socialusers(name,email,password) values(?,?,?)";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setString(1, user.getName());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setString(3, user.getPassword());
            int res = 0;
            res = preparedStatement.executeUpdate();
            return res;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int loginUser(String email, String password) {
        try {
            String sql = "Select * from SOCIALUSERS where email= ?";
            PreparedStatement preparedStatement = DBUtil.getConnection().prepareStatement(sql);
            preparedStatement.setString(1, email);
//            preparedStatement.setString(2,password);
            ResultSet res;
            int resId = 0;
            res = preparedStatement.executeQuery();
            if (res.next()) {
                resId = res.getInt("USERID");
                String actualPassword = res.getString("PASSWORD");
                if (actualPassword.equals(password)) {
                    return resId;
                } else {
                    return -1;
                }
            }
            else {
                return 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
