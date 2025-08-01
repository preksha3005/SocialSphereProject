package com.servlet;

import com.dao.SocialPostDao;
import com.dao.SocialPostDaoImpl;
import com.dao.SocialUsersDao;
import com.dao.SocialUsersDaoImpl;
import com.model.SocialPost;
import com.model.SocialUsers;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;

@WebServlet("/CreatePostServlet")
public class CreatePostServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        String title = req.getParameter("title");
        String content = req.getParameter("content");
        SocialPostDao socialPostDao = new SocialPostDaoImpl();
        HttpSession session = req.getSession(false);
        out.println("Session: " + session);

        int res = 0;
        if (session == null) {
            resp.sendRedirect("http://localhost:8080/SocialSphereProject/index.html");
            return;
        }

        SocialUsers user = (SocialUsers) session.getAttribute("loggedInUser");
        out.println("User: " + user);
        if (user == null) {
            resp.sendRedirect("http://localhost:8080/SocialSphereProject/index.html");
            return;
        }

        int userId = user.getUserId();
        res = socialPostDao.addPost(new SocialPost(1, title, content, userId, new Timestamp(System.currentTimeMillis())));
//        out.println(res + " user inserted");
        if(res>0)
        {
            req.getRequestDispatcher("/createPostResult.html").forward(req, resp);
        }
        else{
            req.getRequestDispatcher("/home.jsp").forward(req, resp);
        }
    }
}
