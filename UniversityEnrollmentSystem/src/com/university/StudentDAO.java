
package com.university;

import java.sql.*;

public class StudentDAO {

    // 1. ADD STUDENT
    public void addStudent(Student student) throws SQLException {

        String query = "INSERT INTO students VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());

            ps.executeUpdate();

            System.out.println("Student added successfully");
        }
    }


    // 2. ENROLL STUDENT
    public void enrollStudent(int studentId, String courseName)
            throws SQLException, CourseFullException {

        try (Connection con = DBConnection.getConnection()) {

            // Check whether student exists
            String studentQuery =
                    "SELECT * FROM students WHERE student_id = ?";

            try (PreparedStatement ps =
                         con.prepareStatement(studentQuery)) {

                ps.setInt(1, studentId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("Student not found");
                        return;
                    }
                }
            }

            // Get course capacity
            String courseQuery =
                    "SELECT capacity FROM courses WHERE course_name = ?";

            int capacity;

            try (PreparedStatement ps =
                         con.prepareStatement(courseQuery)) {

                ps.setString(1, courseName);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        System.out.println("Course not found");
                        return;
                    }

                    capacity = rs.getInt("capacity");
                }
            }

            // Count enrolled students
            String countQuery =
                    "SELECT COUNT(*) FROM enrollments WHERE course_name = ?";

            int enrolled;

            try (PreparedStatement ps =
                         con.prepareStatement(countQuery)) {

                ps.setString(1, courseName);

                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();
                    enrolled = rs.getInt(1);
                }
            }

            // Check capacity
            if (enrolled >= capacity) {
                throw new CourseFullException("Course is full");
            }

            // Insert enrollment
            String insertQuery =
                    "INSERT INTO enrollments VALUES (?, ?)";

            try (PreparedStatement ps =
                         con.prepareStatement(insertQuery)) {

                ps.setInt(1, studentId);
                ps.setString(2, courseName);

                ps.executeUpdate();

                System.out.println("Enrolled successfully");
            }
        }
    }


    // 3. VIEW ALL STUDENTS
    public void viewAllStudents() throws SQLException {

        String query =
                "SELECT s.student_id, s.name, s.age, " +
                        "GROUP_CONCAT(e.course_name SEPARATOR ', ') AS courses " +
                        "FROM students s " +
                        "LEFT JOIN enrollments e " +
                        "ON s.student_id = e.student_id " +
                        "GROUP BY s.student_id, s.name, s.age " +
                        "ORDER BY s.student_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int id = rs.getInt("student_id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String courses = rs.getString("courses");

                if (courses == null) {
                    courses = "None";
                }

                System.out.println(
                        "Student ID: " + id +
                                ", Name: " + name +
                                ", Age: " + age +
                                ", Courses: [" + courses + "]"
                );
            }
        }
    }


    // 4. DELETE STUDENT
    public void deleteStudent(int studentId) throws SQLException {

        String query =
                "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully");
            } else {
                System.out.println("Student not found");
            }
        }
    }
}

