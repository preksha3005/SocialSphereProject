package com.dao;

import com.model.SocialPost;
import com.model.SocialUsers;

import java.util.List;

public interface SocialUsersDao {
    int registerUser(SocialUsers user);
    int loginUser( String email,String password);
}
