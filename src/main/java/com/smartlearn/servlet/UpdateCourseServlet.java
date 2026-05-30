package com.smartlearn.servlet;

import com.smartlearn.dao.CourseDAO;
import com.smartlearn.model.Course;
import com.smartlearn.model.User;
import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class UpdateCourseServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = (User) request.getSession().getAttribute("user");

        if (!user.getRole().equals("admin") && !user.getRole().equals("teacher")) {
            response.getWriter().println("Access Denied!");
            return;
        }

        int id = Integer.parseInt(request.getParameter("courseId"));
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String instructor = request.getParameter("instructor");

        Course course = new Course();
        course.setCourseId(id);
        course.setTitle(title);
        course.setDescription(description);
        course.setInstructor(instructor);

        CourseDAO dao = new CourseDAO();

        if (dao.updateCourse(course)) {
            response.sendRedirect("dashboard.html");
        } else {
            response.getWriter().println("Update Failed!");
        }
    }
}
