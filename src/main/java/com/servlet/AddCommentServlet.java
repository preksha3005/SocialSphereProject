package com.servlet;

import com.dao.SocialPostDao;
import com.dao.SocialPostDaoImpl;
import com.dao.SocialUsersDao;
import com.dao.SocialUsersDaoImpl;
import com.model.SocialPost;
import com.model.SocialUsers;
import com.model.SocialComments;
import com.dao.SocialCommentsDao;
import com.dao.SocialCommentsDaoImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;

@WebServlet("/AddCommentServlet")
public class AddCommentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        SocialCommentsDao socialCommentsDao = new SocialCommentsDaoImpl();
        int userId=Integer.parseInt(req.getParameter("userId"));
        int postId=Integer.parseInt(req.getParameter("postId"));
        String comment=req.getParameter("comment");

        socialCommentsDao.addComments(new SocialComments(1,comment,userId,postId,new Timestamp(System.currentTimeMillis())));

        req.getRequestDispatcher("/ViewAllServlet").forward(req, resp);

    }
}
