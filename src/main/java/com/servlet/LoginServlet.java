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

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        HttpSession session = req.getSession(true);

//        TODO: Login-> Save user in session

        if ( email == null || password == null ||
                 email.isBlank() || password.isBlank()) {
            resp.sendRedirect("http://localhost:8080/SocialSphereProject/index.html");
            return;
        }

        SocialUsersDao socialUsersDao = new SocialUsersDaoImpl();
        int res = socialUsersDao.loginUser(email, password);

        if (res > 0) {
            // Login success — create full user object
            SocialUsers user = new SocialUsers();
            user.setEmail(email);
            user.setPassword(password);
            user.setUserId(res);

            session.setAttribute("loggedInUser", user);
//
//
//
//
//
//
//
//
//
//
//
//
//
//            out.println("User Logged in");

            // Redirect to home or forward
            req.getRequestDispatcher("/home.jsp").forward(req, resp);
        } else {
            out.println("Invalid credentials");
        }
    }
}
