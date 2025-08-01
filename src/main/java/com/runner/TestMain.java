package com.runner;

import com.dao.*;
import com.dto.PostUserJoin;
import com.model.SocialComments;
import com.model.SocialPost;
import com.model.SocialUsers;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class TestMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SocialUsersDao socialUsersDao = new SocialUsersDaoImpl();

        //Register user
//        String name,email,password;
//        System.out.println("Enter name of user: ");
//        name=sc.nextLine();
//        System.out.println("Enter email of user: ");
//        email= sc.nextLine();
//        System.out.println("Enter password");
//        password=sc.nextLine();
//
//        int res=0;
//        res=socialUsersDao.registerUser(new SocialUsers(1,name,email,password));
//        System.out.println(res + " User registered");

        //Login User
//        String name, email, password;
//        System.out.println("Enter name of user: ");
//        name = sc.nextLine();
//        System.out.println("Enter email of user: ");
//        email = sc.nextLine();
//        System.out.println("Enter password");
//        password = sc.nextLine();
//
//        int res = 0;
//        res = socialUsersDao.loginUser(name, email, password);
//        if (res == -1) {
//            System.out.println("Wrong password");
//        } else if (res == 0) {
//            System.out.println("User does not exist");
//        } else {
//            System.out.println(res + " User logged in");
//        }

        //Add a post
//        SocialPostDao socialPostDao = new SocialPostDaoImpl();
//        String title, content;
//        System.out.println("Enter title of post: ");
//        title = sc.nextLine();
//        System.out.println("Enter content of post: ");
//        content = sc.nextLine();
//        int res=socialPostDao.addPost(new SocialPost(1, title, content, 6, new Timestamp(System.currentTimeMillis())));
//        System.out.println(res + " Post added");

        //View All Posts
//        SocialPostDao socialPostDao = new SocialPostDaoImpl();
//        List<PostUserJoin> posts = new ArrayList<>();
//        posts = socialPostDao.viewAll();
//        for (PostUserJoin post : posts) {
//            System.out.println(post);
//        }

          //Add a comment
//        SocialCommentsDao socialCommentsDao = new SocialCommentsDaoImpl();
//        int res=0;
//        res=socialCommentsDao.addComments(new SocialComments(1,"this is a comment",1,2, new Timestamp(System.currentTimeMillis())));
//        System.out.println(res + " Comment added");
    }
}
