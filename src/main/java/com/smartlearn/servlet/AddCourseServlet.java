package com.smartlearn.servlet;

import com.smartlearn.dao.CourseDAO;
import com.smartlearn.model.Course;
import com.smartlearn.model.User;
import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class AddCourseServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        
        System.out.println("hello");
        User user = (User) request.getSession().getAttribute("user");

        if (!user.getRole().equals("admin") && !user.getRole().equals("teacher")) {
            response.getWriter().println("Access Denied!");
            return;
        }

        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String instructor = request.getParameter("instructor");
        String CreatedBy = request.getParameter("CreatedBy");

        Course course = new Course(title, description, instructor, user.getUserId());

        CourseDAO dao = new CourseDAO();

        if (dao.addCourse(course)) {
            response.sendRedirect("dashboard.html");
        } else {
            response.getWriter().println("Failed to Add Course!");
        }
        
    }
}