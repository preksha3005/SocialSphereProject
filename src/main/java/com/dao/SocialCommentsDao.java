package com.dao;

import com.model.SocialComments;

public interface SocialCommentsDao {
    int addComments(SocialComments socialComments);
    int getCommentCount(int userId);
}
