package com.servlet;

import com.dao.SocialUsersDao;
import com.dao.SocialUsersDaoImpl;
import com.model.SocialUsers;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        String username = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
//        out.println("<h1>Welcome, " + username + "</h1>");
        SocialUsersDao socialUsersDao = new SocialUsersDaoImpl();
        int res = 0;
        res = socialUsersDao.registerUser(new SocialUsers(1, username, email, password));
        out.println(res + " user inserted");

        req.getRequestDispatcher("/login.html").forward(req, resp);
    }

}
