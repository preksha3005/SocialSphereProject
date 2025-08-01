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

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        resp.sendRedirect("login.html");
    }
}
