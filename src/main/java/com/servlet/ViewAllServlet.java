package com.servlet;

import com.dao.SocialPostDao;
import com.dao.SocialPostDaoImpl;
import com.dao.SocialUsersDao;
import com.dao.SocialUsersDaoImpl;
import com.dto.PostUserJoin;
import com.model.SocialUsers;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/ViewAllServlet")
public class ViewAllServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        SocialPostDao socialPostDao= new SocialPostDaoImpl();
        List<PostUserJoin> posts = socialPostDao.viewAll();
        req.setAttribute("posts", posts);
        req.getRequestDispatcher("viewAll.jsp").forward(req, resp);
    }
}
