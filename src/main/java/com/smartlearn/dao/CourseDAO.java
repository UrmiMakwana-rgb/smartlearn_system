package com.smartlearn.dao;

import com.smartlearn.model.DBConnection;
import com.smartlearn.model.Course;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    // ADD COURSE
    public boolean addCourse(Course course) {
        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO course_details(course_title,course_description,course_instructor,created_by) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, course.getTitle());
            ps.setString(2, course.getDescription());
            ps.setString(3, course.getInstructor());
            ps.setInt(4, course.getCreatedBy());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // GET ALL COURSES
    public List<Course> getAllCourses() {

        List<Course> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM course_details";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Course c = new Course();
                c.setCourseId(rs.getInt("course_id"));
                c.setTitle(rs.getString("course_title"));
                c.setDescription(rs.getString("course_description"));
                c.setInstructor(rs.getString("course_instructor"));
                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // DELETE COURSE
    public boolean deleteCourse(int id) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM course_details WHERE course_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // UPDATE COURSE
    public boolean updateCourse(Course course) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE course_details SET course_title=?, course_description=?, course_instructor=? WHERE course_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, course.getTitle());
            ps.setString(2, course.getDescription());
            ps.setString(3, course.getInstructor());
            ps.setInt(4, course.getCourseId());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}
