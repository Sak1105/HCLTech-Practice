package com.university;
import java.util.Scanner;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        System.out.println("Enter number of operations:");

        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {

            String input = sc.nextLine();

            String[] data = input.split("\\s+");

            try {

                switch (data[0]) {

                    case "ADD":

                        String name = data[1];
                        int age = Integer.parseInt(data[2]);
                        int id = Integer.parseInt(data[3]);

                        Student student =
                                new Student(name, age, id);

                        dao.addStudent(student);

                        break;


                    case "ENROLL":

                        int studentId =
                                Integer.parseInt(data[1]);

                        String courseName = data[2];

                        dao.enrollStudent(studentId, courseName);

                        break;


                    case "VIEW_ALL":

                        dao.viewAllStudents();

                        break;


                    case "DELETE":

                        int deleteId =
                                Integer.parseInt(data[1]);

                        dao.deleteStudent(deleteId);

                        break;


                    default:

                        System.out.println("Invalid operation");
                }

            } catch (InvalidAgeException e) {

                System.out.println("Invalid age");

            } catch (CourseFullException e) {

                System.out.println("Course is full");

            } catch (SQLException e) {

                System.out.println("Database error: " +
                        e.getMessage());
            }
        }

        sc.close();
    }
}

