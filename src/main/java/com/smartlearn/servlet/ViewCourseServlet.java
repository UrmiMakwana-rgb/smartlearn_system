package com.smartlearn.servlet;

import com.smartlearn.dao.CourseDAO;
import com.smartlearn.model.Course;
import com.smartlearn.model.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class ViewCourseServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        CourseDAO dao = new CourseDAO();
        List<Course> list = dao.getAllCourses();

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Dashboard</title>");
        out.println("<link rel=\"stylesheet\" type=\"text/css\" href=\"style.css\">");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='navbar'>");
        out.println("Welcome, " + user.getFullName() + " | ");
        out.println("<a href='add-course.html'>Add Course</a> | ");
        out.println("<a href='logout'>Logout</a>");
        out.println("</div>");

        out.println("<div class='table-container'>");
        out.println("<h3>Course List</h3>");
        out.println("<table>");
        out.println("<tr><th>ID</th><th>Title</th><th>Description</th><th>Instructor</th>");

        if (user.getRole().equals("admin") || user.getRole().equals("teacher")) {
            out.println("<th>Action</th>");
        }

        out.println("</tr>");

        for (Course c : list) {
            out.println("<tr>");
            out.println("<td>" + c.getCourseId() + "</td>");
            out.println("<td>" + c.getTitle() + "</td>");
            out.println("<td>" + c.getDescription() + "</td>");
            out.println("<td>" + c.getInstructor() + "</td>");

            if (user.getRole().equals("admin") || user.getRole().equals("teacher")) {
                out.println("<td>");
                out.println("<a href='DeleteCourseServlet?id=" + c.getCourseId() + "'>Delete</a>");
                out.println("<a href='UpdateCourseServlet?id=" + c.getCourseId() + "'>Update</a>");

                out.println("</td>");
            }

            out.println("</tr>");
        }

        out.println("</table>");
        out.println("</div>");
        out.println("</body></html>");
    }
}
