package com.dao;

import com.dto.PostUserJoin;
import com.model.SocialPost;
import com.model.SocialUsers;

import java.util.List;

public interface SocialPostDao {
    int addPost(SocialPost post);
    List<PostUserJoin> viewAll();
    int getPostCount(int userId);
}
