package com.university;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {

    private int studentId;

    private List<String> enrolledCourses;

    public static int studentCount = 0;

    public Student(String name, int age, int studentId)
            throws InvalidAgeException {

        super(name, age);

        if (age < 18) {
            throw new InvalidAgeException("Invalid age");
        }

        this.studentId = studentId;

        enrolledCourses = new ArrayList<>();

        studentCount++;
    }

    public int getStudentId() {
        return studentId;
    }

    public void enrollCourse(String courseName) {
        enrolledCourses.add(courseName);
    }

    public List<String> getEnrolledCourses() {
        return enrolledCourses;
    }

    @Override
    public String getDetails() {

        return "Student ID: " + studentId +
                ", Name: " + getName() +
                ", Age: " + getAge() +
                ", Courses: " + enrolledCourses;
    }

    public static class Course {

        private String courseName;
        private int capacity;

        public Course(String courseName, int capacity) {
            this.courseName = courseName;
            this.capacity = capacity;
        }

        public String getCourseName() {
            return courseName;
        }

        public int getCapacity() {
            return capacity;
        }
    }
}

