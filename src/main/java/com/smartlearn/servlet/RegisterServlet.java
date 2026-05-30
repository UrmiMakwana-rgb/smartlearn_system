package com.smartlearn.servlet;

import com.smartlearn.dao.UserDAO;
import com.smartlearn.model.User;
import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullname = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        User user = new User(fullname, email, password, role);
        UserDAO dao = new UserDAO();

        if (dao.registerUser(user)) {
            response.sendRedirect("login.html");
        } else {
            response.getWriter().println("Registration Failed!");
        }
    }
}
