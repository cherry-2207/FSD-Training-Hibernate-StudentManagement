package com.demo;

import com.demo.studentapp.Student;
import com.demo.studentapp.StudentDAO;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure("hibernate.config.xml")
                                .addAnnotatedClass(Student.class)
                                .buildSessionFactory();
        StudentDAO studentDAO = new StudentDAO(factory);
        try {
            // CREATING NEW Students
            System.out.println("Creating new students...");
            Student student1 = new Student("Alice Smith", "alice@example.com", "Computer Science", 20);
            Student student2 = new Student("Bob Jones", "bob@example.com", "Mathematics", 22);
            studentDAO.saveStudent(student1);
            studentDAO.saveStudent(student2);
            // READ ALL Students
            System.out.println("Retrieving all students");
            List<Student> students = studentDAO.getAllStudents();
            for(Student s: students) {
                System.out.println(s.getStudentId() + " : " + s.getStudentName() + " - " + s.getCourse());
            }
            // UPDATE Student details
            System.out.println("Updating Bob's course....");
            Student dbStudent = studentDAO.getStudentByID(2L);
            if (dbStudent != null) {
                dbStudent.setCourse("Physics");
                studentDAO.updateStudent(dbStudent);
                System.out.println("Updated to: " + studentDAO.getStudentByID(2L).getCourse());
            }
            // DELETE Student details
            System.out.println("\nDeleting Alice...");
            studentDAO.deleteStudent(1L);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            factory.close();
        }
    }
}