package com.smartlearn.servlet;

import com.smartlearn.dao.CourseDAO;
import com.smartlearn.model.User;
import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class DeleteCourseServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = (User) request.getSession().getAttribute("user");

        if (!user.getRole().equals("admin") && !user.getRole().equals("teacher")) {
            response.getWriter().println("Access Denied!");
            return;
        }

        int id = Integer.parseInt(request.getParameter("id"));

        CourseDAO dao = new CourseDAO();

        if (dao.deleteCourse(id)) {
            response.sendRedirect("dashboard.html");
        } else {
            response.getWriter().println("Delete Failed!");
        }
    }
}
